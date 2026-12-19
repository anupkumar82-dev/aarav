package com.example.data.curriculum

import com.example.data.model.FlashcardItem
import com.example.data.model.LanguageCourse
import com.example.data.model.QuizQuestion

object LanguageCurriculum {

    val courses: List<LanguageCourse> = listOf(
        LanguageCourse(
            code = "sa",
            name = "Sanskrit",
            nativeName = "संस्कृतम्",
            greetingGlyph = "अ",
            tagline = "Classical roots of logic, science & literature",
            ttsLocaleTag = "hi-IN",
            cards = listOf(
                FlashcardItem(
                    id = "sa_1", languageCode = "sa",
                    frontWord = "विद्या", transliteration = "Vidyā",
                    pronunciationGuide = "vid-YAA", meaning = "Knowledge / Learning",
                    partOfSpeech = "Noun (f.)",
                    exampleNative = "विद्या ददाति विनयम्।",
                    exampleMeaning = "Knowledge bestows humility.",
                    culturalNote = "From the root 'vid' (to know), cognate with English 'vision' and 'wisdom'."
                ),
                FlashcardItem(
                    id = "sa_2", languageCode = "sa",
                    frontWord = "ज्ञानम्", transliteration = "Jñānam",
                    pronunciationGuide = "gyaa-NUM", meaning = "Wisdom / Understanding",
                    partOfSpeech = "Noun (n.)",
                    exampleNative = "ज्ञानं परमं बलम्।",
                    exampleMeaning = "Wisdom is the greatest strength."
                ),
                FlashcardItem(
                    id = "sa_3", languageCode = "sa",
                    frontWord = "पुस्तकम्", transliteration = "Pustakam",
                    pronunciationGuide = "poos-tuh-KUM", meaning = "Book",
                    partOfSpeech = "Noun (n.)",
                    exampleNative = "एतत् मम पुस्तकम् अस्ति।",
                    exampleMeaning = "This is my book."
                ),
                FlashcardItem(
                    id = "sa_4", languageCode = "sa",
                    frontWord = "गुरुः", transliteration = "Guruḥ",
                    pronunciationGuide = "goo-ROOH", meaning = "Teacher / Mentor",
                    partOfSpeech = "Noun (m.)",
                    exampleNative = "गुरुः शिष्यं शिक्षयति।",
                    exampleMeaning = "The teacher instructs the student.",
                    culturalNote = "'Gu' means darkness and 'ru' means remover — one who removes ignorance."
                ),
                FlashcardItem(
                    id = "sa_5", languageCode = "sa",
                    frontWord = "सूर्यः", transliteration = "Sūryaḥ",
                    pronunciationGuide = "SOOR-yuh", meaning = "The Sun",
                    partOfSpeech = "Noun (m.)",
                    exampleNative = "सूर्यः पूर्वस्यां उदेति।",
                    exampleMeaning = "The sun rises in the east."
                ),
                FlashcardItem(
                    id = "sa_6", languageCode = "sa",
                    frontWord = "चन्द्रः", transliteration = "Candraḥ",
                    pronunciationGuide = "CHUN-druh", meaning = "The Moon",
                    partOfSpeech = "Noun (m.)",
                    exampleNative = "रात्रौ चन्द्रः प्रकाशते।",
                    exampleMeaning = "The moon shines at night."
                ),
                FlashcardItem(
                    id = "sa_7", languageCode = "sa",
                    frontWord = "मित्रम्", transliteration = "Mitram",
                    pronunciationGuide = "MIT-rum", meaning = "Friend",
                    partOfSpeech = "Noun (n.)",
                    exampleNative = "सत्यं मित्रं सदा सह करोति।",
                    exampleMeaning = "A true friend always helps."
                ),
                FlashcardItem(
                    id = "sa_8", languageCode = "sa",
                    frontWord = "शान्तिः", transliteration = "Śāntiḥ",
                    pronunciationGuide = "SHAAN-tih", meaning = "Peace / Calm",
                    partOfSpeech = "Noun (f.)",
                    exampleNative = "सर्वत्र शान्तिः भवतु।",
                    exampleMeaning = "May there be peace everywhere."
                )
            ),
            quizQuestions = listOf(
                QuizQuestion("sa_q1", "What does 'विद्या (Vidyā)' mean?", "Noun (f.)", listOf("Peace", "Knowledge", "Sun", "Book"), 1, "'Vidyā' comes from the root 'vid' meaning to know — knowledge or learning."),
                QuizQuestion("sa_q2", "Which Sanskrit word means 'The Moon'?", null, listOf("सूर्यः", "चन्द्रः", "मित्रम्", "गुरुः"), 1, "'Candraḥ' (चन्द्रः) means Moon, while 'Sūryaḥ' means Sun."),
                QuizQuestion("sa_q3", "Translate 'पुस्तकम् (Pustakam)'.", null, listOf("Teacher", "Friend", "Book", "Wisdom"), 2, "'Pustakam' is a neuter noun meaning 'book'."),
                QuizQuestion("sa_q4", "What is the literal root meaning of 'गुरुः (Guruḥ)'?", null, listOf("Remover of darkness", "Bearer of light books", "Keeper of time", "River of wisdom"), 0, "'Gu' (darkness) + 'ru' (remover) describes one who dispels ignorance."),
                QuizQuestion("sa_q5", "Complete the proverb: 'विद्या ददाति ____।' (Knowledge bestows humility)", null, listOf("शान्तिम्", "विनयम्", "बलम्", "सूर्यम्"), 1, "The classic subhāṣita says 'Vidyā dadāti vinayam' — knowledge gives humility.")
            )
        ),
        LanguageCourse(
            code = "hi",
            name = "Hindi",
            nativeName = "हिन्दी",
            greetingGlyph = "ह",
            tagline = "Expressive everyday vocabulary & fluency",
            ttsLocaleTag = "hi-IN",
            cards = listOf(
                FlashcardItem("hi_1", "hi", "धन्यवाद", "Dhanyavād", "dhun-yuh-VAAD", "Thank you", "Expression", "आपकी मदद के लिए धन्यवाद।", "Thank you for your help."),
                FlashcardItem("hi_2", "hi", "सीखना", "Sīkhnā", "SEEKH-naa", "To learn", "Verb", "मुझे नई भाषाएँ सीखना पसंद है।", "I like to learn new languages."),
                FlashcardItem("hi_3", "hi", "समय", "Samay", "suh-MAY", "Time", "Noun (m.)", "समय बहुत मूल्यवान है।", "Time is very valuable."),
                FlashcardItem("hi_4", "hi", "सफलता", "Saphaltā", "suh-phul-TAA", "Success", "Noun (f.)", "मेहनत से सफलता मिलती है।", "Hard work brings success."),
                FlashcardItem("hi_5", "hi", "प्रकृति", "Prakṛti", "pruh-KRI-ti", "Nature", "Noun (f.)", "हमें प्रकृति की रक्षा करनी चाहिए।", "We should protect nature."),
                FlashcardItem("hi_6", "hi", "विश्वास", "Viśvās", "vish-VAAS", "Trust / Confidence", "Noun (m.)", "खुद पर विश्वास रखो।", "Have confidence in yourself."),
                FlashcardItem("hi_7", "hi", "किताब", "Kitāb", "ki-TAAB", "Book", "Noun (f.)", "यह किताब बहुत रोचक है।", "This book is very interesting."),
                FlashcardItem("hi_8", "hi", "भविष्य", "Bhaviṣya", "bhuh-VISH-yuh", "Future", "Noun (m.)", "आज की पढ़ाई उज्ज्वल भविष्य बनाती है।", "Today's study builds a bright future.")
            ),
            quizQuestions = listOf(
                QuizQuestion("hi_q1", "What does 'सीखना (Sīkhnā)' mean?", null, listOf("To read", "To learn", "To travel", "To thank"), 1, "'Sīkhnā' is the verb meaning 'to learn'."),
                QuizQuestion("hi_q2", "Choose the Hindi word for 'Confidence / Trust'.", null, listOf("विश्वास", "समय", "किताब", "प्रकृति"), 0, "'Viśvās' means trust or self-confidence."),
                QuizQuestion("hi_q3", "What is the meaning of 'सफलता (Saphaltā)'?", null, listOf("Nature", "Future", "Success", "Time"), 2, "'Saphaltā' comes from 'saphal' (fruitful) and means success."),
                QuizQuestion("hi_q4", "Translate 'धन्यवाद (Dhanyavād)'.", null, listOf("Goodbye", "Welcome", "Thank you", "Please"), 2, "'Dhanyavād' is the polite expression for 'thank you'."),
                QuizQuestion("hi_q5", "Which word means 'Future'?", null, listOf("भविष्य", "इतिहास", "किताब", "मित्र"), 0, "'Bhaviṣya' refers to the future.")
            )
        ),
        LanguageCourse(
            code = "es",
            name = "Spanish",
            nativeName = "Español",
            greetingGlyph = "ñ",
            tagline = "Spoken by 500M+ learners across 20 countries",
            ttsLocaleTag = "es-ES",
            cards = listOf(
                FlashcardItem("es_1", "es", "Aprender", "ah-pren-DEHR", "ah-pren-DEHR", "To learn", "Verb", "Me encanta aprender cada día.", "I love to learn every day."),
                FlashcardItem("es_2", "es", "Biblioteca", "bee-blyo-TEH-kah", "bee-blyo-TEH-kah", "Library", "Noun (f.)", "Estudio en la biblioteca.", "I study in the library."),
                FlashcardItem("es_3", "es", "Estrella", "es-TREH-yah", "es-TREH-yah", "Star", "Noun (f.)", "La estrella brilla en el cielo.", "The star shines in the sky."),
                FlashcardItem("es_4", "es", "Sabiduría", "sah-bee-doo-REE-ah", "sah-bee-doo-REE-ah", "Wisdom", "Noun (f.)", "La lectura trae sabiduría.", "Reading brings wisdom."),
                FlashcardItem("es_5", "es", "Camino", "kah-MEE-no", "kah-MEE-no", "Path / Road", "Noun (m.)", "Cada paso mejora el camino.", "Every step improves the path."),
                FlashcardItem("es_6", "es", "Mañana", "mah-NYAH-nah", "mah-NYAH-nah", "Tomorrow / Morning", "Noun (f.)", "Practicaré matemáticas mañana.", "I will practice math tomorrow."),
                FlashcardItem("es_7", "es", "Gracias", "GRAH-syahs", "GRAH-syahs", "Thank you", "Expression", "¡Muchas gracias por tu ayuda!", "Thank you very much for your help!"),
                FlashcardItem("es_8", "es", "Futuro", "foo-TOO-ro", "foo-TOO-ro", "Future", "Noun (m.)", "Construyes tu futuro hoy.", "You build your future today.")
            ),
            quizQuestions = listOf(
                QuizQuestion("es_q1", "What does 'Aprender' mean?", null, listOf("To teach", "To learn", "To shine", "To walk"), 1, "'Aprender' is the Spanish infinitive verb 'to learn'."),
                QuizQuestion("es_q2", "Which Spanish word means 'Library'?", null, listOf("Estrella", "Camino", "Biblioteca", "Mañana"), 2, "'Biblioteca' literally means a room of books (library)."),
                QuizQuestion("es_q3", "Translate 'Sabiduría'.", null, listOf("Wisdom", "Tomorrow", "Star", "Energy"), 0, "'Sabiduría' is a feminine noun meaning wisdom."),
                QuizQuestion("es_q4", "What does 'Mañana' mean?", null, listOf("Today", "Yesterday", "Tomorrow / Morning", "Always"), 2, "Depending on context, 'mañana' means either 'tomorrow' or 'morning'."),
                QuizQuestion("es_q5", "How do you say 'Path' in Spanish?", null, listOf("Futuro", "Camino", "Gracias", "Libro"), 1, "'El camino' means the path or road.")
            )
        ),
        LanguageCourse(
            code = "fr",
            name = "French",
            nativeName = "Français",
            greetingGlyph = "é",
            tagline = "Precision, culture & global diplomacy",
            ttsLocaleTag = "fr-FR",
            cards = listOf(
                FlashcardItem("fr_1", "fr", "Lumière", "loo-MYEHR", "loo-MYEHR", "Light", "Noun (f.)", "La science est une lumière.", "Science is a light."),
                FlashcardItem("fr_2", "fr", "Savoir", "sah-VWAHR", "sah-VWAHR", "Knowledge / To know", "Verb / Noun", "Le savoir est une richesse.", "Knowledge is a treasure."),
                FlashcardItem("fr_3", "fr", "Apprendre", "ah-PRAHN-druh", "ah-PRAHN-druh", "To learn", "Verb", "J'aime apprendre de nouveaux mots.", "I like to learn new words."),
                FlashcardItem("fr_4", "fr", "Voyage", "vwah-YAHZH", "vwah-YAHZH", "Journey / Trip", "Noun (m.)", "Chaque livre est un voyage.", "Every book is a journey."),
                FlashcardItem("fr_5", "fr", "Étoile", "ay-TWAHL", "ay-TWAHL", "Star", "Noun (f.)", "Regarde cette belle étoile.", "Look at that beautiful star."),
                FlashcardItem("fr_6", "fr", "Livre", "LEE-vruh", "LEE-vruh", "Book", "Noun (m.)", "Je lis un livre passionnant.", "I am reading an exciting book."),
                FlashcardItem("fr_7", "fr", "Merci", "mehr-SEE", "mehr-SEE", "Thank you", "Expression", "Merci beaucoup pour la leçon.", "Thank you very much for the lesson."),
                FlashcardItem("fr_8", "fr", "Courage", "koo-RAHZH", "koo-RAHZH", "Courage", "Noun (m.)", "Il faut du courage pour réussir.", "It takes courage to succeed.")
            ),
            quizQuestions = listOf(
                QuizQuestion("fr_q1", "What does 'Lumière' mean?", null, listOf("Book", "Light", "Star", "Voice"), 1, "'La lumière' means light (as in 'Siècle des Lumières')."),
                QuizQuestion("fr_q2", "Choose the French word for 'To learn'.", null, listOf("Voyage", "Merci", "Apprendre", "Livre"), 2, "'Apprendre' is French for 'to learn'."),
                QuizQuestion("fr_q3", "Translate 'Étoile'.", null, listOf("Sun", "Moon", "Star", "Sky"), 2, "'Une étoile' means a star."),
                QuizQuestion("fr_q4", "What does 'Savoir' mean?", null, listOf("Knowledge / To know", "To travel", "To sleep", "To sing"), 0, "'Savoir' means both the verb 'to know' and the noun 'knowledge'."),
                QuizQuestion("fr_q5", "Fill in: 'Chaque ____ est un voyage.' (Every book is a journey)", null, listOf("étoile", "livre", "courage", "merci"), 1, "'Livre' is the masculine noun for book.")
            )
        ),
        LanguageCourse(
            code = "ja",
            name = "Japanese",
            nativeName = "日本語",
            greetingGlyph = "あ",
            tagline = "Master scripts, politeness & crisp expression",
            ttsLocaleTag = "ja-JP",
            cards = listOf(
                FlashcardItem("ja_1", "ja", "学ぶ", "Manabu", "mah-nah-boo", "To learn / study", "Verb", "毎日少しずつ学ぶ。", "Learn a little bit every day."),
                FlashcardItem("ja_2", "ja", "本", "Hon", "hohn", "Book", "Noun", "この本はとても面白い。", "This book is very interesting."),
                FlashcardItem("ja_3", "ja", "先生", "Sensei", "sehn-seh", "Teacher", "Noun", "先生に質問します。", "I ask the teacher a question."),
                FlashcardItem("ja_4", "ja", "星", "Hoshi", "hoh-shee", "Star", "Noun", "夜空に星が見える。", "Stars are visible in the night sky."),
                FlashcardItem("ja_5", "ja", "水", "Mizu", "mee-zoo", "Water", "Noun", "冷たい水をください。", "Please give me cold water."),
                FlashcardItem("ja_6", "ja", "未来", "Mirai", "mee-rye", "Future", "Noun", "明るい未来を創る。", "Create a bright future."),
                FlashcardItem("ja_7", "ja", "友達", "Tomodachi", "toh-moh-dah-chee", "Friend", "Noun", "友達と一緒に勉強する。", "Study together with a friend."),
                FlashcardItem("ja_8", "ja", "ありがとう", "Arigatō", "ah-ree-gah-toh", "Thank you", "Expression", "教えてくれてありがとう。", "Thank you for teaching me.")
            ),
            quizQuestions = listOf(
                QuizQuestion("ja_q1", "What does '本 (Hon)' mean?", null, listOf("Water", "Book", "Star", "Future"), 1, "'Hon' (本) is the kanji for book."),
                QuizQuestion("ja_q2", "Choose the Japanese word for 'Teacher'.", null, listOf("友達", "未来", "先生", "水"), 2, "'Sensei' (先生) literally means 'born before' — a respected teacher."),
                QuizQuestion("ja_q3", "Translate '学ぶ (Manabu)'.", null, listOf("To learn", "To drink", "To walk", "To shine"), 0, "'Manabu' means to learn or study deeply."),
                QuizQuestion("ja_q4", "What does '星 (Hoshi)' mean?", null, listOf("Water", "Star", "Friend", "Book"), 1, "'Hoshi' (星) means star."),
                QuizQuestion("ja_q5", "How do you say 'Future' in Japanese?", null, listOf("Arigatō", "Mizu", "Mirai", "Hon"), 2, "'Mirai' (未来) means future.")
            )
        ),
        LanguageCourse(
            code = "de",
            name = "German",
            nativeName = "Deutsch",
            greetingGlyph = "ß",
            tagline = "Engineering, philosophy & European clarity",
            ttsLocaleTag = "de-DE",
            cards = listOf(
                FlashcardItem("de_1", "de", "Lernen", "LEHR-nen", "LEHR-nen", "To learn", "Verb", "Ich lerne jeden Tag etwas Neues.", "I learn something new every day."),
                FlashcardItem("de_2", "de", "Wissenschaft", "VIS-sen-shahft", "VIS-sen-shahft", "Science", "Noun (f.)", "Die Wissenschaft erklärt die Welt.", "Science explains the world.", "Literally 'the craft of knowing' — Wissen (knowledge) + -schaft (craft)."),
                FlashcardItem("de_3", "de", "Buch", "bookh", "bookh", "Book", "Noun (n.)", "Dieses Buch ist sehr spannend.", "This book is very exciting."),
                FlashcardItem("de_4", "de", "Stern", "shtehrn", "shtehrn", "Star", "Noun (m.)", "Der Stern leuchtet in der Nacht.", "The star shines in the night."),
                FlashcardItem("de_5", "de", "Zukunft", "TSOO-koonft", "TSOO-koonft", "Future", "Noun (f.)", "Bildung baut unsere Zukunft.", "Education builds our future."),
                FlashcardItem("de_6", "de", "Weisheit", "VICE-hite", "VICE-hite", "Wisdom", "Noun (f.)", "Geduld führt zur Weisheit.", "Patience leads to wisdom."),
                FlashcardItem("de_7", "de", "Freund", "froynt", "froynt", "Friend", "Noun (m.)", "Mein Freund hilft mir beim Üben.", "My friend helps me practice."),
                FlashcardItem("de_8", "de", "Danke", "DAHN-keh", "DAHN-keh", "Thank you", "Expression", "Vielen Dank für deine Hilfe!", "Thank you very much for your help!")
            ),
            quizQuestions = listOf(
                QuizQuestion("de_q1", "What does 'Wissenschaft' mean?", "Noun (f.)", listOf("History", "Science", "Wisdom", "Friend"), 1, "'Wissenschaft' combines 'wissen' (to know) and '-schaft' to mean science."),
                QuizQuestion("de_q2", "Choose the German word for 'Future'.", null, listOf("Stern", "Buch", "Zukunft", "Danke"), 2, "'Die Zukunft' means the future."),
                QuizQuestion("de_q3", "Translate 'Lernen'.", null, listOf("To learn", "To read", "To shine", "To thank"), 0, "'Lernen' is the German verb 'to learn'."),
                QuizQuestion("de_q4", "What does 'Weisheit' mean?", null, listOf("Star", "Wisdom", "Book", "Journey"), 1, "'Weisheit' means wisdom — closely related to English 'wise'."),
                QuizQuestion("de_q5", "Which word means 'Friend' in German?", null, listOf("Freund", "Buch", "Stern", "Wissenschaft"), 0, "'Der Freund' means friend.")
            )
        ),
        LanguageCourse(
            code = "it",
            name = "Italian",
            nativeName = "Italiano",
            greetingGlyph = "à",
            tagline = "Art, music, history & expressive melody",
            ttsLocaleTag = "it-IT",
            cards = listOf(
                FlashcardItem("it_1", "it", "Imparare", "eem-pah-RAH-reh", "eem-pah-RAH-reh", "To learn", "Verb", "Amo imparare cose nuove.", "I love to learn new things."),
                FlashcardItem("it_2", "it", "Conoscenza", "koh-noh-SHEN-tsah", "koh-noh-SHEN-tsah", "Knowledge", "Noun (f.)", "La conoscenza apre ogni porta.", "Knowledge opens every door."),
                FlashcardItem("it_3", "it", "Libro", "LEE-broh", "LEE-broh", "Book", "Noun (m.)", "Questo libro è interessante.", "This book is interesting."),
                FlashcardItem("it_4", "it", "Stella", "STEHL-lah", "STEHL-lah", "Star", "Noun (f.)", "La stella brilla nel cielo.", "The star shines in the sky."),
                FlashcardItem("it_5", "it", "Luce", "LOO-cheh", "LOO-cheh", "Light", "Noun (f.)", "La luce del sole è calda.", "The sunlight is warm."),
                FlashcardItem("it_6", "it", "Strada", "STRAH-dah", "STRAH-dah", "Path / Road", "Noun (f.)", "Ogni passo illumina la strada.", "Every step lights up the path."),
                FlashcardItem("it_7", "it", "Amico", "ah-MEE-koh", "ah-MEE-koh", "Friend", "Noun (m.)", "Un vero amico è un tesoro.", "A true friend is a treasure."),
                FlashcardItem("it_8", "it", "Grazie", "GRAH-tsyeh", "GRAH-tsyeh", "Thank you", "Expression", "Grazie mille per la spiegazione!", "Thank you very much for the explanation!")
            ),
            quizQuestions = listOf(
                QuizQuestion("it_q1", "What does 'Conoscenza' mean?", null, listOf("Star", "Knowledge", "Road", "Light"), 1, "'Conoscenza' comes from 'conoscere' (to know) and means knowledge."),
                QuizQuestion("it_q2", "Choose the Italian word for 'To learn'.", null, listOf("Grazie", "Libro", "Imparare", "Strada"), 2, "'Imparare' is the verb meaning 'to learn'."),
                QuizQuestion("it_q3", "Translate 'Stella'.", null, listOf("Sun", "Star", "Light", "Book"), 1, "'La stella' means star."),
                QuizQuestion("it_q4", "What does 'Luce' mean?", null, listOf("Friend", "Path", "Light", "Thank you"), 2, "'La luce' means light."),
                QuizQuestion("it_q5", "How do you say 'Friend' in Italian?", null, listOf("Amico", "Libro", "Strada", "Grazie"), 0, "'Amico' means friend.")
            )
        ),
        LanguageCourse(
            code = "ko",
            name = "Korean",
            nativeName = "한국어",
            greetingGlyph = "한",
            tagline = "Logical Hangul alphabet & modern culture",
            ttsLocaleTag = "ko-KR",
            cards = listOf(
                FlashcardItem("ko_1", "ko", "배우다", "Baeuda", "bae-oo-da", "To learn", "Verb", "한국어를 매일 배우다.", "Learn Korean every day."),
                FlashcardItem("ko_2", "ko", "책", "Chaek", "chaek", "Book", "Noun", "이 책은 정말 좋아요.", "This book is really good."),
                FlashcardItem("ko_3", "ko", "선생님", "Seonsaengnim", "suhn-saeng-nim", "Teacher", "Noun", "선생님, 질문이 있어요.", "Teacher, I have a question.", "The suffix '-님 (nim)' adds deep respect to the title."),
                FlashcardItem("ko_4", "ko", "별", "Byeol", "byuhl", "Star", "Noun", "밤하늘에 별이 빛나요.", "Stars shine in the night sky."),
                FlashcardItem("ko_5", "ko", "물", "Mul", "mool", "Water", "Noun", "물 한 잔 주세요.", "Please give me a glass of water."),
                FlashcardItem("ko_6", "ko", "미래", "Mirae", "mee-rae", "Future", "Noun", "밝은 미래를 만들어요.", "Build a bright future."),
                FlashcardItem("ko_7", "ko", "친구", "Chingu", "chin-goo", "Friend", "Noun", "친구와 함께 공부해요.", "I study together with a friend."),
                FlashcardItem("ko_8", "ko", "감사합니다", "Gamsahamnida", "gam-sa-ham-nee-da", "Thank you", "Expression", "도와주셔서 감사합니다.", "Thank you for helping me.")
            ),
            quizQuestions = listOf(
                QuizQuestion("ko_q1", "What does '책 (Chaek)' mean?", null, listOf("Water", "Book", "Star", "Friend"), 1, "'책 (chaek)' means book."),
                QuizQuestion("ko_q2", "Choose the Korean word for 'Teacher'.", null, listOf("친구", "미래", "선생님", "물"), 2, "'선생님 (seonsaengnim)' is the respectful word for teacher."),
                QuizQuestion("ko_q3", "Translate '배우다 (Baeuda)'.", null, listOf("To learn", "To shine", "To thank", "To read"), 0, "'배우다' means to learn."),
                QuizQuestion("ko_q4", "What does '별 (Byeol)' mean?", null, listOf("Water", "Star", "Future", "Book"), 1, "'별 (byeol)' means star."),
                QuizQuestion("ko_q5", "How do you say 'Friend' in Korean?", null, listOf("Chingu", "Mul", "Mirae", "Chaek"), 0, "'친구 (chingu)' means friend.")
            )
        ),
        LanguageCourse(
            code = "ar",
            name = "Arabic",
            nativeName = "العربية",
            greetingGlyph = "ع",
            tagline = "Classical astronomy, algebra & poetic heritage",
            ttsLocaleTag = "ar-SA",
            cards = listOf(
                FlashcardItem("ar_1", "ar", "عِلْم", "‘Ilm", "ilm", "Knowledge / Science", "Noun", "العلم نور.", "Knowledge is light.", "Arabic scholars preserved and expanded classical mathematics, giving us 'algebra' (al-jabr)."),
                FlashcardItem("ar_2", "ar", "كِتَاب", "Kitāb", "ki-TAAB", "Book", "Noun", "هذا الكتاب مفيد جداً.", "This book is very useful."),
                FlashcardItem("ar_3", "ar", "مُعَلِّم", "Mu‘allim", "moo-AL-lim", "Teacher", "Noun", "المعلم يشرح الدرس بوضوح.", "The teacher explains the lesson clearly."),
                FlashcardItem("ar_4", "ar", "نَجْم", "Najm", "najm", "Star", "Noun", "النجم يضيء في السماء.", "The star shines in the sky."),
                FlashcardItem("ar_5", "ar", "سَلَام", "Salām", "suh-LAAM", "Peace", "Noun", "أتمنى لك السلام دائماً.", "I wish you peace always."),
                FlashcardItem("ar_6", "ar", "مُسْتَقْبَل", "Mustaqbal", "moos-TAQ-bul", "Future", "Noun", "نصنع مستقبلاً مشرقاً.", "We build a bright future."),
                FlashcardItem("ar_7", "ar", "صَدِيق", "Ṣadīq", "sah-DEEQ", "Friend", "Noun", "الصديق الحقيقي كنز.", "A true friend is a treasure."),
                FlashcardItem("ar_8", "ar", "شُكْراً", "Shukran", "SHOOK-run", "Thank you", "Expression", "شكراً على مساعدتك.", "Thank you for your help.")
            ),
            quizQuestions = listOf(
                QuizQuestion("ar_q1", "What does 'عِلْم (‘Ilm)' mean?", null, listOf("Star", "Knowledge / Science", "Peace", "Water"), 1, "'‘Ilm' means knowledge or science."),
                QuizQuestion("ar_q2", "Choose the Arabic word for 'Book'.", null, listOf("كِتَاب", "نَجْم", "سَلَام", "شُكْراً"), 0, "'Kitāb' (كِتَاب) means book."),
                QuizQuestion("ar_q3", "Translate 'سَلَام (Salām)'.", null, listOf("Teacher", "Peace", "Future", "Friend"), 1, "'Salām' means peace."),
                QuizQuestion("ar_q4", "What does 'نَجْم (Najm)' mean?", null, listOf("Star", "Moon", "Light", "Road"), 0, "'Najm' means star."),
                QuizQuestion("ar_q5", "How do you say 'Thank you' in Arabic?", null, listOf("Shukran", "Kitāb", "Ṣadīq", "Mu‘allim"), 0, "'Shukran' (شُكْراً) means thank you.")
            )
        ),
        LanguageCourse(
            code = "zh",
            name = "Mandarin",
            nativeName = "中文",
            greetingGlyph = "学",
            tagline = "Visual characters spoken by over a billion people",
            ttsLocaleTag = "zh-CN",
            cards = listOf(
                FlashcardItem("zh_1", "zh", "学习", "Xuéxí", "shweh-shee", "To learn / study", "Verb", "我每天学习新知识。", "I learn new knowledge every day."),
                FlashcardItem("zh_2", "zh", "书", "Shū", "shoo", "Book", "Noun", "这本书很有趣。", "This book is very interesting."),
                FlashcardItem("zh_3", "zh", "老师", "Lǎoshī", "lao-shir", "Teacher", "Noun", "老师讲得很清楚。", "The teacher explains very clearly."),
                FlashcardItem("zh_4", "zh", "星星", "Xīngxing", "shing-shing", "Star", "Noun", "夜空中的星星很亮。", "The stars in the night sky are bright."),
                FlashcardItem("zh_5", "zh", "水", "Shuǐ", "shway", "Water", "Noun", "请喝一杯水。", "Please drink a glass of water."),
                FlashcardItem("zh_6", "zh", "未来", "Wèilái", "way-lie", "Future", "Noun", "努力创造美好未来。", "Work hard to create a bright future."),
                FlashcardItem("zh_7", "zh", "朋友", "Péngyou", "pung-yo", "Friend", "Noun", "我和朋友一起复习。", "I review together with my friend."),
                FlashcardItem("zh_8", "zh", "谢谢", "Xièxie", "shyeh-shyeh", "Thank you", "Expression", "谢谢你的帮助！", "Thank you for your help!")
            ),
            quizQuestions = listOf(
                QuizQuestion("zh_q1", "What does '学习 (Xuéxí)' mean?", null, listOf("To read", "To learn / study", "To travel", "To thank"), 1, "'Xuéxí' means to learn or study."),
                QuizQuestion("zh_q2", "Choose the Mandarin word for 'Teacher'.", null, listOf("朋友", "星星", "老师", "书"), 2, "'Lǎoshī' (老师) means teacher."),
                QuizQuestion("zh_q3", "Translate '书 (Shū)'.", null, listOf("Water", "Book", "Star", "Future"), 1, "'Shū' (书) means book."),
                QuizQuestion("zh_q4", "What does '未来 (Wèilái)' mean?", null, listOf("Friend", "Future", "Light", "Peace"), 1, "'Wèilái' (未来) means future."),
                QuizQuestion("zh_q5", "How do you say 'Thank you' in Mandarin?", null, listOf("Xièxie", "Shuǐ", "Péngyou", "Lǎoshī"), 0, "'Xièxie' (谢谢) means thank you.")
            )
        )
    ) + extraLanguagesPart1 + extraLanguagesPart2

    val allCards: List<FlashcardItem> by lazy { courses.flatMap { it.cards } }

    fun getCourse(code: String): LanguageCourse =
        courses.firstOrNull { it.code == code } ?: courses.first()

    fun getByRegion(region: String?): List<LanguageCourse> =
        if (region == null) courses else courses.filter { LanguageRegions.regionOf(it.code) == region }
}
