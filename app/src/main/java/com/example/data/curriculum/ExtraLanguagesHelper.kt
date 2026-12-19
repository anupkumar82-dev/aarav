package com.example.data.curriculum

import com.example.data.model.FlashcardItem
import com.example.data.model.LanguageCourse
import com.example.data.model.QuizQuestion

data class VocabSpec(
    val word: String,
    val translit: String,
    val meaning: String,
    val pos: String = "Expression"
)

object LanguageRegions {
    private val regionMap = mapOf(
        "sa" to "India", "hi" to "India", "bn" to "India", "te" to "India", "mr" to "India",
        "ta" to "India", "gu" to "India", "ur" to "India", "kn" to "India", "ml" to "India",
        "or" to "India", "pa" to "India", "as" to "India", "mai" to "India", "ne" to "India",
        "si" to "India", "ks" to "India", "sd" to "India", "kok" to "India", "mni" to "India",
        "doi" to "India", "bho" to "India",
        "es" to "Europe", "fr" to "Europe", "de" to "Europe", "it" to "Europe", "pt" to "Europe",
        "ru" to "Europe", "nl" to "Europe", "pl" to "Europe", "el" to "Europe", "sv" to "Europe",
        "no" to "Europe", "da" to "Europe", "fi" to "Europe", "cs" to "Europe", "hu" to "Europe",
        "ro" to "Europe", "uk" to "Europe", "bg" to "Europe", "hr" to "Europe", "sr" to "Europe",
        "sk" to "Europe", "sl" to "Europe", "lt" to "Europe", "lv" to "Europe", "et" to "Europe",
        "ga" to "Europe", "cy" to "Europe", "gd" to "Europe", "ca" to "Europe", "eu" to "Europe",
        "gl" to "Europe", "is" to "Europe", "sq" to "Europe", "mk" to "Europe", "mt" to "Europe",
        "lb" to "Europe",
        "ja" to "Asia", "ko" to "Asia", "zh" to "Asia", "vi" to "Asia", "th" to "Asia",
        "id" to "Asia", "ms" to "Asia", "tl" to "Asia", "my" to "Asia", "km" to "Asia",
        "lo" to "Asia", "yue" to "Asia", "jv" to "Asia", "su" to "Asia", "ceb" to "Asia",
        "mn" to "Asia", "bo" to "Asia",
        "ar" to "Middle East", "tr" to "Middle East", "fa" to "Middle East", "he" to "Middle East",
        "ps" to "Middle East", "ku" to "Middle East", "az" to "Middle East", "hy" to "Middle East",
        "ka" to "Middle East", "kk" to "Middle East", "uz" to "Middle East", "ky" to "Middle East",
        "tg" to "Middle East",
        "sw" to "Africa", "yo" to "Africa", "ig" to "Africa", "ha" to "Africa", "zu" to "Africa",
        "xh" to "Africa", "am" to "Africa", "so" to "Africa", "af" to "Africa", "sn" to "Africa",
        "mg" to "Africa", "rw" to "Africa", "wo" to "Africa", "ny" to "Africa", "om" to "Africa",
        "ti" to "Africa",
        "qu" to "Americas & Pacific", "gn" to "Americas & Pacific", "ht" to "Americas & Pacific",
        "mi" to "Americas & Pacific", "sm" to "Americas & Pacific", "haw" to "Americas & Pacific"
    )

    val allRegions = listOf("India", "Europe", "Asia", "Middle East", "Africa", "Americas & Pacific")

    fun regionOf(code: String): String = regionMap[code] ?: "World"
}

internal fun compactCourse(
    code: String,
    name: String,
    nativeName: String,
    glyph: String,
    tagline: String,
    localeTag: String,
    vocab: List<VocabSpec>
): LanguageCourse {
    val cards = vocab.mapIndexed { idx, v ->
        FlashcardItem(
            id = "${code}_${idx + 1}",
            languageCode = code,
            frontWord = v.word,
            transliteration = v.translit,
            pronunciationGuide = v.translit,
            meaning = v.meaning,
            partOfSpeech = v.pos,
            exampleNative = v.word,
            exampleMeaning = "${v.translit} — ${v.meaning} ($name)"
        )
    }

    val questions = cards.take(5).mapIndexed { idx, target ->
        val distractors = cards
            .filter { it.id != target.id }
            .map { it.meaning }
            .distinct()
            .take(3)
        val options = (listOf(target.meaning) + distractors).sortedBy { (it.hashCode() + idx * 31) and 0xFFFF }
        val correctIdx = options.indexOf(target.meaning).coerceAtLeast(0)
        QuizQuestion(
            id = "${code}_q${idx + 1}",
            prompt = if (idx % 2 == 0) {
                "What does '${target.frontWord} (${target.transliteration})' mean in $name?"
            } else {
                "Translate '${target.frontWord}' ($name)."
            },
            subPrompt = target.partOfSpeech,
            options = options,
            correctIndex = correctIdx,
            explanation = "'${target.frontWord}' (${target.transliteration}) means '${target.meaning}' in $name."
        )
    }

    return LanguageCourse(
        code = code,
        name = name,
        nativeName = nativeName,
        greetingGlyph = glyph,
        tagline = tagline,
        ttsLocaleTag = localeTag,
        cards = cards,
        quizQuestions = questions
    )
}
