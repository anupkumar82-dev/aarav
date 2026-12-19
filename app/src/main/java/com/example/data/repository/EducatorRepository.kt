package com.example.data.repository

import com.example.data.local.ConceptProgressEntity
import com.example.data.local.EducatorDao
import com.example.data.local.FlashcardProgressEntity
import com.example.data.local.QuizAttemptEntity
import com.example.data.local.StudyDayEntity
import com.example.data.local.UserStatsEntity
import com.example.data.model.StudyTrack
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.util.concurrent.TimeUnit

class EducatorRepository(private val dao: EducatorDao) {

    fun currentEpochDay(): Long =
        TimeUnit.MILLISECONDS.toDays(System.currentTimeMillis())

    val userStats: Flow<UserStatsEntity> = dao.observeUserStats().map { stats ->
        val today = currentEpochDay()
        val base = stats ?: UserStatsEntity(todayDateEpochDay = today)
        // Reset daily XP display if a new day has started, and break streak only if >1 day missed
        val refreshedTodayXp = if (base.todayDateEpochDay == today) base.todayXp else 0
        val activeStreak = if (base.lastStudyEpochDay == -1L ||
            today - base.lastStudyEpochDay <= 1L
        ) {
            base.currentStreak
        } else {
            0
        }
        base.copy(
            todayXp = refreshedTodayXp,
            todayDateEpochDay = today,
            currentStreak = activeStreak
        )
    }

    fun observeLast14Days(): Flow<List<StudyDayEntity>> =
        dao.observeStudyDaysSince(currentEpochDay() - 13L)

    val flashcardProgress: Flow<List<FlashcardProgressEntity>> =
        dao.observeAllFlashcardProgress()

    val conceptProgress: Flow<List<ConceptProgressEntity>> =
        dao.observeAllConceptProgress()

    val recentQuizAttempts: Flow<List<QuizAttemptEntity>> =
        dao.observeRecentQuizAttempts()

    suspend fun selectLanguage(code: String) {
        val current = getOrInitStats()
        dao.upsertUserStats(current.copy(selectedLanguageCode = code))
    }

    suspend fun updateDailyGoal(goalXp: Int) {
        val current = getOrInitStats()
        dao.upsertUserStats(current.copy(dailyGoalXp = goalXp.coerceIn(10, 100)))
    }

    suspend fun updateReaderFontScale(scale: Float) {
        val current = getOrInitStats()
        dao.upsertUserStats(current.copy(readerFontScale = scale.coerceIn(0.85f, 1.35f)))
    }

    suspend fun recordFlashcardReview(cardId: String, languageCode: String, rating: Int) {
        // rating: 0=Again, 1=Hard, 2=Good, 3=Mastered
        val existing = dao.getFlashcardProgressOnce(cardId)
            ?: FlashcardProgressEntity(cardId = cardId, languageCode = languageCode)

        val newMastery = when (rating) {
            0 -> 0
            1 -> (existing.masteryLevel).coerceAtLeast(1)
            2 -> (existing.masteryLevel + 1).coerceAtMost(3)
            else -> 3
        }
        val wasCorrect = rating >= 2
        dao.upsertFlashcardProgress(
            existing.copy(
                masteryLevel = newMastery,
                timesReviewed = existing.timesReviewed + 1,
                timesCorrect = existing.timesCorrect + if (wasCorrect) 1 else 0,
                lastReviewedAt = System.currentTimeMillis()
            )
        )
        val xp = if (rating >= 2) 4 else 1
        awardStudyActivity(xpDelta = xp, cardsDelta = 1)
    }

    suspend fun toggleConceptBookmark(conceptId: String, track: StudyTrack) {
        val existing = dao.getConceptProgressOnce(conceptId)
            ?: ConceptProgressEntity(conceptId = conceptId, track = track.name)
        dao.upsertConceptProgress(
            existing.copy(isBookmarked = !existing.isBookmarked)
        )
    }

    suspend fun markConceptRead(conceptId: String, track: StudyTrack): Boolean {
        val existing = dao.getConceptProgressOnce(conceptId)
            ?: ConceptProgressEntity(conceptId = conceptId, track = track.name)
        val newlyRead = !existing.isRead
        dao.upsertConceptProgress(
            existing.copy(
                isRead = true,
                lastStudiedAt = System.currentTimeMillis()
            )
        )
        if (newlyRead) {
            awardStudyActivity(xpDelta = 20, lessonsDelta = 1)
        }
        return newlyRead
    }

    suspend fun recordVedicDrillSolved(sutraId: String) {
        awardStudyActivity(xpDelta = 5, cardsDelta = 0)
        val conceptId = "vedic_$sutraId"
        val existing = dao.getConceptProgressOnce(conceptId)
        if (existing != null) {
            dao.upsertConceptProgress(existing.copy(lastStudiedAt = System.currentTimeMillis()))
        }
    }

    suspend fun recordQuizResult(
        title: String,
        track: StudyTrack,
        subId: String,
        score: Int,
        totalQuestions: Int
    ): Int {
        val accuracy = if (totalQuestions > 0) score.toFloat() / totalQuestions else 0f
        val baseXp = score * 6
        val bonus = if (accuracy >= 1f && totalQuestions >= 2) 10 else 0
        val earnedXp = (baseXp + bonus).coerceAtLeast(4)

        dao.insertQuizAttempt(
            QuizAttemptEntity(
                title = title,
                track = track.name,
                subId = subId,
                score = score,
                totalQuestions = totalQuestions,
                xpEarned = earnedXp,
                completedAt = System.currentTimeMillis()
            )
        )

        if (track != StudyTrack.LANGUAGES) {
            val existing = dao.getConceptProgressOnce(subId)
                ?: ConceptProgressEntity(conceptId = subId, track = track.name)
            val bestScore = maxOf(existing.bestQuizScore, score)
            dao.upsertConceptProgress(
                existing.copy(
                    bestQuizScore = bestScore,
                    totalQuizQuestions = maxOf(existing.totalQuizQuestions, totalQuestions),
                    lastStudiedAt = System.currentTimeMillis()
                )
            )
        }

        awardStudyActivity(xpDelta = earnedXp, quizzesDelta = 1)
        return earnedXp
    }

    private suspend fun getOrInitStats(): UserStatsEntity {
        val today = currentEpochDay()
        return dao.getUserStatsOnce() ?: UserStatsEntity(todayDateEpochDay = today)
    }

    private suspend fun awardStudyActivity(
        xpDelta: Int,
        lessonsDelta: Int = 0,
        cardsDelta: Int = 0,
        quizzesDelta: Int = 0
    ) {
        val today = currentEpochDay()
        val stats = getOrInitStats()

        val newStreak = when {
            stats.lastStudyEpochDay == today -> stats.currentStreak.coerceAtLeast(1)
            stats.lastStudyEpochDay == today - 1L -> stats.currentStreak + 1
            else -> 1
        }
        val newLongest = maxOf(stats.longestStreak, newStreak)
        val newTodayXp = (if (stats.todayDateEpochDay == today) stats.todayXp else 0) + xpDelta

        dao.upsertUserStats(
            stats.copy(
                totalXp = stats.totalXp + xpDelta,
                currentStreak = newStreak,
                longestStreak = newLongest,
                lastStudyEpochDay = today,
                todayXp = newTodayXp,
                todayDateEpochDay = today
            )
        )

        val day = dao.getStudyDayOnce(today) ?: StudyDayEntity(epochDay = today)
        dao.upsertStudyDay(
            day.copy(
                xpEarned = day.xpEarned + xpDelta,
                lessonsCompleted = day.lessonsCompleted + lessonsDelta,
                cardsReviewed = day.cardsReviewed + cardsDelta,
                quizzesTaken = day.quizzesTaken + quizzesDelta
            )
        )
    }
}
