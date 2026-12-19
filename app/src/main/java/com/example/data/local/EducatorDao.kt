package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface EducatorDao {
    @Query("SELECT * FROM user_stats WHERE id = 1")
    fun observeUserStats(): Flow<UserStatsEntity?>

    @Query("SELECT * FROM user_stats WHERE id = 1")
    suspend fun getUserStatsOnce(): UserStatsEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertUserStats(stats: UserStatsEntity)

    @Query("SELECT * FROM study_days WHERE epochDay >= :fromEpochDay ORDER BY epochDay ASC")
    fun observeStudyDaysSince(fromEpochDay: Long): Flow<List<StudyDayEntity>>

    @Query("SELECT * FROM study_days WHERE epochDay = :epochDay")
    suspend fun getStudyDayOnce(epochDay: Long): StudyDayEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertStudyDay(day: StudyDayEntity)

    @Query("SELECT * FROM flashcard_progress")
    fun observeAllFlashcardProgress(): Flow<List<FlashcardProgressEntity>>

    @Query("SELECT * FROM flashcard_progress WHERE cardId = :cardId")
    suspend fun getFlashcardProgressOnce(cardId: String): FlashcardProgressEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertFlashcardProgress(progress: FlashcardProgressEntity)

    @Query("SELECT * FROM concept_progress")
    fun observeAllConceptProgress(): Flow<List<ConceptProgressEntity>>

    @Query("SELECT * FROM concept_progress WHERE conceptId = :conceptId")
    suspend fun getConceptProgressOnce(conceptId: String): ConceptProgressEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertConceptProgress(progress: ConceptProgressEntity)

    @Query("SELECT * FROM quiz_attempts ORDER BY completedAt DESC LIMIT 25")
    fun observeRecentQuizAttempts(): Flow<List<QuizAttemptEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertQuizAttempt(attempt: QuizAttemptEntity)
}
