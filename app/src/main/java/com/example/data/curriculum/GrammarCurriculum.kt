package com.example.data.curriculum

import androidx.compose.runtime.Immutable
import com.example.data.model.QuizQuestion

enum class GrammarLanguage(val displayName: String, val badge: String) {
    ENGLISH("English Grammar", "English"),
    HINDI("हिन्दी व्याकरण", "Hindi")
}

@Immutable
data class WrongRightExample(
    val wrong: String,
    val right: String,
    val reason: String
)

@Immutable
data class GrammarLesson(
    val id: String,
    val language: GrammarLanguage,
    val level: String,
    val title: String,
    val subtitle: String,
    val formula: String,
    val rulePoints: List<String>,
    val examples: List<WrongRightExample>,
    val hindiBridge: String,
    val quizQuestions: List<QuizQuestion>
)

object GrammarCurriculum {

    val lessons: List<GrammarLesson> = listOf(
        // ==================== ENGLISH GRAMMAR ====================
        GrammarLesson(
            id = "en_tenses",
            language = GrammarLanguage.ENGLISH,
            level = "Essential",
            title = "Tenses Made Crystal Clear",
            subtitle = "Present, Past & Future without memorizing confusing charts",
            formula = "Simple: Subject + V1/V2/will+V1  |  Continuous: be + V-ing  |  Perfect: have/had + V3",
            rulePoints = listOf(
                "Simple Present is for habits & universal truths: 'The sun rises in the east.'",
                "Present Continuous is for actions happening RIGHT NOW: 'I am reading.'",
                "Present Perfect links past to now (no specific past time!): 'I have finished my work.'",
                "Use Simple Past when a finished time word appears: 'yesterday', 'last week', 'in 2020'."
            ),
            examples = listOf(
                WrongRightExample("He go to school every day.", "He goes to school every day.", "With he/she/it in Simple Present, add -s or -es to the verb."),
                WrongRightExample("I have seen him yesterday.", "I saw him yesterday.", "'Yesterday' is a finished past time — use Simple Past, not Present Perfect."),
                WrongRightExample("She is knowing the answer.", "She knows the answer.", "Stative verbs like know, like, believe rarely take -ing.")
            ),
            hindiBridge = "Hindi bridge: ता है/ती है → Simple Present | रहा है/रही है → Continuous | चुका है/लिया है → Present Perfect",
            quizQuestions = listOf(
                QuizQuestion("en_t1", "Choose the correct sentence:", null, listOf("She go to the library.", "She goes to the library.", "She going to library.", "She gone to library."), 1, "Third-person singular 'she' takes '-es' in Simple Present → 'goes'."),
                QuizQuestion("en_t2", "Which sentence is correct with 'yesterday'?", null, listOf("I have met him yesterday.", "I met him yesterday.", "I had meet him yesterday.", "I meet him yesterday."), 1, "Finished time markers like 'yesterday' always require Simple Past ('met')."),
                QuizQuestion("en_t3", "Fill in: 'By 9 PM tonight, they ____ dinner.'", "Future Perfect", listOf("eat", "will have eaten", "are eating", "ate"), 1, "Actions completed before a future moment use 'will have + V3'."),
                QuizQuestion("en_t4", "Choose the natural form for a stative verb:", null, listOf("I am believing you.", "I believe you.", "I believing you.", "I was believe you."), 1, "'Believe' describes a state, not an ongoing physical action.")
            )
        ),
        GrammarLesson(
            id = "en_articles_prep",
            language = GrammarLanguage.ENGLISH,
            level = "Core",
            title = "Articles (a/an/the) & In/On/At",
            subtitle = "Choose by SOUND for a/an and by zoom-level for prepositions",
            formula = "AT = exact point (7 PM, door)  •  ON = surface/day (Monday, table)  •  IN = space/month (June, box)",
            rulePoints = listOf(
                "Use 'an' before a vowel SOUND (an hour, an umbrella), NOT just a vowel letter!",
                "Use 'a' before a consonant SOUND (a university = 'yoo-ni-versity', a European).",
                "Use 'the' when both speaker and listener know the exact item, or for unique things (the moon, the Himalayas).",
                "Time zoom rule: IN (years, months) → ON (days, dates) → AT (exact clock time)."
            ),
            examples = listOf(
                WrongRightExample("He is a honest teacher.", "He is an honest teacher.", "'Honest' starts with a silent 'h' and a vowel sound ('oh-nest')."),
                WrongRightExample("She studies in an university.", "She studies in a university.", "'University' begins with a consonant 'y' sound ('yoo')."),
                WrongRightExample("The exam is in Monday at morning.", "The exam is on Monday morning.", "Use 'on' for days of the week, never 'in'.")
            ),
            hindiBridge = "Hindi bridge: 'में' is often in/inside, 'पर' is on, and exact घड़ी का समय takes 'at' (at 6 o'clock).",
            quizQuestions = listOf(
                QuizQuestion("en_a1", "Choose the right article: 'It takes ____ hour to walk there.'", "Listen to the first sound!", listOf("a", "an", "the", "no article"), 1, "'Hour' starts with a vowel sound ('ow-er'), so we say 'an hour'."),
                QuizQuestion("en_a2", "Fill in: 'My birthday is ____ 14th August.'", null, listOf("in", "at", "on", "by"), 2, "Specific dates and days always use 'on'."),
                QuizQuestion("en_a3", "Choose correctly: '____ European scientist won the prize.'", null, listOf("An", "A", "Some", "Few"), 1, "'European' starts with the consonant 'y' sound ('yoo-ro-pe-an'), so use 'A'."),
                QuizQuestion("en_a4", "Fill in: 'We meet ____ 7:30 AM.'", null, listOf("in", "on", "at", "for"), 2, "Exact clock times always use 'at'.")
            )
        ),
        GrammarLesson(
            id = "en_agreement",
            language = GrammarLanguage.ENGLISH,
            level = "Intermediate",
            title = "Subject-Verb Agreement",
            subtitle = "Beat the trickiest exam & Olympiad grammar traps",
            formula = "Everyone / Each / Nobody = SINGULAR verb  |  Either A or B → match B (nearest subject)",
            rulePoints = listOf(
                "Indefinite pronouns (everyone, someone, each, neither, nobody) ALWAYS take a singular verb.",
                "With 'either...or' and 'neither...nor', the verb agrees with the subject CLOSEST to it.",
                "Ignore distracting phrases between subject and verb: 'The box of apples IS heavy.'",
                "Words like 'mathematics', 'news', and 'physics' end in -s but are singular!"
            ),
            examples = listOf(
                WrongRightExample("Everyone have brought their book.", "Everyone has brought their book.", "'Everyone' is grammatically singular, so use 'has'."),
                WrongRightExample("The quality of the mangoes were good.", "The quality of the mangoes was good.", "The true subject is 'quality' (singular), not 'mangoes'."),
                WrongRightExample("Physics are my favourite subject.", "Physics is my favourite subject.", "Academic subjects ending in -s take a singular verb.")
            ),
            hindiBridge = "Hindi bridge: अंग्रेजी में 'Everyone' (हर कोई) हमेशा एकवचन (singular) क्रिया लेता है।",
            quizQuestions = listOf(
                QuizQuestion("en_s1", "Fill in: 'Each of the students ____ a notebook.'", null, listOf("have", "has", "are having", "were"), 1, "'Each' is singular, so it pairs with 'has'."),
                QuizQuestion("en_s2", "Fill in: 'Neither the teacher nor the students ____ late.'", "Match the nearest subject!", listOf("was", "is", "were", "has been"), 2, "The subject closest to the verb is 'students' (plural), so use 'were'."),
                QuizQuestion("en_s3", "Choose the correct sentence:", null, listOf("The news are exciting.", "The news is exciting.", "News were exciting.", "News have exciting."), 1, "'News' is uncountable and singular → 'The news is exciting.'")
            )
        ),
        GrammarLesson(
            id = "en_voice_speech",
            language = GrammarLanguage.ENGLISH,
            level = "Advanced",
            title = "Active/Passive & Reported Speech",
            subtitle = "Transform sentences smoothly for NCERT & competitive exams",
            formula = "Passive = Object + (be) + V3 + by + Subject",
            rulePoints = listOf(
                "In Active voice, the subject performs the action: 'Aarav solved the puzzle.'",
                "In Passive voice, the receiver becomes the focus: 'The puzzle was solved by Aarav.'",
                "In Indirect Speech (past reporting verb), shift tense one step back: 'is' → 'was', 'will' → 'would', 'can' → 'could'.",
                "Shift time words too: 'today' → 'that day', 'tomorrow' → 'the next day', 'here' → 'there'."
            ),
            examples = listOf(
                WrongRightExample("The poem was wrote by Tagore.", "The poem was written by Tagore.", "Passive voice ALWAYS needs the 3rd form (past participle: written)."),
                WrongRightExample("She said that she will come tomorrow.", "She said that she would come the next day.", "Past reporting verb 'said' backshifts 'will' to 'would' and 'tomorrow' to 'the next day'.")
            ),
            hindiBridge = "Hindi bridge: Passive = कर्मवाच्य (पुस्तक आरव द्वारा पढ़ी गई)।",
            quizQuestions = listOf(
                QuizQuestion("en_v1", "Passive form of 'Maya paints the wall':", null, listOf("The wall painted Maya.", "The wall is painted by Maya.", "The wall was paint by Maya.", "Maya is painted."), 1, "Simple Present passive uses 'is/are + V3' → 'is painted by Maya'."),
                QuizQuestion("en_v2", "Indirect speech: He said, 'I am busy today.'", null, listOf("He said he is busy today.", "He said that he was busy that day.", "He said he will be busy.", "He asked he was busy."), 1, "Backshift 'am' → 'was' and 'today' → 'that day'."),
                QuizQuestion("en_v3", "Choose the correct Passive verb:", "'The letter was ____ carefully.'", listOf("write", "wrote", "written", "writing"), 2, "Passive always uses the past participle (V3): 'written'.")
            )
        ),

        // ==================== HINDI GRAMMAR (हिन्दी व्याकरण) ====================
        GrammarLesson(
            id = "hi_sangya_sarvanam",
            language = GrammarLanguage.HINDI,
            level = "आधारभूत • Basic",
            title = "संज्ञा, सर्वनाम और विशेषण",
            subtitle = "Noun, Pronoun & Adjective — हिन्दी वाक्य की नींव",
            formula = "संज्ञा (नाम)  →  सर्वनाम (बदले में)  →  विशेषण (गुण/संख्या)",
            rulePoints = listOf(
                "संज्ञा (Noun): व्यक्ति, वस्तु, स्थान या भाव का नाम — जैसे भारत, पुस्तक, ईमानदारी।",
                "संज्ञा के 3 मुख्य भेद: व्यक्तिवाचक (गंगा), जातिवाचक (नदी), भाववाचक (सुंदरता)।",
                "सर्वनाम (Pronoun): संज्ञा के स्थान पर प्रयुक्त शब्द — मैं, तुम, वह, हम, यह, कौन।",
                "विशेषण (Adjective): संज्ञा या सर्वनाम की विशेषता बताए — 'तेज़ घोड़ा', 'मीठा आम', 'तीन किताबें'।"
            ),
            examples = listOf(
                WrongRightExample("मीठा आम बहुत स्वादिष्ट है — यहाँ 'आम' विशेषण है।", "'मीठा' विशेषण है और 'आम' संज्ञा (विशेष्य) है।", "जो शब्द गुण बताए वह विशेषण है, जिसकी विशेषता बताई जाए वह विशेष्य।"),
                WrongRightExample("राम ने कहा कि राम पढ़ रहा है।", "राम ने कहा कि वह पढ़ रहा है।", "बार-बार संज्ञा दोहराने के बजाय सर्वनाम 'वह' का प्रयोग सुंदर और शुद्ध है।")
            ),
            hindiBridge = "English link: Sangya = Noun • Sarvanam = Pronoun • Visheshan = Adjective",
            quizQuestions = listOf(
                QuizQuestion("hi_g1", "'ईमानदारी' किस प्रकार की संज्ञा है?", null, listOf("व्यक्तिवाचक", "जातिवाचक", "भाववाचक", "संख्यावाचक"), 2, "'ईमानदारी' एक गुण/भाव का नाम है, इसलिए यह भाववाचक संज्ञा है।"),
                QuizQuestion("hi_g2", "'सुंदर फूल खिल रहा है।' में विशेषण शब्द कौन सा है?", null, listOf("फूल", "सुंदर", "खिल", "रहा"), 1, "'सुंदर' शब्द 'फूल' की विशेषता बता रहा है।"),
                QuizQuestion("hi_g3", "इनमें से कौन सा शब्द सर्वनाम है?", null, listOf("किताब", "दिल्ली", "हम", "लंबा"), 2, "'हम' संज्ञा के स्थान पर आता है, इसलिए सर्वनाम है।")
            )
        ),
        GrammarLesson(
            id = "hi_kaal",
            language = GrammarLanguage.HINDI,
            level = "मुख्य • Core",
            title = "काल — भूत, वर्तमान, भविष्य",
            subtitle = "क्रिया के समय को सटीक पहचानना सीखें",
            formula = "भूतकाल (बीता)  |  वर्तमानकाल (चल रहा)  |  भविष्यकाल (आने वाला)",
            rulePoints = listOf(
                "वर्तमान काल: काम अभी हो रहा है या नियमित होता है ('बच्चे पढ़ते हैं', 'वर्षा हो रही है')।",
                "भूतकाल: काम पहले हो चुका है ('मैंने पाठ याद किया', 'सीता स्कूल गई थी')।",
                "भविष्यत् काल: काम आने वाले समय में होगा ('हम कल अभ्यास करेंगे')।",
                "अपूर्ण भूत (Past Continuous): 'मैं खेल रहा था' — काम चल रहा था पर पूरा नहीं हुआ था।"
            ),
            examples = listOf(
                WrongRightExample("कल मैं बाज़ार जाता हूँ।", "कल मैं बाज़ार जाऊँगा / गया था।", "भविष्य के 'कल' के साथ भविष्यत् काल ('जाऊँगा') और बीते 'कल' के साथ भूतकाल ('गया था') आता है।"),
                WrongRightExample("वह पढ़ रही थी — यह वर्तमान काल है।", "वह पढ़ रही थी — यह अपूर्ण भूतकाल है।", "'थी' अंत में हमेशा बीते समय (भूतकाल) का बोध कराता है।")
            ),
            hindiBridge = "English link: Vartaman = Present • Bhoot = Past • Bhavishya = Future",
            quizQuestions = listOf(
                QuizQuestion("hi_k1", "'हम कल विज्ञान प्रदर्शनी देखेंगे।' कौन सा काल है?", null, listOf("भूतकाल", "वर्तमान काल", "भविष्यत् काल", "अपूर्ण भूत"), 2, "'देखेंगे' आने वाले समय का संकेत देता है → भविष्यत् काल।"),
                QuizQuestion("hi_k2", "'बच्चे मैदान में खेल रहे हैं।' पहचानें:", null, listOf("सामान्य भूत", "अपूर्ण वर्तमान", "भविष्यत् काल", "पूर्ण भूत"), 1, "क्रिया अभी जारी है ('रहे हैं') → अपूर्ण वर्तमान काल।"),
                QuizQuestion("hi_k3", "शुद्ध वाक्य चुनिए:", null, listOf("बीते कल मैंने पुस्तक पढ़ूँगा।", "बीते कल मैंने पुस्तक पढ़ी थी।", "कल मैं पढ़ रहा हूँ।", "मैंने पुस्तक पढता था।"), 1, "बीते समय के साथ भूतकाल की क्रिया 'पढ़ी थी' शुद्ध है।")
            )
        ),
        GrammarLesson(
            id = "hi_karak",
            language = GrammarLanguage.HINDI,
            level = "मध्यम • Intermediate",
            title = "कारक और विभक्ति चिह्न",
            subtitle = "ने, को, से, के लिए, में, पर — शब्दों के संबंध समझें",
            formula = "कर्ता–ने • कर्म–को • करण–से(द्वारा) • संप्रदान–के लिए • अपादान–से(अलग) • अधिकरण–में/पर",
            rulePoints = listOf(
                "करण कारक ('से') = साधन/उपकरण: 'मैंने कलम से लिखा।'",
                "अपादान कारक ('से') = अलग होने का भाव: 'पेड़ से पत्ता गिरा।'",
                "संप्रदान कारक ('के लिए' / 'को') = किसी को देने का भाव: 'गरीब को वस्त्र दो।'",
                "अधिकरण कारक ('में / पर') = स्थान/आधार: 'मेज़ पर किताब रखी है।'"
            ),
            examples = listOf(
                WrongRightExample("मैं कलम में लिखता हूँ।", "मैं कलम से लिखता हूँ।", "साधन (instrument) बताने के लिए करण कारक 'से' का प्रयोग होता है।"),
                WrongRightExample("पेड़ से पत्ता गिरा — यहाँ करण कारक है।", "पेड़ से पत्ता गिरा — यहाँ अपादान कारक है।", "पत्ता पेड़ से अलग हो रहा है, इसलिए अपादान कारक।")
            ),
            hindiBridge = "English link: Karaka markers act just like English prepositions (by, with, for, from, in, on).",
            quizQuestions = listOf(
                QuizQuestion("hi_c1", "'पेड़ से फल गिरा।' में 'से' कौन सा कारक है?", null, listOf("करण कारक", "अपादान कारक", "कर्म कारक", "संबंध कारक"), 1, "फल पेड़ से अलग हो रहा है → अपादान कारक।"),
                QuizQuestion("hi_c2", "'मेज़ पर पुस्तक रखी है।' कौन सा कारक है?", null, listOf("अधिकरण कारक", "कर्ता कारक", "संप्रदान कारक", "करण कारक"), 0, "'में' और 'पर' स्थान/आधार बताते हैं → अधिकरण कारक।"),
                QuizQuestion("hi_c3", "कर्ता कारक का विभक्ति चिह्न है:", null, listOf("को", "ने", "में", "का"), 1, "कर्ता कारक का प्रसिद्ध चिह्न 'ने' होता है (जैसे 'राम ने पढ़ा')।")
            )
        ),
        GrammarLesson(
            id = "hi_sandhi_samas",
            language = GrammarLanguage.HINDI,
            level = "उन्नत • Advanced",
            title = "संधि और समास की आसान ट्रिक",
            subtitle = "दो वर्णों के मेल (संधि) और दो शब्दों के मेल (समास) का फ़र्क",
            formula = "संधि = वर्ण + वर्ण (विद्या + आलय = विद्यालय)  |  समास = शब्द + शब्द (राजपुत्र)",
            rulePoints = listOf(
                "संधि में ध्वनियों (वर्णों) का मेल होता है: हिम + आलय = हिमालय (दीर्घ स्वर संधि)।",
                "गुण संधि: अ/आ + इ/ई → ए (सूर्य + उदय = सूर्योदय, महा + ईश = महेश)।",
                "तत्पुरुष समास: बीच का कारक चिह्न छिप जाता है (राजा का पुत्र = राजपुत्र)।",
                "द्वंद्व समास: दोनों पद बराबर (माता-पिता = माता और पिता); द्विगु समास: पहला पद संख्या (चौराहा = चार राहों का समूह)।"
            ),
            examples = listOf(
                WrongRightExample("विद्यालय = विद्य + लय", "विद्यालय = विद्या + आलय", "दोनों शब्दों के अंत में 'आ + आ = आ' दीर्घ स्वर संधि है।"),
                WrongRightExample("चौराहा = द्वंद्व समास", "चौराहा = द्विगु समास", "पहला पद 'चौ' (चार = संख्या) होने के कारण द्विगु समास है।")
            ),
            hindiBridge = "English link: Sandhi is sound-merging like 'do + not → don't'; Samas is compound word building like 'sunflower'.",
            quizQuestions = listOf(
                QuizQuestion("hi_sa1", "'सूर्य + उदय' की सही संधि है:", null, listOf("सूर्यदय", "सूर्योदय", "सूर्यादय", "सूरउदय"), 1, "अ + उ = ओ (गुण संधि) → 'सूर्योदय'।"),
                QuizQuestion("hi_sa2", "'माता-पिता' में कौन सा समास है?", null, listOf("द्विगु समास", "द्वंद्व समास", "अव्ययीभाव", "तत्पुरुष"), 1, "जहाँ दोनों पद प्रधान हों और 'और' छिपा हो → द्वंद्व समास।"),
                QuizQuestion("hi_sa3", "'तिरंगा' (तीन रंगों का समूह) किस समास का उदाहरण है?", null, listOf("द्विगु समास", "कर्मधारय", "बहुव्रीहि/द्विगु", "द्वंद्व"), 0, "पहला पद संख्यावाचक ('ति' = तीन) है → द्विगु समास।")
            )
        )
    )

    fun getByLanguage(language: GrammarLanguage): List<GrammarLesson> =
        lessons.filter { it.language == language }

    fun getLesson(id: String): GrammarLesson? = lessons.firstOrNull { it.id == id }
}
