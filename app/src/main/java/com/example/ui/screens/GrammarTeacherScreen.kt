package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Cancel
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.RecordVoiceOver
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.curriculum.EnglishAccentCurriculum
import com.example.data.curriculum.GrammarCurriculum
import com.example.data.curriculum.GrammarLanguage
import com.example.data.curriculum.GrammarLesson
import com.example.ui.components.TrackBadgeChip
import com.example.ui.components.rememberSpeechController
import com.example.ui.theme.EducatorTheme
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.LoraFontFamily

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GrammarTeacherScreen(
    selectedAccentCode: String,
    onOpenAccentStudio: () -> Unit,
    onStartQuiz: (GrammarLesson) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler(onBack = onBack)

    var activeLang by remember { mutableStateOf(GrammarLanguage.ENGLISH) }
    var expandedId by remember(activeLang) {
        mutableStateOf(GrammarCurriculum.getByLanguage(activeLang).firstOrNull()?.id)
    }
    val speech = rememberSpeechController()
    val lessons = remember(activeLang) { GrammarCurriculum.getByLanguage(activeLang) }
    val activeAccent = remember(selectedAccentCode) { EnglishAccentCurriculum.getAccent(selectedAccentCode) }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        topBar = {
            TopAppBar(
                windowInsets = WindowInsets(0, 0, 0, 0),
                title = {
                    Column {
                        Text("Grammar Teacher", style = MaterialTheme.typography.titleMedium)
                        Text(
                            text = "English & हिन्दी व्याकरण",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("grammar_back_button")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background)
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.TopCenter
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 700.dp),
                contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 8.dp, bottom = 36.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Language Switcher
                item {
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        GrammarLanguage.entries.forEach { lang ->
                            val selected = activeLang == lang
                            FilterChip(
                                selected = selected,
                                onClick = { activeLang = lang },
                                label = { Text(lang.displayName, style = MaterialTheme.typography.labelLarge) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                    selectedLabelColor = MaterialTheme.colorScheme.primary
                                ),
                                modifier = Modifier.testTag("grammar_lang_${lang.name.lowercase()}")
                            )
                        }
                    }
                }

                // Accent Studio Quick Link for English
                if (activeLang == GrammarLanguage.ENGLISH) {
                    item {
                        Surface(
                            shape = MaterialTheme.shapes.medium,
                            color = EducatorTheme.colors.languageContainer,
                            border = BorderStroke(1.dp, EducatorTheme.colors.languageAccent.copy(alpha = 0.25f)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.RecordVoiceOver,
                                    contentDescription = null,
                                    tint = EducatorTheme.colors.languageAccent
                                )
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "Teacher Accent: ${activeAccent.name} (${activeAccent.shortCode})",
                                        style = MaterialTheme.typography.titleSmall,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        text = "Switch between American, British, Australian & Canadian",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                OutlinedButton(
                                    onClick = onOpenAccentStudio,
                                    shape = RoundedCornerShape(12.dp),
                                    modifier = Modifier.testTag("grammar_open_accent_studio")
                                ) {
                                    Text("Change")
                                }
                            }
                        }
                    }
                }

                // Grammar Lessons
                items(lessons, key = { it.id }) { lesson ->
                    val isExpanded = expandedId == lesson.id
                    val accent = if (lesson.language == GrammarLanguage.ENGLISH) {
                        MaterialTheme.colorScheme.primary
                    } else {
                        EducatorTheme.colors.languageAccent
                    }
                    val container = if (lesson.language == GrammarLanguage.ENGLISH) {
                        MaterialTheme.colorScheme.primaryContainer
                    } else {
                        EducatorTheme.colors.languageContainer
                    }

                    Surface(
                        shape = MaterialTheme.shapes.large,
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(
                            if (isExpanded) 1.5.dp else 1.dp,
                            if (isExpanded) accent.copy(alpha = 0.55f) else MaterialTheme.colorScheme.outlineVariant
                        ),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.fillMaxWidth()) {
                            // Header Row
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { expandedId = if (isExpanded) null else lesson.id }
                                    .padding(18.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                    TrackBadgeChip(text = lesson.level, accent = accent, container = container)
                                    Text(
                                        text = lesson.title,
                                        fontFamily = LoraFontFamily,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 19.sp,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        text = lesson.subtitle,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                Icon(
                                    imageVector = if (isExpanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                                    contentDescription = if (isExpanded) "Collapse lesson" else "Expand lesson",
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }

                            AnimatedVisibility(visible = isExpanded) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(start = 18.dp, end = 18.dp, bottom = 18.dp),
                                    verticalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    // Formula Highlight
                                    Surface(
                                        shape = RoundedCornerShape(12.dp),
                                        color = container,
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Text(
                                            text = lesson.formula,
                                            fontFamily = JetBrainsMonoFontFamily,
                                            fontWeight = FontWeight.SemiBold,
                                            fontSize = 12.5.sp,
                                            color = accent,
                                            modifier = Modifier.padding(12.dp)
                                        )
                                    }

                                    // Rule Points
                                    lesson.rulePoints.forEach { rule ->
                                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                            Text("•", color = accent, fontWeight = FontWeight.Bold)
                                            Text(
                                                text = rule,
                                                style = MaterialTheme.typography.bodyMedium,
                                                color = MaterialTheme.colorScheme.onSurface
                                            )
                                        }
                                    }

                                    // Wrong vs Right Pairs
                                    Text(
                                        text = if (lesson.language == GrammarLanguage.ENGLISH) "Common Mistakes" else "अशुद्ध बनाम शुद्ध",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    lesson.examples.forEach { ex ->
                                        Surface(
                                            shape = MaterialTheme.shapes.medium,
                                            color = MaterialTheme.colorScheme.surfaceContainerLow,
                                            modifier = Modifier.fillMaxWidth()
                                        ) {
                                            Column(
                                                modifier = Modifier.padding(12.dp),
                                                verticalArrangement = Arrangement.spacedBy(6.dp)
                                            ) {
                                                Row(
                                                    verticalAlignment = Alignment.CenterVertically,
                                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                                ) {
                                                    Icon(Icons.Rounded.Cancel, contentDescription = "Incorrect", tint = MaterialTheme.colorScheme.error, modifier = Modifier.size(16.dp))
                                                    Text(ex.wrong, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.error)
                                                }
                                                Row(
                                                    verticalAlignment = Alignment.CenterVertically,
                                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                                ) {
                                                    Icon(Icons.Rounded.CheckCircle, contentDescription = "Correct", tint = EducatorTheme.colors.success, modifier = Modifier.size(16.dp))
                                                    Text(
                                                        ex.right,
                                                        style = MaterialTheme.typography.bodyMedium,
                                                        fontWeight = FontWeight.SemiBold,
                                                        color = EducatorTheme.colors.success,
                                                        modifier = Modifier.weight(1f)
                                                    )
                                                    IconButton(
                                                        onClick = {
                                                            val locale = if (lesson.language == GrammarLanguage.ENGLISH) selectedAccentCode else "hi-IN"
                                                            speech.speak(ex.right, locale)
                                                        }
                                                    ) {
                                                        Icon(
                                                            Icons.Rounded.VolumeUp,
                                                            contentDescription = "Hear correct sentence",
                                                            tint = accent,
                                                            modifier = Modifier.size(20.dp)
                                                        )
                                                    }
                                                }
                                                Text(
                                                    ex.reason,
                                                    style = MaterialTheme.typography.bodySmall,
                                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                                )
                                            }
                                        }
                                    }

                                    // Bilingual Bridge Tip
                                    Surface(
                                        shape = RoundedCornerShape(12.dp),
                                        color = EducatorTheme.colors.vedicContainer,
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(12.dp),
                                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                                            verticalAlignment = Alignment.Top
                                        ) {
                                            Icon(Icons.Rounded.Lightbulb, contentDescription = null, tint = EducatorTheme.colors.vedicAccent, modifier = Modifier.size(18.dp))
                                            Text(
                                                text = lesson.hindiBridge,
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.onSurface
                                            )
                                        }
                                    }

                                    Button(
                                        onClick = { onStartQuiz(lesson) },
                                        colors = ButtonDefaults.buttonColors(containerColor = accent),
                                        shape = RoundedCornerShape(14.dp),
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(48.dp)
                                            .testTag("grammar_quiz_${lesson.id}")
                                    ) {
                                        Icon(Icons.Rounded.Quiz, contentDescription = null, modifier = Modifier.size(18.dp))
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text("Practice Quiz (${lesson.quizQuestions.size} Qs)")
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
