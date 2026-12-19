package com.example.data.model

import androidx.compose.runtime.Immutable

enum class StudyTrack(val displayName: String, val shortLabel: String) {
    LANGUAGES("Languages", "Languages"),
    VEDIC_MATHS("Vedic Maths", "Vedic"),
    OLYMPIAD("Olympiads", "Olympiad"),
    NCERT("NCERT Reader", "NCERT")
}

@Immutable
data class LanguageCourse(
    val code: String,
    val name: String,
    val nativeName: String,
    val greetingGlyph: String,
    val tagline: String,
    val ttsLocaleTag: String,
    val cards: List<FlashcardItem>,
    val quizQuestions: List<QuizQuestion>
)

@Immutable
data class FlashcardItem(
    val id: String,
    val languageCode: String,
    val frontWord: String,
    val transliteration: String,
    val pronunciationGuide: String,
    val meaning: String,
    val partOfSpeech: String,
    val exampleNative: String,
    val exampleMeaning: String,
    val culturalNote: String = ""
)

@Immutable
data class ReadingSection(
    val heading: String,
    val body: String,
    val workedSteps: List<String> = emptyList(),
    val highlightBox: String? = null
)

@Immutable
data class ConceptLesson(
    val id: String,
    val track: StudyTrack,
    val badge: String,
    val title: String,
    val subtitle: String,
    val readMinutes: Int,
    val difficulty: String,
    val whyItMatters: String,
    val sections: List<ReadingSection>,
    val keyTakeaways: List<String>,
    val keyTerms: List<Pair<String, String>>,
    val vedicSutraId: String? = null,
    val quizQuestions: List<QuizQuestion>
)

@Immutable
data class QuizQuestion(
    val id: String,
    val prompt: String,
    val subPrompt: String? = null,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String
)

@Immutable
data class VedicPracticeProblem(
    val sutraId: String,
    val sutraName: String,
    val expression: String,
    val answer: Int,
    val steps: List<String>,
    val shortcutRule: String
)

@Immutable
data class AchievementBadge(
    val id: String,
    val title: String,
    val description: String,
    val isUnlocked: Boolean,
    val progressLabel: String
)

sealed interface AppDestination {
    data object Home : AppDestination
    data object Languages : AppDestination
    data object Study : AppDestination
    data object Progress : AppDestination
    data object GrammarTeacher : AppDestination
    data object EnglishAccentStudio : AppDestination
    data class Flashcards(val languageCode: String) : AppDestination
    data class ConceptReader(val conceptId: String) : AppDestination
    data class VedicTrainer(val sutraId: String) : AppDestination
    data class Quiz(
        val title: String,
        val track: StudyTrack,
        val subId: String,
        val questions: List<QuizQuestion>
    ) : AppDestination
}
