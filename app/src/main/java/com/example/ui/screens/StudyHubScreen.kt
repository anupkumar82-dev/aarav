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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.curriculum.StudyCurriculum
import com.example.data.model.ConceptLesson
import com.example.data.model.StudyTrack
import com.example.ui.components.EmptyPlaceholderCard
import com.example.ui.components.TrackBadgeChip
import com.example.ui.components.trackAccent
import com.example.ui.components.trackContainer
import com.example.ui.theme.EducatorTheme
import com.example.ui.viewmodel.EducatorUiState

@Composable
fun StudyHubScreen(
    uiState: EducatorUiState,
    onSelectFilter: (StudyTrack?) -> Unit,
    onSearchChange: (String) -> Unit,
    onOpenLesson: (String) -> Unit,
    onOpenVedicTrainer: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val tracks = listOf(
        null to "All",
        StudyTrack.VEDIC_MATHS to "Vedic Maths",
        StudyTrack.OLYMPIAD to "Olympiads",
        StudyTrack.NCERT to "NCERT Reader"
    )

    val filteredLessons = remember(uiState.selectedTrackFilter, uiState.searchQuery) {
        val q = uiState.searchQuery.trim().lowercase()
        StudyCurriculum.lessons.filter { lesson ->
            val matchesTrack = uiState.selectedTrackFilter == null || lesson.track == uiState.selectedTrackFilter
            val matchesQuery = q.isEmpty() ||
                lesson.title.lowercase().contains(q) ||
                lesson.subtitle.lowercase().contains(q) ||
                lesson.badge.lowercase().contains(q)
            matchesTrack && matchesQuery
        }
    }

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 720.dp),
            contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 16.dp, bottom = 32.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = "CONCEPT LIBRARY",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary,
                        letterSpacing = 1.2.sp
                    )
                    Text(
                        text = "Vedic Maths, Olympiads & NCERT",
                        style = MaterialTheme.typography.headlineLarge,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }
            }

            // Search Field
            item {
                OutlinedTextField(
                    value = uiState.searchQuery,
                    onValueChange = onSearchChange,
                    placeholder = { Text("Search sutras, chapters, or Olympiad topics…") },
                    leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                    trailingIcon = {
                        if (uiState.searchQuery.isNotEmpty()) {
                            IconButton(onClick = { onSearchChange("") }) {
                                Icon(Icons.Rounded.Close, contentDescription = "Clear search")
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
                        .testTag("study_search_input")
                )
            }

            // Category Filter Chips
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    tracks.forEach { (track, label) ->
                        val selected = uiState.selectedTrackFilter == track
                        FilterChip(
                            selected = selected,
                            onClick = { onSelectFilter(track) },
                            label = { Text(label, style = MaterialTheme.typography.labelLarge) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = track?.let { trackContainer(it) }
                                    ?: MaterialTheme.colorScheme.primaryContainer,
                                selectedLabelColor = track?.let { trackAccent(it) }
                                    ?: MaterialTheme.colorScheme.primary
                            ),
                            modifier = Modifier.testTag("filter_chip_${track?.name ?: "ALL"}")
                        )
                    }
                }
            }

            // Interactive Vedic Speed Drill Spotlight
            if (uiState.selectedTrackFilter == null || uiState.selectedTrackFilter == StudyTrack.VEDIC_MATHS) {
                item {
                    Surface(
                        shape = MaterialTheme.shapes.large,
                        color = EducatorTheme.colors.vedicContainer,
                        border = BorderStroke(1.dp, EducatorTheme.colors.vedicAccent.copy(alpha = 0.28f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(18.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                TrackBadgeChip(
                                    text = "INTERACTIVE DRILL",
                                    accent = EducatorTheme.colors.vedicAccent,
                                    container = MaterialTheme.colorScheme.surface.copy(alpha = 0.85f)
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = "Mental Math Speed Trainer",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = "Generate unlimited Vedic sutra problems with step-by-step hints.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Button(
                                onClick = { onOpenVedicTrainer("ekadhikena") },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = EducatorTheme.colors.vedicAccent
                                ),
                                shape = RoundedCornerShape(14.dp),
                                contentPadding = PaddingValues(horizontal = 14.dp, vertical = 10.dp),
                                modifier = Modifier.testTag("open_vedic_trainer_button")
                            ) {
                                Icon(Icons.Rounded.PlayArrow, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Train")
                            }
                        }
                    }
                }
            }

            // Lessons
            if (filteredLessons.isEmpty()) {
                item {
                    EmptyPlaceholderCard(
                        title = "No matching topics",
                        message = "Try searching for 'Nikhilam', 'Triangles', 'Photosynthesis', or clear the filter."
                    )
                }
            } else {
                items(filteredLessons, key = { it.id }) { lesson ->
                    val prog = uiState.conceptProgress[lesson.id]
                    LessonCard(
                        lesson = lesson,
                        isRead = prog?.isRead == true,
                        isBookmarked = prog?.isBookmarked == true,
                        bestScore = prog?.bestQuizScore ?: 0,
                        totalQuiz = prog?.totalQuizQuestions ?: 0,
                        onClick = { onOpenLesson(lesson.id) }
                    )
                }
            }
        }
    }
}

@Composable
private fun LessonCard(
    lesson: ConceptLesson,
    isRead: Boolean,
    isBookmarked: Boolean,
    bestScore: Int,
    totalQuiz: Int,
    onClick: () -> Unit
) {
    val accent = trackAccent(lesson.track)
    val container = trackContainer(lesson.track)

    Surface(
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier
            .fillMaxWidth()
            .clip(MaterialTheme.shapes.large)
            .clickable(onClick = onClick)
            .testTag("lesson_card_${lesson.id}")
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TrackBadgeChip(text = lesson.badge, accent = accent, container = container)
                    TrackBadgeChip(
                        text = lesson.difficulty,
                        accent = MaterialTheme.colorScheme.onSurfaceVariant,
                        container = MaterialTheme.colorScheme.surfaceContainerLow
                    )
                }
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (isBookmarked) {
                        Icon(
                            imageVector = Icons.Rounded.Bookmark,
                            contentDescription = "Bookmarked",
                            tint = MaterialTheme.colorScheme.secondary,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                    if (isRead) {
                        Icon(
                            imageVector = Icons.Rounded.CheckCircle,
                            contentDescription = "Completed",
                            tint = EducatorTheme.colors.success,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }

            Text(
                text = lesson.title,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = lesson.subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Schedule,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(14.dp)
                    )
                    Text(
                        text = "${lesson.readMinutes} min read • ${lesson.quizQuestions.size} quiz Qs",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                if (totalQuiz > 0) {
                    Text(
                        text = "Best $bestScore/$totalQuiz",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = accent
                    )
                }
            }
        }
    }
}
