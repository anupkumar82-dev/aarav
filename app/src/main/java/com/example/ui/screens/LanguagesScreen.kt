package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.runtime.rememberCoroutineScope
import kotlinx.coroutines.launch
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Style
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.curriculum.LanguageCurriculum
import com.example.data.curriculum.LanguageRegions
import com.example.data.model.LanguageCourse
import com.example.ui.components.EmptyPlaceholderCard
import com.example.ui.components.SlimProgressBar
import com.example.ui.components.TrackBadgeChip
import com.example.ui.components.rememberSpeechController
import com.example.ui.theme.EducatorTheme
import com.example.ui.theme.LoraFontFamily
import com.example.ui.viewmodel.EducatorUiState

@Composable
fun LanguagesScreen(
    uiState: EducatorUiState,
    onSelectLanguage: (String) -> Unit,
    onStartFlashcards: (String) -> Unit,
    onStartQuiz: (LanguageCourse) -> Unit,
    modifier: Modifier = Modifier
) {
    val selectedCourse = LanguageCurriculum.getCourse(uiState.stats.selectedLanguageCode)
    val masteredCount = uiState.languageMasteryCount(selectedCourse.code)
    val totalCards = selectedCourse.cards.size
    val speech = rememberSpeechController()
    val listState = rememberLazyListState()
    val scope = rememberCoroutineScope()

    var searchQuery by remember { mutableStateOf("") }
    var selectedRegion by remember { mutableStateOf<String?>(null) }

    val matchingLanguages = remember(searchQuery, selectedRegion) {
        val q = searchQuery.trim().lowercase()
        LanguageCurriculum.getByRegion(selectedRegion).filter { course ->
            q.isEmpty() ||
                course.name.lowercase().contains(q) ||
                course.nativeName.lowercase().contains(q) ||
                course.code.lowercase().contains(q) ||
                LanguageRegions.regionOf(course.code).lowercase().contains(q)
        }
    }

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            state = listState,
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 720.dp),
            contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 16.dp, bottom = 32.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = "LANGUAGE STUDIO",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = EducatorTheme.colors.languageAccent,
                        letterSpacing = 1.2.sp
                    )
                    Text(
                        text = "Interactive Flashcards & Quizzes",
                        style = MaterialTheme.typography.headlineLarge,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = "${LanguageCurriculum.courses.size} languages • ${LanguageCurriculum.allCards.size} flashcards & audio",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Featured Selected Language Card
            item {
                Surface(
                    shape = MaterialTheme.shapes.large,
                    color = EducatorTheme.colors.languageContainer,
                    border = BorderStroke(1.dp, EducatorTheme.colors.languageAccent.copy(alpha = 0.25f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.Top
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                TrackBadgeChip(
                                    text = LanguageRegions.regionOf(selectedCourse.code).uppercase(),
                                    accent = EducatorTheme.colors.languageAccent,
                                    container = MaterialTheme.colorScheme.surface.copy(alpha = 0.78f)
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = selectedCourse.nativeName,
                                    fontFamily = LoraFontFamily,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 30.sp,
                                    color = EducatorTheme.colors.languageAccent
                                )
                                Text(
                                    text = selectedCourse.name,
                                    style = MaterialTheme.typography.titleLarge,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = selectedCourse.tagline,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            TrackBadgeChip(
                                text = "$masteredCount / $totalCards",
                                accent = EducatorTheme.colors.languageAccent,
                                container = MaterialTheme.colorScheme.surface.copy(alpha = 0.8f)
                            )
                        }

                        SlimProgressBar(
                            progress = masteredCount.toFloat() / totalCards.coerceAtLeast(1),
                            color = EducatorTheme.colors.languageAccent
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Button(
                                onClick = { onStartFlashcards(selectedCourse.code) },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = EducatorTheme.colors.languageAccent
                                ),
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("start_flashcards_button")
                            ) {
                                Icon(Icons.Rounded.Style, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Flashcards")
                            }
                            OutlinedButton(
                                onClick = { onStartQuiz(selectedCourse) },
                                shape = RoundedCornerShape(14.dp),
                                border = BorderStroke(1.5.dp, EducatorTheme.colors.languageAccent),
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("start_lang_quiz_button")
                            ) {
                                Icon(
                                    Icons.Rounded.Quiz,
                                    contentDescription = null,
                                    tint = EducatorTheme.colors.languageAccent,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "Quiz (${selectedCourse.quizQuestions.size})",
                                    color = EducatorTheme.colors.languageAccent
                                )
                            }
                        }
                    }
                }
            }

            // Active Deck Preview
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "${selectedCourse.name} Deck",
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = "Tap speaker to hear",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            items(selectedCourse.cards, key = { "preview_${it.id}" }) { card ->
                val mastery = uiState.flashcardProgress[card.id]?.masteryLevel ?: 0
                Surface(
                    shape = MaterialTheme.shapes.medium,
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(MaterialTheme.shapes.medium)
                        .clickable { onStartFlashcards(selectedCourse.code) }
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 16.dp, end = 6.dp, top = 12.dp, bottom = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(
                                    text = card.frontWord,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = card.transliteration,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                if (mastery >= 3) {
                                    Icon(
                                        imageVector = Icons.Rounded.CheckCircle,
                                        contentDescription = "Mastered",
                                        tint = EducatorTheme.colors.success,
                                        modifier = Modifier.size(16.dp)
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = card.meaning,
                                style = MaterialTheme.typography.bodyMedium,
                                color = EducatorTheme.colors.languageAccent,
                                fontWeight = FontWeight.Medium
                            )
                        }
                        IconButton(
                            onClick = { speech.speak(card.frontWord, selectedCourse.ttsLocaleTag) }
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.VolumeUp,
                                contentDescription = "Pronounce ${card.transliteration}",
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                    }
                }
            }

            // Browse All 110 Languages Directory
            item {
                Spacer(modifier = Modifier.height(6.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "All ${LanguageCurriculum.courses.size} Languages",
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = "${matchingLanguages.size} shown",
                        style = MaterialTheme.typography.labelMedium,
                        color = EducatorTheme.colors.languageAccent
                    )
                }
            }

            item {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = { Text("Search ${LanguageCurriculum.courses.size} languages (German, Tamil, Swahili…)") },
                    leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                    trailingIcon = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(onClick = { searchQuery = "" }) {
                                Icon(Icons.Rounded.Close, contentDescription = "Clear language search")
                            }
                        }
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = MaterialTheme.colorScheme.surface,
                        unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                        unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("language_search_input")
                )
            }

            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilterChip(
                        selected = selectedRegion == null,
                        onClick = { selectedRegion = null },
                        label = { Text("All (${LanguageCurriculum.courses.size})") },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = EducatorTheme.colors.languageContainer,
                            selectedLabelColor = EducatorTheme.colors.languageAccent
                        ),
                        modifier = Modifier.testTag("region_chip_all")
                    )
                    LanguageRegions.allRegions.forEach { region ->
                        FilterChip(
                            selected = selectedRegion == region,
                            onClick = { selectedRegion = region },
                            label = { Text(region) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = EducatorTheme.colors.languageContainer,
                                selectedLabelColor = EducatorTheme.colors.languageAccent
                            ),
                            modifier = Modifier.testTag("region_chip_${region.lowercase().replace(" ", "_")}")
                        )
                    }
                }
            }

            if (matchingLanguages.isEmpty()) {
                item {
                    EmptyPlaceholderCard(
                        title = "No matching language",
                        message = "Try searching another name or switch the region filter back to All."
                    )
                }
            } else {
                items(matchingLanguages, key = { "dir_${it.code}" }) { course ->
                    val isSelected = course.code == selectedCourse.code
                    val done = uiState.languageMasteryCount(course.code)
                    val total = course.cards.size
                    Surface(
                        shape = MaterialTheme.shapes.medium,
                        color = if (isSelected) EducatorTheme.colors.languageContainer else MaterialTheme.colorScheme.surface,
                        border = BorderStroke(
                            if (isSelected) 1.5.dp else 1.dp,
                            if (isSelected) EducatorTheme.colors.languageAccent else MaterialTheme.colorScheme.outlineVariant
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(MaterialTheme.shapes.medium)
                            .clickable {
                                onSelectLanguage(course.code)
                                scope.launch { listState.animateScrollToItem(0) }
                            }
                            .testTag("lang_item_${course.code}")
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 14.dp, vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = if (isSelected) {
                                    MaterialTheme.colorScheme.surface
                                } else {
                                    EducatorTheme.colors.languageContainer
                                },
                                modifier = Modifier.size(44.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(
                                        text = course.greetingGlyph,
                                        fontFamily = LoraFontFamily,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 20.sp,
                                        color = EducatorTheme.colors.languageAccent
                                    )
                                }
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Text(
                                        text = course.name,
                                        style = MaterialTheme.typography.titleSmall,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        text = "• ${course.nativeName}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                                Text(
                                    text = "${LanguageRegions.regionOf(course.code)} • ${course.cards.size} cards • ${course.quizQuestions.size} quiz Qs",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            if (done > 0) {
                                TrackBadgeChip(
                                    text = "$done/$total",
                                    accent = EducatorTheme.colors.success,
                                    container = EducatorTheme.colors.successContainer
                                )
                            } else if (isSelected) {
                                Icon(
                                    imageVector = Icons.Rounded.CheckCircle,
                                    contentDescription = "Selected",
                                    tint = EducatorTheme.colors.languageAccent,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
