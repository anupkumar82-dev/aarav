package com.example.ui.screens

import android.Manifest
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.NotificationsActive
import androidx.compose.material.icons.rounded.PhoneAndroid
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.audio.MusicTrack
import com.example.data.local.TeacherSettings
import com.example.data.model.StudyTrack
import com.example.notifications.StudyReminderHelper
import com.example.ui.components.EmptyPlaceholderCard
import com.example.ui.components.SlimProgressBar
import com.example.ui.components.TrackBadgeChip
import com.example.ui.components.WeeklyStreakStrip
import com.example.ui.components.trackAccent
import com.example.ui.components.trackContainer
import com.example.ui.theme.EducatorTheme
import com.example.ui.viewmodel.EducatorUiState
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun ProgressScreen(
    uiState: EducatorUiState,
    teacherSettings: TeacherSettings,
    onUpdateDailyGoal: (Int) -> Unit,
    onUpdateReminder: (enabled: Boolean, hour: Int, minute: Int) -> Unit,
    onUpdateMusicEnabled: (Boolean) -> Unit,
    onUpdateMusicTrack: (String) -> Unit,
    onUpdateMusicVolume: (Float) -> Unit,
    modifier: Modifier = Modifier
) {
    val dateFormat = SimpleDateFormat("MMM d", Locale.getDefault())
    val context = LocalContext.current
    var reminderStatus by remember { mutableStateOf<String?>(null) }
    var pendingEnable by remember { mutableStateOf(false) }

    val notificationLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            if (pendingEnable) {
                StudyReminderHelper.scheduleDailyReminder(context, teacherSettings.reminderHour, teacherSettings.reminderMinute)
                onUpdateReminder(true, teacherSettings.reminderHour, teacherSettings.reminderMinute)
                reminderStatus = "Daily reminder scheduled!"
            } else {
                StudyReminderHelper.showReminderNotification(
                    context,
                    title = "Gaurs Fast Educator",
                    message = "Test reminder working! Your ${uiState.stats.currentStreak}-day streak is ready."
                )
                reminderStatus = "Test notification sent."
            }
        } else {
            reminderStatus = "Notification permission denied. Enable it in system settings anytime."
        }
        pendingEnable = false
    }

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 720.dp),
            contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 16.dp, bottom = 36.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            item {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = "STREAKS & ANALYTICS",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.secondary,
                        letterSpacing = 1.2.sp
                    )
                    Text(
                        text = "Your Progress Tracker",
                        style = MaterialTheme.typography.headlineLarge,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }
            }

            // Streak Hero Card
            item {
                Surface(
                    shape = MaterialTheme.shapes.extraLarge,
                    color = Color.Transparent,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                Brush.linearGradient(
                                    listOf(
                                        EducatorTheme.colors.streakStart,
                                        EducatorTheme.colors.streakEnd
                                    )
                                )
                            )
                            .padding(22.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text(
                                    text = "${uiState.stats.currentStreak} Day Streak",
                                    style = MaterialTheme.typography.headlineMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                                Text(
                                    text = "Best streak: ${uiState.stats.longestStreak} days • ${uiState.stats.totalXp} Total XP",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color.White.copy(alpha = 0.9f)
                                )
                            }
                            Surface(
                                shape = CircleShape,
                                color = Color.White.copy(alpha = 0.22f),
                                modifier = Modifier.size(56.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        imageVector = Icons.Rounded.LocalFireDepartment,
                                        contentDescription = "Active streak flame",
                                        tint = Color.White,
                                        modifier = Modifier.size(32.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Level + Daily Goal Setting
            item {
                Surface(
                    shape = MaterialTheme.shapes.large,
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    Icons.Rounded.Bolt,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary
                                )
                                Text(
                                    text = "Level ${uiState.level} • ${uiState.levelTitle}",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                            Text(
                                text = "${uiState.xpIntoLevel}/100 XP",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                        SlimProgressBar(
                            progress = uiState.xpIntoLevel / 100f,
                            color = MaterialTheme.colorScheme.primary,
                            height = 9.dp
                        )
                        Text(
                            text = "Daily Goal",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf(10, 20, 30, 50).forEach { goal ->
                                FilterChip(
                                    selected = uiState.stats.dailyGoalXp == goal,
                                    onClick = { onUpdateDailyGoal(goal) },
                                    label = { Text("$goal XP") },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                        selectedLabelColor = MaterialTheme.colorScheme.primary
                                    ),
                                    modifier = Modifier.testTag("goal_chip_$goal")
                                )
                            }
                        }
                    }
                }
            }

            // Daily Study Reminder Notifications Card
            item {
                val timePresets = listOf(
                    Triple(7, 0, "7:00 AM"),
                    Triple(8, 30, "8:30 AM"),
                    Triple(17, 0, "5:00 PM"),
                    Triple(19, 0, "7:00 PM"),
                    Triple(20, 30, "8:30 PM")
                )
                Surface(
                    shape = MaterialTheme.shapes.large,
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.NotificationsActive,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.secondary
                                )
                                Column {
                                    Text(
                                        text = "Daily Reminder Notifications",
                                        style = MaterialTheme.typography.titleMedium,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        text = if (teacherSettings.reminderEnabled) {
                                            val h = teacherSettings.reminderHour
                                            val m = teacherSettings.reminderMinute
                                            val amPm = if (h >= 12) "PM" else "AM"
                                            val dispH = when { h == 0 -> 12; h > 12 -> h - 12; else -> h }
                                            "Active daily at $dispH:${m.toString().padStart(2, '0')} $amPm"
                                        } else {
                                            "Protect your streak with a gentle nudge"
                                        },
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                            Switch(
                                checked = teacherSettings.reminderEnabled,
                                onCheckedChange = { enable ->
                                    if (!enable) {
                                        StudyReminderHelper.cancelReminder(context)
                                        onUpdateReminder(false, teacherSettings.reminderHour, teacherSettings.reminderMinute)
                                        reminderStatus = "Daily reminder paused."
                                    } else if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
                                        !StudyReminderHelper.hasNotificationPermission(context)
                                    ) {
                                        pendingEnable = true
                                        notificationLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                                    } else {
                                        StudyReminderHelper.scheduleDailyReminder(context, teacherSettings.reminderHour, teacherSettings.reminderMinute)
                                        onUpdateReminder(true, teacherSettings.reminderHour, teacherSettings.reminderMinute)
                                        reminderStatus = "Daily reminder scheduled!"
                                    }
                                },
                                modifier = Modifier.testTag("reminder_switch")
                            )
                        }

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            timePresets.forEach { (h, m, label) ->
                                val selected = teacherSettings.reminderHour == h && teacherSettings.reminderMinute == m
                                FilterChip(
                                    selected = selected,
                                    onClick = {
                                        onUpdateReminder(teacherSettings.reminderEnabled, h, m)
                                        if (teacherSettings.reminderEnabled) {
                                            StudyReminderHelper.scheduleDailyReminder(context, h, m)
                                            reminderStatus = "Reminder moved to $label"
                                        }
                                    },
                                    label = { Text(label) }
                                )
                            }
                        }

                        OutlinedButton(
                            onClick = {
                                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
                                    !StudyReminderHelper.hasNotificationPermission(context)
                                ) {
                                    pendingEnable = false
                                    notificationLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                                } else {
                                    val sent = StudyReminderHelper.showReminderNotification(
                                        context,
                                        title = "Gaurs Fast Educator",
                                        message = "Test reminder! Your ${uiState.stats.currentStreak}-day streak is waiting."
                                    )
                                    reminderStatus = if (sent) "Test notification sent!" else "Enable notifications in settings."
                                }
                            },
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("send_test_notification_button")
                        ) {
                            Text("Send Test Notification")
                        }

                        if (reminderStatus != null) {
                            Text(
                                text = reminderStatus ?: "",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
            }

            // Background Study Music Card
            item {
                val activeTrack = MusicTrack.fromId(teacherSettings.musicTrackId)
                Surface(
                    shape = MaterialTheme.shapes.large,
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.MusicNote,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary
                                )
                                Column {
                                    Text(
                                        text = "Background Study Music",
                                        style = MaterialTheme.typography.titleMedium,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        text = if (teacherSettings.musicEnabled) {
                                            "${activeTrack.title} • Offline ambient audio"
                                        } else {
                                            "Paused • Turn on for calm focus music"
                                        },
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                            Switch(
                                checked = teacherSettings.musicEnabled,
                                onCheckedChange = onUpdateMusicEnabled,
                                modifier = Modifier.testTag("music_enabled_switch")
                            )
                        }

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            MusicTrack.entries.forEach { track ->
                                FilterChip(
                                    selected = activeTrack == track,
                                    onClick = { onUpdateMusicTrack(track.id) },
                                    label = { Text(track.title) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                        selectedLabelColor = MaterialTheme.colorScheme.primary
                                    ),
                                    modifier = Modifier.testTag("music_track_${track.id}")
                                )
                            }
                        }

                        Column {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = "Music Volume",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Text(
                                    text = "${(teacherSettings.musicVolume * 100).toInt()}%",
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                            Slider(
                                value = teacherSettings.musicVolume,
                                onValueChange = onUpdateMusicVolume,
                                valueRange = 0.05f..1.0f,
                                modifier = Modifier.testTag("music_volume_slider")
                            )
                        }
                    }
                }
            }

            // 14-Day Heatmap Card
            item {
                Surface(
                    shape = MaterialTheme.shapes.large,
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "Last 14 Days",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "${uiState.studyDays.count { it.value.xpEarned > 0 }} active days",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.secondary
                            )
                        }
                        WeeklyStreakStrip(
                            todayEpochDay = uiState.todayEpochDay,
                            studyDays = uiState.studyDays,
                            dailyGoalXp = uiState.stats.dailyGoalXp,
                            daysCount = 14
                        )
                    }
                }
            }

            // Track Mastery Breakdown
            item {
                Surface(
                    shape = MaterialTheme.shapes.large,
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Text(
                            text = "Track Mastery",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        MasteryRow(
                            label = "Languages (Mastered Cards)",
                            done = uiState.masteredCardsCount,
                            total = uiState.totalCardsCount,
                            color = EducatorTheme.colors.languageAccent
                        )
                        MasteryRow(
                            label = "Vedic Maths Sutras",
                            done = uiState.readCountFor(StudyTrack.VEDIC_MATHS),
                            total = uiState.totalCountFor(StudyTrack.VEDIC_MATHS),
                            color = EducatorTheme.colors.vedicAccent
                        )
                        MasteryRow(
                            label = "Olympiad Guides",
                            done = uiState.readCountFor(StudyTrack.OLYMPIAD),
                            total = uiState.totalCountFor(StudyTrack.OLYMPIAD),
                            color = EducatorTheme.colors.olympiadAccent
                        )
                        MasteryRow(
                            label = "NCERT Readings",
                            done = uiState.readCountFor(StudyTrack.NCERT),
                            total = uiState.totalCountFor(StudyTrack.NCERT),
                            color = EducatorTheme.colors.ncertAccent
                        )
                    }
                }
            }

            // Achievements Grid
            item {
                Text(
                    text = "Achievements",
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }

            item {
                val rows = uiState.achievements.chunked(2)
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    rows.forEach { pair ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            pair.forEach { badge ->
                                Surface(
                                    shape = MaterialTheme.shapes.medium,
                                    color = if (badge.isUnlocked) {
                                        MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f)
                                    } else {
                                        MaterialTheme.colorScheme.surfaceContainerLow
                                    },
                                    border = BorderStroke(
                                        1.dp,
                                        if (badge.isUnlocked) {
                                            MaterialTheme.colorScheme.primary.copy(alpha = 0.35f)
                                        } else {
                                            MaterialTheme.colorScheme.outlineVariant
                                        }
                                    ),
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Column(
                                        modifier = Modifier.padding(14.dp),
                                        verticalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        Icon(
                                            imageVector = if (badge.isUnlocked) Icons.Rounded.EmojiEvents else Icons.Rounded.Lock,
                                            contentDescription = null,
                                            tint = if (badge.isUnlocked) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurfaceVariant,
                                            modifier = Modifier.size(22.dp)
                                        )
                                        Text(
                                            text = badge.title,
                                            style = MaterialTheme.typography.titleSmall,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                        Text(
                                            text = badge.description,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                            maxLines = 2
                                        )
                                        Spacer(modifier = Modifier.height(2.dp))
                                        Text(
                                            text = badge.progressLabel,
                                            style = MaterialTheme.typography.labelSmall,
                                            fontWeight = FontWeight.Bold,
                                            color = if (badge.isUnlocked) EducatorTheme.colors.success else MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                            }
                            if (pair.size == 1) {
                                Spacer(modifier = Modifier.weight(1f))
                            }
                        }
                    }
                }
            }

            // Recent Quiz History
            item {
                Text(
                    text = "Recent Quiz History",
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }

            if (uiState.recentQuizzes.isEmpty()) {
                item {
                    EmptyPlaceholderCard(
                        title = "No quizzes completed yet",
                        message = "Finish any Language, Vedic Maths, Olympiad, or NCERT quiz to track scores here."
                    )
                }
            } else {
                items(uiState.recentQuizzes, key = { it.id }) { attempt ->
                    val trackEnum = StudyTrack.entries.firstOrNull { it.name == attempt.track } ?: StudyTrack.NCERT
                    Surface(
                        shape = MaterialTheme.shapes.medium,
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                TrackBadgeChip(
                                    text = trackEnum.shortLabel,
                                    accent = trackAccent(trackEnum),
                                    container = trackContainer(trackEnum)
                                )
                                Text(
                                    text = attempt.title,
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = "${dateFormat.format(Date(attempt.completedAt))} • +${attempt.xpEarned} XP",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Text(
                                text = "${attempt.score}/${attempt.totalQuestions}",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                color = EducatorTheme.colors.success
                            )
                        }
                    }
                }
            }

            // Local Storage Notice
            item {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.PhoneAndroid,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = "Your streaks, flashcards, reading progress, and quiz history are saved locally on this device.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Start
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun MasteryRow(
    label: String,
    done: Int,
    total: Int,
    color: Color
) {
    val pct = if (total > 0) done.toFloat() / total else 0f
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = label, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface)
            Text(
                text = "$done / $total",
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold,
                color = color
            )
        }
        SlimProgressBar(progress = pct, color = color, height = 8.dp)
    }
}
