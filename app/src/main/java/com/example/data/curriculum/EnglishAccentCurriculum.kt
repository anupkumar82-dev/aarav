package com.example.data.curriculum

import androidx.compose.runtime.Immutable

@Immutable
data class EnglishAccentProfile(
    val localeTag: String,
    val name: String,
    val shortCode: String,
    val badge: String,
    val summary: String,
    val keyTraits: List<String>
)

@Immutable
data class AccentComparisonWord(
    val id: String,
    val word: String,
    val american: String,
    val british: String,
    val australian: String,
    val canadian: String,
    val sampleSentence: String,
    val tip: String
)

object EnglishAccentCurriculum {

    val accents: List<EnglishAccentProfile> = listOf(
        EnglishAccentProfile(
            localeTag = "en-US",
            name = "American",
            shortCode = "US",
            badge = "General American",
            summary = "Strong 'r' sound (rhotic), flapped 't' in words like 'water' (sounds close to 'wadder'), and flat 'a' in 'bath'.",
            keyTraits = listOf(
                "Pronounce every 'R' clearly: car, park, teacher",
                "Flap 'T' between vowels: water → 'WAH-der', better → 'BEH-der'",
                "Spelling: color, center, organize, traveler"
            )
        ),
        EnglishAccentProfile(
            localeTag = "en-GB",
            name = "British",
            shortCode = "UK",
            badge = "Received Pronunciation",
            summary = "Crisp 't' sounds, dropped final 'r' (non-rhotic) unless followed by a vowel, and broad 'ah' sound in 'bath' and 'can't'.",
            keyTraits = listOf(
                "Soften final 'R': car → 'cah', water → 'WAW-tuh'",
                "Crisp clear 'T': better → 'BEH-tuh', bottle → 'BOH-tul'",
                "Spelling: colour, centre, organise, traveller"
            )
        ),
        EnglishAccentProfile(
            localeTag = "en-AU",
            name = "Australian",
            shortCode = "AU",
            badge = "General Australian",
            summary = "Relaxed, musical vowel shifts: 'day' leans toward 'die', non-rhotic 'r', and friendly rising intonation.",
            keyTraits = listOf(
                "Soft final 'R': car → 'cah', sister → 'SIS-tah'",
                "Bright vowel glide: today → 'to-DIE', mate → 'myte'",
                "Spelling follows British style: colour, centre, neighbour"
            )
        ),
        EnglishAccentProfile(
            localeTag = "en-CA",
            name = "Canadian",
            shortCode = "CA",
            badge = "Standard Canadian",
            summary = "Clear rhotic 'r' like American, softer raised diphthongs in 'about' and 'house', and British-influenced spelling.",
            keyTraits = listOf(
                "Clear 'R' like US: car, teacher, morning",
                "Canadian Raising: 'out' and 'about' have a crisp tighter vowel",
                "Spelling mix: colour, centre, organize, cheque"
            )
        )
    )

    val comparisonWords: List<AccentComparisonWord> = listOf(
        AccentComparisonWord(
            id = "ac_water",
            word = "Water",
            american = "WAH-der",
            british = "WAW-tuh",
            australian = "WAW-dah",
            canadian = "WAH-der",
            sampleSentence = "Could I please have a glass of cold water?",
            tip = "Notice how US/CA flap the 't' and keep the 'r', while UK/AU soften the ending."
        ),
        AccentComparisonWord(
            id = "ac_schedule",
            word = "Schedule",
            american = "SKED-jool",
            british = "SHED-yool",
            australian = "SHED-yool",
            canadian = "SKED-jool / SHED-yool",
            sampleSentence = "Let's review our study schedule for tomorrow.",
            tip = "One of the most famous US ('sk-') vs UK/AU ('sh-') accent differences!"
        ),
        AccentComparisonWord(
            id = "ac_tomato",
            word = "Tomato",
            american = "tuh-MAY-doh",
            british = "tuh-MAH-toh",
            australian = "tuh-MAH-toh",
            canadian = "tuh-MAY-doh",
            sampleSentence = "Fresh tomato salad makes a healthy lunch.",
            tip = "US and Canadian speakers use the 'MAY' vowel; British and Australian speakers use 'MAH'."
        ),
        AccentComparisonWord(
            id = "ac_cant",
            word = "Can't",
            american = "kant (flat a)",
            british = "kahnt (broad a)",
            australian = "kahnt (broad a)",
            canadian = "kant (flat a)",
            sampleSentence = "I can't wait to master English accents.",
            tip = "In UK and AU English, 'can' and 'can't' have noticeably different vowel sounds."
        ),
        AccentComparisonWord(
            id = "ac_about",
            word = "About",
            american = "uh-BOWT",
            british = "uh-BOWT",
            australian = "uh-BAEOT",
            canadian = "uh-BOUT (raised)",
            sampleSentence = "Tell me about your favorite book.",
            tip = "Listen closely for the tighter 'ou' diphthong in Canadian English!"
        ),
        AccentComparisonWord(
            id = "ac_aluminum",
            word = "Aluminum / Aluminium",
            american = "uh-LOO-mih-num",
            british = "al-yoo-MIN-ee-um",
            australian = "al-yoo-MIN-ee-um",
            canadian = "uh-LOO-mih-num",
            sampleSentence = "Aluminum is a lightweight metal used in aircraft.",
            tip = "Notice the extra syllable '-i-' in British & Australian English ('aluminium')."
        )
    )

    val fluencyDrills: List<String> = listOf(
        "Good morning! Today I am practicing clear pronunciation and confident grammar.",
        "Better late than never, but practicing a little every day is even better.",
        "She bought a hot cup of coffee at the corner library on Saturday.",
        "Knowledge grows fastest when you read, listen, speak, and review consistently."
    )

    fun getAccent(localeTag: String): EnglishAccentProfile =
        accents.firstOrNull { it.localeTag == localeTag } ?: accents.first()
}
