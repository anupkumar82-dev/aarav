package com.example.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.curriculum.LanguageCurriculum
import com.example.data.curriculum.StudyCurriculum
import com.example.data.local.ConceptProgressEntity
import com.example.data.local.FlashcardProgressEntity
import com.example.data.local.QuizAttemptEntity
import com.example.data.local.StudyDayEntity
import com.example.data.local.UserStatsEntity
import com.example.data.model.AchievementBadge
import com.example.data.model.AppDestination
import com.example.data.model.StudyTrack
import com.example.data.repository.EducatorRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class EducatorUiState(
    val stats: UserStatsEntity = UserStatsEntity(),
    val todayEpochDay: Long = 0L,
    val studyDays: Map<Long, StudyDayEntity> = emptyMap(),
    val flashcardProgress: Map<String, FlashcardProgressEntity> = emptyMap(),
    val conceptProgress: Map<String, ConceptProgressEntity> = emptyMap(),
    val recentQuizzes: List<QuizAttemptEntity> = emptyList(),
    val selectedTrackFilter: StudyTrack? = null,
    val searchQuery: String = ""
) {
    val level: Int get() = (stats.totalXp / 100) + 1
    val xpIntoLevel: Int get() = stats.totalXp % 100
    val levelTitle: String
        get() = when {
            level >= 10 -> "Grand Scholar"
            level >= 7 -> "Olympiad Sage"
            level >= 5 -> "Sutra Master"
            level >= 3 -> "Swift Thinker"
            level >= 2 -> "Focused Learner"
            else -> "Curious Starter"
        }

    val masteredCardsCount: Int
        get() = flashcardProgress.values.count { it.masteryLevel >= 3 }

    val totalCardsCount: Int get() = LanguageCurriculum.allCards.size

    fun readCountFor(track: StudyTrack): Int =
        StudyCurriculum.getByTrack(track).count { conceptProgress[it.id]?.isRead == true }

    fun totalCountFor(track: StudyTrack): Int =
        StudyCurriculum.getByTrack(track).size

    fun languageMasteryCount(code: String): Int {
        val ids = LanguageCurriculum.getCourse(code).cards.map { it.id }.toSet()
        return flashcardProgress.values.count { it.cardId in ids && it.masteryLevel >= 2 }
    }

    val achievements: List<AchievementBadge>
        get() {
            val totalRead = conceptProgress.values.count { it.isRead }
            val perfectQuiz = recentQuizzes.any { it.totalQuestions > 0 && it.score == it.totalQuestions }
            val vedicRead = readCountFor(StudyTrack.VEDIC_MATHS)
            val ncertRead = readCountFor(StudyTrack.NCERT)
            val olympiadRead = readCountFor(StudyTrack.OLYMPIAD)
            return listOf(
                AchievementBadge(
                    id = "first_step",
                    title = "First Spark",
                    description = "Earn your first 20 XP",
                    isUnlocked = stats.totalXp >= 20,
                    progressLabel = "${stats.totalXp.coerceAtMost(20)}/20 XP"
                ),
                AchievementBadge(
                    id = "streak_3",
                    title = "3-Day Flame",
                    description = "Build a 3-day study streak",
                    isUnlocked = stats.longestStreak >= 3,
                    progressLabel = "${stats.longestStreak.coerceAtMost(3)}/3 days"
                ),
                AchievementBadge(
                    id = "polyglot",
                    title = "Word Collector",
                    description = "Master 5 language flashcards",
                    isUnlocked = masteredCardsCount >= 5,
                    progressLabel = "${masteredCardsCount.coerceAtMost(5)}/5 cards"
                ),
                AchievementBadge(
                    id = "vedic_sprinter",
                    title = "Sutra Sprinter",
                    description = "Read 2 Vedic Maths sutras",
                    isUnlocked = vedicRead >= 2,
                    progressLabel = "${vedicRead.coerceAtMost(2)}/2 sutras"
                ),
                AchievementBadge(
                    id = "ncert_scholar",
                    title = "NCERT Reader",
                    description = "Complete 2 NCERT chapters",
                    isUnlocked = ncertRead >= 2,
                    progressLabel = "${ncertRead.coerceAtMost(2)}/2 chapters"
                ),
                AchievementBadge(
                    id = "olympiad_ace",
                    title = "Olympiad Thinker",
                    description = "Complete 2 Olympiad guides",
                    isUnlocked = olympiadRead >= 2,
                    progressLabel = "${olympiadRead.coerceAtMost(2)}/2 guides"
                ),
                AchievementBadge(
                    id = "perfectionist",
                    title = "Sharp Mind",
                    description = "Score 100% on any quiz",
                    isUnlocked = perfectQuiz,
                    progressLabel = if (perfectQuiz) "Achieved!" else "${recentQuizzes.size} quizzes"
                ),
                AchievementBadge(
                    id = "scholar_5",
                    title = "Bookworm",
                    description = "Complete 5 concept readings",
                    isUnlocked = totalRead >= 5,
                    progressLabel = "${totalRead.coerceAtMost(5)}/5 read"
                )
            )
        }
}

class EducatorViewModel(
    private val repository: EducatorRepository
) : ViewModel() {

    private val _backStack = MutableStateFlow<List<AppDestination>>(listOf(AppDestination.Home))
    val currentDestination: StateFlow<AppDestination> = _backStack
        .combine(_backStack) { stack, _ -> stack.lastOrNull() ?: AppDestination.Home }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), AppDestination.Home)

    private val _selectedTrackFilter = MutableStateFlow<StudyTrack?>(null)
    private val _searchQuery = MutableStateFlow("")
    private val _toastMessage = MutableStateFlow<String?>(null)
    val toastMessage: StateFlow<String?> = _toastMessage.asStateFlow()

    val uiState: StateFlow<EducatorUiState> = combine(
        repository.userStats,
        repository.observeLast14Days(),
        repository.flashcardProgress,
        repository.conceptProgress,
        repository.recentQuizAttempts
    ) { stats, days, cards, concepts, quizzes ->
        EducatorUiState(
            stats = stats,
            todayEpochDay = repository.currentEpochDay(),
            studyDays = days.associateBy { it.epochDay },
            flashcardProgress = cards.associateBy { it.cardId },
            conceptProgress = concepts.associateBy { it.conceptId },
            recentQuizzes = quizzes
        )
    }.combine(_selectedTrackFilter) { state, filter ->
        state.copy(selectedTrackFilter = filter)
    }.combine(_searchQuery) { state, query ->
        state.copy(searchQuery = query)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = EducatorUiState(todayEpochDay = repository.currentEpochDay())
    )

    fun switchTab(tab: AppDestination) {
        _backStack.value = listOf(tab)
    }

    fun navigateTo(destination: AppDestination) {
        _backStack.value = _backStack.value + destination
    }

    fun navigateToStudyFiltered(track: StudyTrack?) {
        _selectedTrackFilter.value = track
        _backStack.value = listOf(AppDestination.Study)
    }

    fun navigateBack(): Boolean {
        val stack = _backStack.value
        return if (stack.size > 1) {
            _backStack.value = stack.dropLast(1)
            true
        } else if (stack.firstOrNull() != AppDestination.Home) {
            _backStack.value = listOf(AppDestination.Home)
            true
        } else {
            false
        }
    }

    fun setTrackFilter(track: StudyTrack?) {
        _selectedTrackFilter.value = track
    }

    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun selectLanguage(code: String) {
        viewModelScope.launch { repository.selectLanguage(code) }
    }

    fun updateDailyGoal(goalXp: Int) {
        viewModelScope.launch {
            repository.updateDailyGoal(goalXp)
            _toastMessage.value = "Daily goal updated to $goalXp XP"
        }
    }

    fun adjustReaderFontScale(delta: Float) {
        val current = uiState.value.stats.readerFontScale
        viewModelScope.launch {
            repository.updateReaderFontScale((current + delta).coerceIn(0.85f, 1.35f))
        }
    }

    fun recordFlashcardReview(cardId: String, languageCode: String, rating: Int) {
        viewModelScope.launch {
            repository.recordFlashcardReview(cardId, languageCode, rating)
        }
    }

    fun toggleBookmark(conceptId: String, track: StudyTrack) {
        viewModelScope.launch { repository.toggleConceptBookmark(conceptId, track) }
    }

    fun markConceptRead(conceptId: String, track: StudyTrack) {
        viewModelScope.launch {
            val newlyRead = repository.markConceptRead(conceptId, track)
            if (newlyRead) {
                _toastMessage.value = "Lesson completed! +20 XP"
            }
        }
    }

    fun recordVedicDrillSolved(sutraId: String) {
        viewModelScope.launch { repository.recordVedicDrillSolved(sutraId) }
    }

    fun submitQuizResult(
        title: String,
        track: StudyTrack,
        subId: String,
        score: Int,
        totalQuestions: Int,
        onXpEarned: (Int) -> Unit
    ) {
        viewModelScope.launch {
            val earned = repository.recordQuizResult(title, track, subId, score, totalQuestions)
            onXpEarned(earned)
        }
    }

    fun clearToast() {
        _toastMessage.value = null
    }

    class Factory(private val repository: EducatorRepository) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return EducatorViewModel(repository) as T
        }
    }
}
