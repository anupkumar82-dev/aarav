package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Insights
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.Translate
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Insights
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Translate
import androidx.compose.material.icons.rounded.WifiOff
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.audio.MusicTrack
import com.example.audio.StudyMusicPlayer
import com.example.data.curriculum.LanguageCurriculum
import com.example.data.curriculum.StudyCurriculum
import com.example.data.local.AppPreferences
import com.example.data.local.EducatorDatabase
import com.example.data.model.AppDestination
import com.example.data.model.StudyTrack
import com.example.data.repository.EducatorRepository
import com.example.notifications.StudyReminderHelper
import com.example.ui.components.rememberIsOnline
import com.example.ui.screens.ConceptDetailScreen
import com.example.ui.screens.EnglishAccentScreen
import com.example.ui.screens.FlashcardDeckScreen
import com.example.ui.screens.GrammarTeacherScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.LanguagesScreen
import com.example.ui.screens.ProgressScreen
import com.example.ui.screens.QuizScreen
import com.example.ui.screens.StudyHubScreen
import com.example.ui.screens.VedicDrillScreen
import com.example.ui.theme.EducatorTheme
import com.example.ui.theme.GaursFastEducatorTheme
import com.example.ui.viewmodel.EducatorViewModel

private data class NavTabItem(
    val destination: AppDestination,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
)

private val TopTabs = listOf(
    NavTabItem(AppDestination.Home, "Home", Icons.Rounded.Home, Icons.Outlined.Home, "nav_home"),
    NavTabItem(AppDestination.Languages, "Languages", Icons.Rounded.Translate, Icons.Outlined.Translate, "nav_languages"),
    NavTabItem(AppDestination.Study, "Study", Icons.Rounded.MenuBook, Icons.Outlined.MenuBook, "nav_study"),
    NavTabItem(AppDestination.Progress, "Progress", Icons.Rounded.Insights, Icons.Outlined.Insights, "nav_progress")
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        StudyReminderHelper.ensureChannel(applicationContext)

        val db = EducatorDatabase.getInstance(applicationContext)
        val repository = EducatorRepository(db.educatorDao())
        val appPrefs = AppPreferences(applicationContext)

        setContent {
            GaursFastEducatorTheme {
                val viewModel: EducatorViewModel = viewModel(
                    factory = EducatorViewModel.Factory(repository)
                )
                GaursFastEducatorApp(viewModel = viewModel, appPrefs = appPrefs)
            }
        }
    }
}

@Composable
private fun GaursFastEducatorApp(
    viewModel: EducatorViewModel,
    appPrefs: AppPreferences
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val destination by viewModel.currentDestination.collectAsStateWithLifecycle()
    val toastMessage by viewModel.toastMessage.collectAsStateWithLifecycle()
    val teacherSettings by appPrefs.settings.collectAsStateWithLifecycle()
    val isOnline by rememberIsOnline()
    val snackbarHostState = remember { SnackbarHostState() }
    val musicPlayer = remember { StudyMusicPlayer() }
    val lifecycleOwner = LocalLifecycleOwner.current
    var isAppForeground by remember { mutableStateOf(true) }

    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            when (event) {
                Lifecycle.Event.ON_RESUME -> isAppForeground = true
                Lifecycle.Event.ON_PAUSE -> isAppForeground = false
                else -> {}
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
            musicPlayer.release()
        }
    }

    LaunchedEffect(
        isAppForeground,
        teacherSettings.musicEnabled,
        teacherSettings.musicTrackId,
        teacherSettings.musicVolume
    ) {
        val track = MusicTrack.fromId(teacherSettings.musicTrackId)
        musicPlayer.setTrack(track)
        musicPlayer.setVolume(teacherSettings.musicVolume)
        if (isAppForeground && teacherSettings.musicEnabled) {
            musicPlayer.start(track, teacherSettings.musicVolume)
        } else {
            musicPlayer.stop()
        }
    }

    LaunchedEffect(toastMessage) {
        toastMessage?.let {
            snackbarHostState.showSnackbar(it)
            viewModel.clearToast()
        }
    }

    val isTopLevel = destination is AppDestination.Home ||
        destination is AppDestination.Languages ||
        destination is AppDestination.Study ||
        destination is AppDestination.Progress

    fun startDailyChallenge() {
        val mixedQuestions = listOfNotNull(
            LanguageCurriculum.getCourse(uiState.stats.selectedLanguageCode).quizQuestions.firstOrNull(),
            StudyCurriculum.getLesson("vedic_ekadhikena")?.quizQuestions?.firstOrNull(),
            StudyCurriculum.getLesson("olymp_number_theory")?.quizQuestions?.firstOrNull(),
            StudyCurriculum.getLesson("ncert_photosynthesis")?.quizQuestions?.firstOrNull(),
            StudyCurriculum.getLesson("vedic_nikhilam")?.quizQuestions?.firstOrNull()
        )
        viewModel.navigateTo(
            AppDestination.Quiz(
                title = "Daily Mixed Challenge",
                track = StudyTrack.OLYMPIAD,
                subId = "daily_challenge",
                questions = mixedQuestions
            )
        )
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useRail = maxWidth >= 600.dp

        Scaffold(
            contentWindowInsets = WindowInsets.safeDrawing,
            snackbarHost = { SnackbarHost(snackbarHostState) },
            containerColor = MaterialTheme.colorScheme.background,
            bottomBar = {
                if (isTopLevel && !useRail) {
                    NavigationBar(
                        modifier = Modifier.navigationBarsPadding(),
                        containerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
                        tonalElevation = 3.dp
                    ) {
                        TopTabs.forEach { tab ->
                            val selected = destination == tab.destination
                            NavigationBarItem(
                                selected = selected,
                                onClick = { viewModel.switchTab(tab.destination) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = tab.label
                                    )
                                },
                                label = { Text(tab.label, style = MaterialTheme.typography.labelSmall) },
                                modifier = Modifier.testTag(tab.testTag)
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                // Live Offline Mode Banner when there is no network signal
                AnimatedVisibility(visible = !isOnline) {
                    Surface(
                        color = EducatorTheme.colors.ncertContainer,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("offline_mode_banner")
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.WifiOff,
                                contentDescription = "Offline mode active",
                                tint = EducatorTheme.colors.ncertAccent,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = "Offline Mode • No signal — all lessons, flashcards & quizzes work offline.",
                                style = MaterialTheme.typography.labelSmall,
                                color = EducatorTheme.colors.ncertAccent
                            )
                        }
                    }
                }

                Row(modifier = Modifier.weight(1f)) {
                    if (isTopLevel && useRail) {
                        NavigationRail(
                            containerColor = MaterialTheme.colorScheme.surfaceContainerLowest
                        ) {
                            TopTabs.forEach { tab ->
                                val selected = destination == tab.destination
                                NavigationRailItem(
                                    selected = selected,
                                    onClick = { viewModel.switchTab(tab.destination) },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                            contentDescription = tab.label
                                        )
                                    },
                                    label = { Text(tab.label) },
                                    modifier = Modifier.testTag(tab.testTag)
                                )
                            }
                        }
                    }

                    AnimatedContent(
                        targetState = destination,
                        transitionSpec = { fadeIn() togetherWith fadeOut() },
                        label = "app_navigation",
                        modifier = Modifier.weight(1f)
                    ) { dest ->
                        when (dest) {
                            is AppDestination.Home -> HomeScreen(
                                uiState = uiState,
                                onOpenLanguages = { viewModel.switchTab(AppDestination.Languages) },
                                onOpenStudyTrack = { track -> viewModel.navigateToStudyFiltered(track) },
                                onOpenConcept = { id -> viewModel.navigateTo(AppDestination.ConceptReader(id)) },
                                onOpenFlashcards = { code -> viewModel.navigateTo(AppDestination.Flashcards(code)) },
                                onOpenVedicTrainer = { sutraId -> viewModel.navigateTo(AppDestination.VedicTrainer(sutraId)) },
                                onOpenGrammarTeacher = { viewModel.navigateTo(AppDestination.GrammarTeacher) },
                                onOpenAccentStudio = { viewModel.navigateTo(AppDestination.EnglishAccentStudio) },
                                onOpenProgress = { viewModel.switchTab(AppDestination.Progress) },
                                onStartDailyChallenge = { startDailyChallenge() },
                                musicEnabled = teacherSettings.musicEnabled,
                                onToggleMusic = { appPrefs.setMusicEnabled(!teacherSettings.musicEnabled) }
                            )

                            is AppDestination.Languages -> LanguagesScreen(
                                uiState = uiState,
                                onSelectLanguage = viewModel::selectLanguage,
                                onStartFlashcards = { code -> viewModel.navigateTo(AppDestination.Flashcards(code)) },
                                onStartQuiz = { course ->
                                    viewModel.navigateTo(
                                        AppDestination.Quiz(
                                            title = "${course.name} Quiz",
                                            track = StudyTrack.LANGUAGES,
                                            subId = course.code,
                                            questions = course.quizQuestions
                                        )
                                    )
                                }
                            )

                            is AppDestination.Study -> StudyHubScreen(
                                uiState = uiState,
                                onSelectFilter = viewModel::setTrackFilter,
                                onSearchChange = viewModel::setSearchQuery,
                                onOpenLesson = { id -> viewModel.navigateTo(AppDestination.ConceptReader(id)) },
                                onOpenVedicTrainer = { sutraId -> viewModel.navigateTo(AppDestination.VedicTrainer(sutraId)) }
                            )

                            is AppDestination.Progress -> ProgressScreen(
                                uiState = uiState,
                                teacherSettings = teacherSettings,
                                onUpdateDailyGoal = viewModel::updateDailyGoal,
                                onUpdateReminder = { enabled, hour, minute ->
                                    appPrefs.setReminder(enabled, hour, minute)
                                },
                                onUpdateMusicEnabled = appPrefs::setMusicEnabled,
                                onUpdateMusicTrack = appPrefs::setMusicTrack,
                                onUpdateMusicVolume = appPrefs::setMusicVolume
                            )

                            is AppDestination.GrammarTeacher -> GrammarTeacherScreen(
                                selectedAccentCode = teacherSettings.englishAccentCode,
                                onOpenAccentStudio = { viewModel.navigateTo(AppDestination.EnglishAccentStudio) },
                                onStartQuiz = { lesson ->
                                    viewModel.navigateTo(
                                        AppDestination.Quiz(
                                            title = lesson.title,
                                            track = StudyTrack.LANGUAGES,
                                            subId = lesson.id,
                                            questions = lesson.quizQuestions
                                        )
                                    )
                                },
                                onBack = { viewModel.navigateBack() }
                            )

                            is AppDestination.EnglishAccentStudio -> EnglishAccentScreen(
                                selectedAccentCode = teacherSettings.englishAccentCode,
                                onSelectAccent = appPrefs::setEnglishAccent,
                                onBack = { viewModel.navigateBack() }
                            )

                            is AppDestination.Flashcards -> FlashcardDeckScreen(
                                languageCode = dest.languageCode,
                                onRateCard = viewModel::recordFlashcardReview,
                                onStartLanguageQuiz = { course ->
                                    viewModel.navigateTo(
                                        AppDestination.Quiz(
                                            title = "${course.name} Quiz",
                                            track = StudyTrack.LANGUAGES,
                                            subId = course.code,
                                            questions = course.quizQuestions
                                        )
                                    )
                                },
                                onBack = { viewModel.navigateBack() }
                            )

                            is AppDestination.ConceptReader -> {
                                val prog = uiState.conceptProgress[dest.conceptId]
                                ConceptDetailScreen(
                                    conceptId = dest.conceptId,
                                    isRead = prog?.isRead == true,
                                    isBookmarked = prog?.isBookmarked == true,
                                    fontScale = uiState.stats.readerFontScale,
                                    onAdjustFontScale = viewModel::adjustReaderFontScale,
                                    onToggleBookmark = viewModel::toggleBookmark,
                                    onMarkRead = viewModel::markConceptRead,
                                    onStartQuiz = { lesson ->
                                        viewModel.navigateTo(
                                            AppDestination.Quiz(
                                                title = "${lesson.title} Quiz",
                                                track = lesson.track,
                                                subId = lesson.id,
                                                questions = lesson.quizQuestions
                                            )
                                        )
                                    },
                                    onOpenVedicTrainer = { sutraId ->
                                        viewModel.navigateTo(AppDestination.VedicTrainer(sutraId))
                                    },
                                    onBack = { viewModel.navigateBack() }
                                )
                            }

                            is AppDestination.VedicTrainer -> VedicDrillScreen(
                                initialSutraId = dest.sutraId,
                                onProblemSolved = viewModel::recordVedicDrillSolved,
                                onBack = { viewModel.navigateBack() }
                            )

                            is AppDestination.Quiz -> QuizScreen(
                                title = dest.title,
                                track = dest.track,
                                subId = dest.subId,
                                questions = dest.questions,
                                onCompleteQuiz = { score, total, onXpReady ->
                                    viewModel.submitQuizResult(dest.title, dest.track, dest.subId, score, total, onXpReady)
                                },
                                onDone = { viewModel.navigateBack() }
                            )
                        }
                    }
                }
            }
        }
    }
}
