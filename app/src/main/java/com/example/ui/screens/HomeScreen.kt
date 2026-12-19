package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.MusicOff
import androidx.compose.material.icons.rounded.RecordVoiceOver
import androidx.compose.material.icons.rounded.Spellcheck
import androidx.compose.material.icons.rounded.Style
import androidx.compose.material.icons.rounded.Translate
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.curriculum.LanguageCurriculum
import com.example.data.curriculum.StudyCurriculum
import com.example.data.model.AppDestination
import com.example.data.model.StudyTrack
import com.example.ui.components.DailyGoalRing
import com.example.ui.components.SlimProgressBar
import com.example.ui.components.StreakBadgePill
import com.example.ui.components.TrackBadgeChip
import com.example.ui.components.WeeklyStreakStrip
import com.example.ui.components.XpBadgePill
import com.example.ui.theme.EducatorTheme
import com.example.ui.theme.LoraFontFamily
import com.example.ui.viewmodel.EducatorUiState

@Composable
fun HomeScreen(
    uiState: EducatorUiState,
    onOpenLanguages: () -> Unit,
    onOpenStudyTrack: (StudyTrack) -> Unit,
    onOpenConcept: (String) -> Unit,
    onOpenFlashcards: (String) -> Unit,
    onOpenVedicTrainer: (String) -> Unit,
    onOpenGrammarTeacher: () -> Unit,
    onOpenAccentStudio: () -> Unit,
    onOpenProgress: () -> Unit,
    onStartDailyChallenge: () -> Unit,
    musicEnabled: Boolean,
    onToggleMusic: () -> Unit,
    modifier: Modifier = Modifier
) {
    val activeLang = LanguageCurriculum.getCourse(uiState.stats.selectedLanguageCode)
    val goalProgress = uiState.stats.todayXp.toFloat() / uiState.stats.dailyGoalXp.coerceAtLeast(1)

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 720.dp),
            contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 16.dp, bottom = 32.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            // Top Brand Header
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "GAURS FAST EDUCATOR",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.secondary,
                            letterSpacing = 1.2.sp
                        )
                        Text(
                            text = "Learn faster today",
                            style = MaterialTheme.typography.headlineLarge,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                    }
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(
                            onClick = onToggleMusic,
                            modifier = Modifier.testTag("home_music_toggle")
                        ) {
                            Icon(
                                imageVector = if (musicEnabled) Icons.Rounded.MusicNote else Icons.Rounded.MusicOff,
                                contentDescription = if (musicEnabled) "Mute background music" else "Play background music",
                                tint = if (musicEnabled) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        XpBadgePill(xp = uiState.stats.totalXp)
                        StreakBadgePill(
                            streakDays = uiState.stats.currentStreak,
                            modifier = Modifier
                                .clip(CircleShape)
                                .clickable(onClick = onOpenProgress)
                                .testTag("home_streak_pill")
                        )
                    }
                }
            }

            // Editorial Hero Banner
            item {
                Surface(
                    shape = MaterialTheme.shapes.large,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    tonalElevation = 2.dp,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Box(modifier = Modifier.fillMaxWidth().height(186.dp)) {
                        Image(
                            painter = painterResource(id = R.drawable.img_hero_study),
                            contentDescription = "Sunlit study desk with open book and geometric math arcs",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.horizontalGradient(
                                        0.0f to EducatorTheme.colors.heroOverlayStart,
                                        0.56f to EducatorTheme.colors.heroOverlayStart.copy(alpha = 0.85f),
                                        1.0f to EducatorTheme.colors.heroOverlayEnd
                                    )
                                )
                        )
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(20.dp),
                            verticalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.fillMaxWidth(0.72f)) {
                                TrackBadgeChip(
                                    text = "DAILY CHALLENGE • ${uiState.levelTitle.uppercase()}",
                                    accent = MaterialTheme.colorScheme.primary,
                                    container = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.92f)
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = "Sharp mind, steady streak.",
                                    style = MaterialTheme.typography.titleLarge,
                                    color = MaterialTheme.colorScheme.onBackground,
                                    lineHeight = 23.sp
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "Mixed quiz across Languages, Vedic Maths, Olympiads & NCERT.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                            Button(
                                onClick = onStartDailyChallenge,
                                shape = RoundedCornerShape(14.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MaterialTheme.colorScheme.primary
                                ),
                                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
                                modifier = Modifier.testTag("start_daily_challenge_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Bolt,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "Quick Quiz",
                                    style = MaterialTheme.typography.labelLarge
                                )
                            }
                        }
                    }
                }
            }

            // Daily Goal + 7-Day Streak Card
            item {
                Surface(
                    shape = MaterialTheme.shapes.large,
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(MaterialTheme.shapes.large)
                        .clickable(onClick = onOpenProgress)
                        .testTag("daily_goal_card")
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            DailyGoalRing(
                                progress = goalProgress,
                                todayXp = uiState.stats.todayXp,
                                goalXp = uiState.stats.dailyGoalXp
                            )
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = if (goalProgress >= 1f) "Daily goal crushed!" else "Today's study goal",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = if (uiState.stats.currentStreak > 0) {
                                        "${uiState.stats.currentStreak}-day streak active • Level ${uiState.level}"
                                    } else {
                                        "Complete any card or lesson to ignite your streak"
                                    },
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = "View progress",
                                tint = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        WeeklyStreakStrip(
                            todayEpochDay = uiState.todayEpochDay,
                            studyDays = uiState.studyDays,
                            dailyGoalXp = uiState.stats.dailyGoalXp,
                            daysCount = 7
                        )
                    }
                }
            }

            // Section Title: Learning Tracks
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Explore Tracks",
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = "4 core pillars",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // 2x2 Asymmetric Visual Track Cards
            item {
                Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        // Languages Typography Art Card
                        Surface(
                            shape = MaterialTheme.shapes.large,
                            color = EducatorTheme.colors.languageContainer,
                            border = BorderStroke(1.dp, EducatorTheme.colors.languageAccent.copy(alpha = 0.2f)),
                            modifier = Modifier
                                .weight(1f)
                                .height(198.dp)
                                .clip(MaterialTheme.shapes.large)
                                .clickable(onClick = onOpenLanguages)
                                .testTag("track_card_languages")
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(16.dp),
                                verticalArrangement = Arrangement.SpaceBetween
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.Top
                                ) {
                                    Surface(
                                        shape = RoundedCornerShape(12.dp),
                                        color = EducatorTheme.colors.languageAccent.copy(alpha = 0.14f)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Rounded.Translate,
                                            contentDescription = null,
                                            tint = EducatorTheme.colors.languageAccent,
                                            modifier = Modifier.padding(8.dp).size(20.dp)
                                        )
                                    }
                                    Text(
                                        text = "अ  ß  한",
                                        fontFamily = LoraFontFamily,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 18.sp,
                                        color = EducatorTheme.colors.languageAccent.copy(alpha = 0.72f)
                                    )
                                }
                                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                    Text(
                                        text = "Languages",
                                        style = MaterialTheme.typography.titleMedium,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        text = "${LanguageCurriculum.courses.size} languages • Flashcards & quizzes",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        maxLines = 2
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    SlimProgressBar(
                                        progress = uiState.masteredCardsCount.toFloat() / uiState.totalCardsCount.coerceAtLeast(1),
                                        color = EducatorTheme.colors.languageAccent,
                                        height = 6.dp
                                    )
                                }
                            }
                        }

                        // Vedic Maths Illustrated Card
                        IllustratedTrackCard(
                            title = "Vedic Maths",
                            subtitle = "${StudyCurriculum.getByTrack(StudyTrack.VEDIC_MATHS).size} sutras • Speed drills",
                            imageRes = R.drawable.img_vedic_maths,
                            accent = EducatorTheme.colors.vedicAccent,
                            progress = uiState.readCountFor(StudyTrack.VEDIC_MATHS).toFloat() /
                                uiState.totalCountFor(StudyTrack.VEDIC_MATHS).coerceAtLeast(1),
                            onClick = { onOpenStudyTrack(StudyTrack.VEDIC_MATHS) },
                            modifier = Modifier
                                .weight(1f)
                                .height(198.dp)
                                .testTag("track_card_vedic")
                        )
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        // Olympiads Illustrated Card
                        IllustratedTrackCard(
                            title = "Olympiads",
                            subtitle = "IMO, NSO & Reasoning prep",
                            imageRes = R.drawable.img_olympiad_logic,
                            accent = EducatorTheme.colors.olympiadAccent,
                            progress = uiState.readCountFor(StudyTrack.OLYMPIAD).toFloat() /
                                uiState.totalCountFor(StudyTrack.OLYMPIAD).coerceAtLeast(1),
                            onClick = { onOpenStudyTrack(StudyTrack.OLYMPIAD) },
                            modifier = Modifier
                                .weight(1f)
                                .height(198.dp)
                                .testTag("track_card_olympiads")
                        )

                        // NCERT Reader Illustrated Card
                        IllustratedTrackCard(
                            title = "NCERT Reader",
                            subtitle = "Classes 6–10 concept guides",
                            imageRes = R.drawable.img_ncert_reading,
                            accent = EducatorTheme.colors.ncertAccent,
                            progress = uiState.readCountFor(StudyTrack.NCERT).toFloat() /
                                uiState.totalCountFor(StudyTrack.NCERT).coerceAtLeast(1),
                            onClick = { onOpenStudyTrack(StudyTrack.NCERT) },
                            modifier = Modifier
                                .weight(1f)
                                .height(198.dp)
                                .testTag("track_card_ncert")
                        )
                    }
                }
            }

            // Quick Action Shortcuts
            item {
                Text(
                    text = "Jump Right In",
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }

            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    QuickActionRow(
                        icon = Icons.Rounded.Spellcheck,
                        accent = MaterialTheme.colorScheme.primary,
                        container = MaterialTheme.colorScheme.primaryContainer,
                        title = "English & Hindi Grammar Teacher",
                        subtitle = "Rules, Wrong vs Right fixes, bilingual tips & quizzes",
                        onClick = onOpenGrammarTeacher,
                        testTag = "quick_grammar_row"
                    )
                    QuickActionRow(
                        icon = Icons.Rounded.RecordVoiceOver,
                        accent = EducatorTheme.colors.olympiadAccent,
                        container = EducatorTheme.colors.olympiadContainer,
                        title = "English Accent Teacher",
                        subtitle = "American • British • Australian • Canadian audio",
                        onClick = onOpenAccentStudio,
                        testTag = "quick_accent_row"
                    )
                    QuickActionRow(
                        icon = Icons.Rounded.Style,
                        accent = EducatorTheme.colors.languageAccent,
                        container = EducatorTheme.colors.languageContainer,
                        title = "${activeLang.name} Flashcards",
                        subtitle = "${activeLang.nativeName} • Flip & rate curated cards",
                        onClick = { onOpenFlashcards(activeLang.code) },
                        testTag = "quick_flashcards_row"
                    )
                    QuickActionRow(
                        icon = Icons.Rounded.Bolt,
                        accent = EducatorTheme.colors.vedicAccent,
                        container = EducatorTheme.colors.vedicContainer,
                        title = "Vedic Speed Trainer",
                        subtitle = "Infinite mental math drills with live hints",
                        onClick = { onOpenVedicTrainer("ekadhikena") },
                        testTag = "quick_vedic_trainer_row"
                    )
                    QuickActionRow(
                        icon = Icons.Rounded.MenuBook,
                        accent = EducatorTheme.colors.ncertAccent,
                        container = EducatorTheme.colors.ncertContainer,
                        title = "Featured Reading: Photosynthesis",
                        subtitle = "NCERT Class 6 Science • 4 min read + quiz",
                        onClick = { onOpenConcept("ncert_photosynthesis") },
                        testTag = "quick_ncert_row"
                    )
                }
            }
        }
    }
}

@Composable
private fun IllustratedTrackCard(
    title: String,
    subtitle: String,
    imageRes: Int,
    accent: Color,
    progress: Float,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = modifier
            .clip(MaterialTheme.shapes.large)
            .clickable(onClick = onClick)
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            Image(
                painter = painterResource(id = imageRes),
                contentDescription = title,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(98.dp)
            )
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 14.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = subtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                SlimProgressBar(progress = progress, color = accent, height = 6.dp)
            }
        }
    }
}

@Composable
private fun QuickActionRow(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    accent: Color,
    container: Color,
    title: String,
    subtitle: String,
    onClick: () -> Unit,
    testTag: String
) {
    Surface(
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier
            .fillMaxWidth()
            .clip(MaterialTheme.shapes.medium)
            .clickable(onClick = onClick)
            .testTag(testTag)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = container,
                modifier = Modifier.size(44.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = accent,
                        modifier = Modifier.size(22.dp)
                    )
                }
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Icon(
                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                contentDescription = "Open",
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}
