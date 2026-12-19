package com.example.data.curriculum

import com.example.data.model.LanguageCourse

internal val extraLanguagesPart1: List<LanguageCourse> = listOf(
    // ===== INDIA & SOUTH ASIA (20) =====
    compactCourse("bn", "Bengali", "বাংলা", "ব", "Rich literary tradition of Bengal", "bn-IN", listOf(
        VocabSpec("নমস্কার", "Nomoshkar", "Hello", "Greeting"),
        VocabSpec("ধন্যবাদ", "Dhonnobad", "Thank you"),
        VocabSpec("বই", "Boi", "Book", "Noun"),
        VocabSpec("জল", "Jol", "Water", "Noun"),
        VocabSpec("বন্ধু", "Bondhu", "Friend", "Noun"),
        VocabSpec("শেখা", "Shekha", "To learn", "Verb")
    )),
    compactCourse("te", "Telugu", "తెలుగు", "తె", "Melodious classical language of Andhra & Telangana", "te-IN", listOf(
        VocabSpec("నమస్కారం", "Namaskāram", "Hello", "Greeting"),
        VocabSpec("ధన్యవాదాలు", "Dhanyavādālu", "Thank you"),
        VocabSpec("పుస్తకం", "Pustakam", "Book", "Noun"),
        VocabSpec("నీరు", "Nīru", "Water", "Noun"),
        VocabSpec("స్నేహితుడు", "Snēhituḍu", "Friend", "Noun"),
        VocabSpec("నేర్చుకోవడం", "Nērcukōvaḍaṁ", "Learning", "Noun")
    )),
    compactCourse("mr", "Marathi", "मराठी", "म", "Vibrant heritage language of Maharashtra", "mr-IN", listOf(
        VocabSpec("नमस्कार", "Namaskār", "Hello", "Greeting"),
        VocabSpec("धन्यवाद", "Dhanyavād", "Thank you"),
        VocabSpec("पुस्तक", "Pustak", "Book", "Noun"),
        VocabSpec("पाणी", "Pāṇī", "Water", "Noun"),
        VocabSpec("मित्र", "Mitra", "Friend", "Noun"),
        VocabSpec("शिकणे", "Śikaṇe", "To learn", "Verb")
    )),
    compactCourse("ta", "Tamil", "தமிழ்", "த", "One of the world's oldest living classical languages", "ta-IN", listOf(
        VocabSpec("வணக்கம்", "Vaṇakkam", "Hello", "Greeting"),
        VocabSpec("நன்றி", "Naṉṟi", "Thank you"),
        VocabSpec("புத்தகம்", "Puttakam", "Book", "Noun"),
        VocabSpec("தண்ணீர்", "Taṇṇīr", "Water", "Noun"),
        VocabSpec("நண்பன்", "Naṇpaṉ", "Friend", "Noun"),
        VocabSpec("கற்றல்", "Kaṟṟal", "Learning", "Noun")
    )),
    compactCourse("gu", "Gujarati", "ગુજરાતી", "ગ", "Energetic language of commerce & poetry", "gu-IN", listOf(
        VocabSpec("નમસ્તે", "Namaste", "Hello", "Greeting"),
        VocabSpec("આભાર", "Ābhār", "Thank you"),
        VocabSpec("પુસ્તક", "Pustak", "Book", "Noun"),
        VocabSpec("પાણી", "Pāṇī", "Water", "Noun"),
        VocabSpec("મિત્ર", "Mitra", "Friend", "Noun"),
        VocabSpec("શીખવું", "Śīkhavuṁ", "To learn", "Verb")
    )),
    compactCourse("ur", "Urdu", "اردو", "ا", "Graceful poetry & expressive Nastaliq script", "ur-PK", listOf(
        VocabSpec("سلام", "Salām", "Hello / Peace", "Greeting"),
        VocabSpec("شکریہ", "Shukriya", "Thank you"),
        VocabSpec("کتاب", "Kitāb", "Book", "Noun"),
        VocabSpec("پانی", "Pānī", "Water", "Noun"),
        VocabSpec("دوست", "Dost", "Friend", "Noun"),
        VocabSpec("سیکھنا", "Sīkhnā", "To learn", "Verb")
    )),
    compactCourse("kn", "Kannada", "ಕನ್ನಡ", "ಕ", "Classical script & literature of Karnataka", "kn-IN", listOf(
        VocabSpec("ನಮಸ್ಕಾರ", "Namaskāra", "Hello", "Greeting"),
        VocabSpec("ಧನ್ಯವಾದ", "Dhanyavāda", "Thank you"),
        VocabSpec("ಪುಸ್ತಕ", "Pustaka", "Book", "Noun"),
        VocabSpec("ನೀರು", "Nīru", "Water", "Noun"),
        VocabSpec("ಸ್ನೇಹಿತ", "Snēhita", "Friend", "Noun"),
        VocabSpec("ಕಲಿಯುವುದು", "Kaliyuvudu", "Learning", "Noun")
    )),
    compactCourse("ml", "Malayalam", "മലയാളം", "മ", "Curved script & high literacy heritage of Kerala", "ml-IN", listOf(
        VocabSpec("നമസ്കാരം", "Namaskāram", "Hello", "Greeting"),
        VocabSpec("നന്ദി", "Nandi", "Thank you"),
        VocabSpec("പുസ്തകം", "Pustakam", "Book", "Noun"),
        VocabSpec("വെള്ളം", "Veḷḷam", "Water", "Noun"),
        VocabSpec("സുഹൃത്ത്", "Suhr̥ttŭ", "Friend", "Noun"),
        VocabSpec("പഠിക്കുക", "Paṭhikkuka", "To study", "Verb")
    )),
    compactCourse("or", "Odia", "ଓଡ଼ିଆ", "ଓ", "Classical rounded script of Odisha", "or-IN", listOf(
        VocabSpec("ନମସ୍କାର", "Namaskāra", "Hello", "Greeting"),
        VocabSpec("ଧନ୍ୟବାଦ", "Dhanyabāda", "Thank you"),
        VocabSpec("ବହି", "Bahi", "Book", "Noun"),
        VocabSpec("ପାଣି", "Pāṇi", "Water", "Noun"),
        VocabSpec("ବନ୍ଧୁ", "Bandhu", "Friend", "Noun"),
        VocabSpec("ଶିଖିବା", "Śikhibā", "To learn", "Verb")
    )),
    compactCourse("pa", "Punjabi", "ਪੰਜਾਬੀ", "ਪ", "Warm Gurmukhi script & vibrant folk heritage", "pa-IN", listOf(
        VocabSpec("ਸਤ ਸ੍ਰੀ ਅਕਾਲ", "Sat Srī Akāl", "Hello", "Greeting"),
        VocabSpec("ਧੰਨਵਾਦ", "Dhannvād", "Thank you"),
        VocabSpec("ਕਿਤਾਬ", "Kitāb", "Book", "Noun"),
        VocabSpec("ਪਾਣੀ", "Pāṇī", "Water", "Noun"),
        VocabSpec("ਦੋਸਤ", "Dost", "Friend", "Noun"),
        VocabSpec("ਸਿੱਖਣਾ", "Sikkhaṇā", "To learn", "Verb")
    )),
    compactCourse("as", "Assamese", "অসমীয়া", "অ", "Eastern Indo-Aryan language of Assam", "as-IN", listOf(
        VocabSpec("নমস্কাৰ", "Nomoskar", "Hello", "Greeting"),
        VocabSpec("ধন্যবাদ", "Dhonyobad", "Thank you"),
        VocabSpec("কিতাপ", "Kitap", "Book", "Noun"),
        VocabSpec("পানী", "Pani", "Water", "Noun"),
        VocabSpec("বন্ধু", "Bondhu", "Friend", "Noun"),
        VocabSpec("শিকা", "Shika", "To learn", "Verb")
    )),
    compactCourse("mai", "Maithili", "मैथिली", "म", "Ancient literary tongue of Mithila", "hi-IN", listOf(
        VocabSpec("प्रणाम", "Praṇām", "Hello", "Greeting"),
        VocabSpec("धन्यवाद", "Dhanyavād", "Thank you"),
        VocabSpec("पोथी", "Pothī", "Book", "Noun"),
        VocabSpec("पानि", "Pāni", "Water", "Noun"),
        VocabSpec("सखा", "Sakhā", "Friend", "Noun"),
        VocabSpec("सीखब", "Sīkhab", "To learn", "Verb")
    )),
    compactCourse("ne", "Nepali", "नेपाली", "न", "Himalayan language in Devanagari script", "ne-NP", listOf(
        VocabSpec("नमस्ते", "Namaste", "Hello", "Greeting"),
        VocabSpec("धन्यवाद", "Dhanyavād", "Thank you"),
        VocabSpec("किताब", "Kitāb", "Book", "Noun"),
        VocabSpec("पानी", "Pānī", "Water", "Noun"),
        VocabSpec("साथी", "Sāthī", "Friend", "Noun"),
        VocabSpec("सिक्नु", "Siknu", "To learn", "Verb")
    )),
    compactCourse("si", "Sinhala", "සිංහල", "ස", "Graceful island language of Sri Lanka", "si-LK", listOf(
        VocabSpec("ආයුබෝවන්", "Āyubōvan", "Hello / Long life", "Greeting"),
        VocabSpec("ස්තුතියි", "Stūtiyi", "Thank you"),
        VocabSpec("පොත", "Pota", "Book", "Noun"),
        VocabSpec("වතුර", "Vatura", "Water", "Noun"),
        VocabSpec("මිතුරා", "Miturā", "Friend", "Noun"),
        VocabSpec("ඉගෙනීම", "Igenīma", "Learning", "Noun")
    )),
    compactCourse("ks", "Kashmiri", "कॉशुर", "क", "Poetic valley language of Kashmir", "hi-IN", listOf(
        VocabSpec("आदाब", "Ādāb", "Hello", "Greeting"),
        VocabSpec("शुक्रिया", "Shukriya", "Thank you"),
        VocabSpec("किताब", "Kitāb", "Book", "Noun"),
        VocabSpec("आब", "Āb", "Water", "Noun"),
        VocabSpec("दोस्त", "Dost", "Friend", "Noun"),
        VocabSpec("ह्येछुन", "Hyechun", "To learn", "Verb")
    )),
    compactCourse("sd", "Sindhi", "सिन्धी", "स", "Ancient language of the Indus region", "hi-IN", listOf(
        VocabSpec("नमस्ते", "Namaste", "Hello", "Greeting"),
        VocabSpec("मेहरबानी", "Meharbānī", "Thank you"),
        VocabSpec("किताबु", "Kitābu", "Book", "Noun"),
        VocabSpec("पाणी", "Pāṇī", "Water", "Noun"),
        VocabSpec("दोस्तु", "Dostu", "Friend", "Noun"),
        VocabSpec("सिखण", "Sikhaṇ", "To learn", "Verb")
    )),
    compactCourse("kok", "Konkani", "कोंकणी", "क", "Coastal language of Goa & the Konkan", "hi-IN", listOf(
        VocabSpec("नमस्कार", "Namaskār", "Hello", "Greeting"),
        VocabSpec("देव बरें करूं", "Dev Baren Karun", "Thank you"),
        VocabSpec("पुस्तक", "Pustak", "Book", "Noun"),
        VocabSpec("उदक", "Udak", "Water", "Noun"),
        VocabSpec("इश्ट", "Iṣṭ", "Friend", "Noun"),
        VocabSpec("शिकप", "Śikap", "Learning", "Noun")
    )),
    compactCourse("mni", "Manipuri", "মৈতৈলোন্", "ম", "Classical dance & Meitei heritage of Manipur", "bn-IN", listOf(
        VocabSpec("খুরুমজরি", "Khurumjari", "Hello", "Greeting"),
        VocabSpec("থাগৎচরি", "Thagatchari", "Thank you"),
        VocabSpec("লাইরিক", "Lairik", "Book", "Noun"),
        VocabSpec("ঈশিং", "Ishing", "Water", "Noun"),
        VocabSpec("মরূপ", "Marup", "Friend", "Noun"),
        VocabSpec("তমশবা", "Tamshaba", "To learn", "Verb")
    )),
    compactCourse("doi", "Dogri", "डोगरी", "ड", "Expressive language of Jammu & Himachal hills", "hi-IN", listOf(
        VocabSpec("नमस्ते", "Namaste", "Hello", "Greeting"),
        VocabSpec("धन्नवाद", "Dhannvād", "Thank you"),
        VocabSpec("कताब", "Katāb", "Book", "Noun"),
        VocabSpec("पानी", "Pānī", "Water", "Noun"),
        VocabSpec("मित्तर", "Mittar", "Friend", "Noun"),
        VocabSpec("सिखना", "Sikhnā", "To learn", "Verb")
    )),
    compactCourse("bho", "Bhojpuri", "भोजपुरी", "भ", "Heartland dialect rich in warmth & song", "hi-IN", listOf(
        VocabSpec("प्रणाम", "Praṇām", "Hello", "Greeting"),
        VocabSpec("धन्यवाद", "Dhanyavād", "Thank you"),
        VocabSpec("किताब", "Kitāb", "Book", "Noun"),
        VocabSpec("पानी", "Pānī", "Water", "Noun"),
        VocabSpec("संगी", "Saṅgī", "Friend", "Noun"),
        VocabSpec("सीखल", "Sīkhal", "To learn", "Verb")
    )),

    // ===== EUROPE (30) =====
    compactCourse("pt", "Portuguese", "Português", "ã", "Global language of Portugal & Brazil", "pt-BR", listOf(
        VocabSpec("Olá", "oh-LAH", "Hello", "Greeting"),
        VocabSpec("Obrigado", "oh-bree-GAH-doo", "Thank you"),
        VocabSpec("Livro", "LEE-vroo", "Book", "Noun"),
        VocabSpec("Água", "AH-gwah", "Water", "Noun"),
        VocabSpec("Amigo", "ah-MEE-goo", "Friend", "Noun"),
        VocabSpec("Aprender", "ah-pren-DEHR", "To learn", "Verb")
    )),
    compactCourse("ru", "Russian", "Русский", "Д", "Literary giant written in Cyrillic", "ru-RU", listOf(
        VocabSpec("Привет", "Privet", "Hello", "Greeting"),
        VocabSpec("Спасибо", "Spasibo", "Thank you"),
        VocabSpec("Книга", "Kniga", "Book", "Noun"),
        VocabSpec("Вода", "Voda", "Water", "Noun"),
        VocabSpec("Друг", "Drug", "Friend", "Noun"),
        VocabSpec("Учиться", "Uchitsya", "To learn", "Verb")
    )),
    compactCourse("nl", "Dutch", "Nederlands", "ij", "Clear Germanic language of the Netherlands", "nl-NL", listOf(
        VocabSpec("Hallo", "HAH-lo", "Hello", "Greeting"),
        VocabSpec("Dank je", "DAHN-kyuh", "Thank you"),
        VocabSpec("Boek", "book", "Book", "Noun"),
        VocabSpec("Water", "VAH-ter", "Water", "Noun"),
        VocabSpec("Vriend", "vreent", "Friend", "Noun"),
        VocabSpec("Leren", "LEH-ren", "To learn", "Verb")
    )),
    compactCourse("pl", "Polish", "Polski", "ł", "Central European language of science & arts", "pl-PL", listOf(
        VocabSpec("Cześć", "cheshch", "Hello", "Greeting"),
        VocabSpec("Dziękuję", "jen-KOO-yeh", "Thank you"),
        VocabSpec("Książka", "kshohnzh-kah", "Book", "Noun"),
        VocabSpec("Woda", "VOH-dah", "Water", "Noun"),
        VocabSpec("Przyjaciel", "pshi-YAH-chel", "Friend", "Noun"),
        VocabSpec("Uczyć się", "OO-chich sheh", "To learn", "Verb")
    )),
    compactCourse("el", "Greek", "Ελληνικά", "Ω", "Root language of mathematics, logic & philosophy", "el-GR", listOf(
        VocabSpec("Γεια σας", "Ya sas", "Hello", "Greeting"),
        VocabSpec("Ευχαριστώ", "Efharistó", "Thank you"),
        VocabSpec("Βιβλίο", "Vivlío", "Book", "Noun"),
        VocabSpec("Νερό", "Neró", "Water", "Noun"),
        VocabSpec("Φίλος", "Fílos", "Friend", "Noun"),
        VocabSpec("Μαθαίνω", "Mathéno", "I learn", "Verb")
    )),
    compactCourse("sv", "Swedish", "Svenska", "å", "Melodic Nordic language of innovation", "sv-SE", listOf(
        VocabSpec("Hej", "hay", "Hello", "Greeting"),
        VocabSpec("Tack", "tahk", "Thank you"),
        VocabSpec("Bok", "book", "Book", "Noun"),
        VocabSpec("Vatten", "VAH-ten", "Water", "Noun"),
        VocabSpec("Vän", "vehn", "Friend", "Noun"),
        VocabSpec("Lära", "LEH-rah", "To learn", "Verb")
    )),
    compactCourse("no", "Norwegian", "Norsk", "ø", "Crisp Scandinavian tongue of fjords & stories", "nb-NO", listOf(
        VocabSpec("Hei", "hay", "Hello", "Greeting"),
        VocabSpec("Takk", "tahk", "Thank you"),
        VocabSpec("Bok", "book", "Book", "Noun"),
        VocabSpec("Vann", "vahn", "Water", "Noun"),
        VocabSpec("Venn", "vehn", "Friend", "Noun"),
        VocabSpec("Lære", "LEH-reh", "To learn", "Verb")
    )),
    compactCourse("da", "Danish", "Dansk", "æ", "Language of design & cozy hygge", "da-DK", listOf(
        VocabSpec("Hej", "hi", "Hello", "Greeting"),
        VocabSpec("Tak", "tahk", "Thank you"),
        VocabSpec("Bog", "boh", "Book", "Noun"),
        VocabSpec("Vand", "van", "Water", "Noun"),
        VocabSpec("Ven", "vehn", "Friend", "Noun"),
        VocabSpec("Lære", "LEH-uh", "To learn", "Verb")
    )),
    compactCourse("fi", "Finnish", "Suomi", "ä", "Unique Uralic language with crisp phonetics", "fi-FI", listOf(
        VocabSpec("Hei", "hay", "Hello", "Greeting"),
        VocabSpec("Kiitos", "KEE-tohs", "Thank you"),
        VocabSpec("Kirja", "KEER-yah", "Book", "Noun"),
        VocabSpec("Vesi", "VEH-see", "Water", "Noun"),
        VocabSpec("Ystävä", "EUS-tah-vah", "Friend", "Noun"),
        VocabSpec("Oppia", "OHP-pee-ah", "To learn", "Verb")
    )),
    compactCourse("cs", "Czech", "Čeština", "ř", "Bohemian language in the heart of Europe", "cs-CZ", listOf(
        VocabSpec("Ahoj", "AH-hoy", "Hello", "Greeting"),
        VocabSpec("Děkuji", "DYEH-koo-yee", "Thank you"),
        VocabSpec("Kniha", "KNEE-hah", "Book", "Noun"),
        VocabSpec("Voda", "VOH-dah", "Water", "Noun"),
        VocabSpec("Přítel", "PRZHEE-tel", "Friend", "Noun"),
        VocabSpec("Učit se", "OO-chit seh", "To learn", "Verb")
    )),
    compactCourse("hu", "Hungarian", "Magyar", "ő", "Expressive Uralic language of Budapest", "hu-HU", listOf(
        VocabSpec("Szia", "SEE-ah", "Hello", "Greeting"),
        VocabSpec("Köszönöm", "KUH-suh-nuhm", "Thank you"),
        VocabSpec("Könyv", "kuhnv", "Book", "Noun"),
        VocabSpec("Víz", "veez", "Water", "Noun"),
        VocabSpec("Barát", "BAH-raht", "Friend", "Noun"),
        VocabSpec("Tanulni", "TAH-nool-nee", "To learn", "Verb")
    )),
    compactCourse("ro", "Romanian", "Română", "ă", "Eastern Romance language rooted in Latin", "ro-RO", listOf(
        VocabSpec("Salut", "sah-LOOT", "Hello", "Greeting"),
        VocabSpec("Mulțumesc", "mool-tsoo-MESK", "Thank you"),
        VocabSpec("Carte", "KAHR-teh", "Book", "Noun"),
        VocabSpec("Apă", "AH-puh", "Water", "Noun"),
        VocabSpec("Prieten", "pree-EH-ten", "Friend", "Noun"),
        VocabSpec("A învăța", "ah uhn-vuh-TSAH", "To learn", "Verb")
    )),
    compactCourse("uk", "Ukrainian", "Українська", "ї", "Melodic East Slavic language & folklore", "uk-UA", listOf(
        VocabSpec("Привіт", "Pryvit", "Hello", "Greeting"),
        VocabSpec("Дякую", "Dyakuyu", "Thank you"),
        VocabSpec("Книга", "Knyha", "Book", "Noun"),
        VocabSpec("Вода", "Voda", "Water", "Noun"),
        VocabSpec("Друг", "Druh", "Friend", "Noun"),
        VocabSpec("Вчитися", "Vchytysya", "To learn", "Verb")
    )),
    compactCourse("bg", "Bulgarian", "Български", "ж", "Birthplace of the Cyrillic alphabet", "bg-BG", listOf(
        VocabSpec("Здравей", "Zdravey", "Hello", "Greeting"),
        VocabSpec("Благодаря", "Blagodarya", "Thank you"),
        VocabSpec("Книга", "Kniga", "Book", "Noun"),
        VocabSpec("Вода", "Voda", "Water", "Noun"),
        VocabSpec("Приятел", "Priyatel", "Friend", "Noun"),
        VocabSpec("Уча", "Ucha", "To learn", "Verb")
    )),
    compactCourse("hr", "Croatian", "Hrvatski", "č", "Adriatic Slavic language spoken in Croatia", "hr-HR", listOf(
        VocabSpec("Bok", "bohk", "Hello", "Greeting"),
        VocabSpec("Hvala", "HVAH-lah", "Thank you"),
        VocabSpec("Knjiga", "KNYEE-gah", "Book", "Noun"),
        VocabSpec("Voda", "VOH-dah", "Water", "Noun"),
        VocabSpec("Prijatelj", "PREE-yah-tely", "Friend", "Noun"),
        VocabSpec("Učiti", "OO-chee-tee", "To learn", "Verb")
    )),
    compactCourse("sr", "Serbian", "Српски", "ђ", "Rich Balkan language using Cyrillic & Latin", "sr-RS", listOf(
        VocabSpec("Здраво", "Zdravo", "Hello", "Greeting"),
        VocabSpec("Хвала", "Hvala", "Thank you"),
        VocabSpec("Књига", "Knjiga", "Book", "Noun"),
        VocabSpec("Вода", "Voda", "Water", "Noun"),
        VocabSpec("Пријатељ", "Prijatelj", "Friend", "Noun"),
        VocabSpec("Учити", "Učiti", "To learn", "Verb")
    )),
    compactCourse("sk", "Slovak", "Slovenčina", "ť", "Friendly West Slavic language of Slovakia", "sk-SK", listOf(
        VocabSpec("Ahoj", "AH-hoy", "Hello", "Greeting"),
        VocabSpec("Ďakujem", "DYAH-koo-yem", "Thank you"),
        VocabSpec("Kniha", "KNEE-hah", "Book", "Noun"),
        VocabSpec("Voda", "VOH-dah", "Water", "Noun"),
        VocabSpec("Priateľ", "PREE-ah-tyely", "Friend", "Noun"),
        VocabSpec("Učiť sa", "OO-chit sah", "To learn", "Verb")
    )),
    compactCourse("sl", "Slovenian", "Slovenščina", "š", "Alpine Slavic language with dual grammar", "sl-SI", listOf(
        VocabSpec("Živjo", "ZHEEV-yo", "Hello", "Greeting"),
        VocabSpec("Hvala", "HVAH-lah", "Thank you"),
        VocabSpec("Knjiga", "KNEE-gah", "Book", "Noun"),
        VocabSpec("Voda", "VOH-dah", "Water", "Noun"),
        VocabSpec("Prijatelj", "pree-YAH-tel", "Friend", "Noun"),
        VocabSpec("Učiti se", "oo-CHEE-tee seh", "To learn", "Verb")
    )),
    compactCourse("lt", "Lithuanian", "Lietuvių", "ė", "Archaic Baltic tongue close to Sanskrit roots", "lt-LT", listOf(
        VocabSpec("Labas", "LAH-bahs", "Hello", "Greeting"),
        VocabSpec("Ačiū", "AH-choo", "Thank you"),
        VocabSpec("Knyga", "KNEE-gah", "Book", "Noun"),
        VocabSpec("Vanduo", "vahn-DWOH", "Water", "Noun"),
        VocabSpec("Draugas", "DROW-gahs", "Friend", "Noun"),
        VocabSpec("Mokytis", "MOH-kee-tis", "To learn", "Verb")
    )),
    compactCourse("lv", "Latvian", "Latviešu", "ā", "Baltic language of song & folklore", "lv-LV", listOf(
        VocabSpec("Sveiki", "SVAY-kee", "Hello", "Greeting"),
        VocabSpec("Paldies", "PAHL-dees", "Thank you"),
        VocabSpec("Grāmata", "GRAH-mah-tah", "Book", "Noun"),
        VocabSpec("Ūdens", "OO-dens", "Water", "Noun"),
        VocabSpec("Draugs", "drowks", "Friend", "Noun"),
        VocabSpec("Mācīties", "MAH-tsee-tees", "To learn", "Verb")
    )),
    compactCourse("et", "Estonian", "Eesti", "õ", "Digital-forward Finnic language of Estonia", "et-EE", listOf(
        VocabSpec("Tere", "TEH-reh", "Hello", "Greeting"),
        VocabSpec("Aitäh", "EYE-tah", "Thank you"),
        VocabSpec("Raamat", "RAH-maht", "Book", "Noun"),
        VocabSpec("Vesi", "VEH-see", "Water", "Noun"),
        VocabSpec("Sõber", "SUH-behr", "Friend", "Noun"),
        VocabSpec("Õppida", "UHP-pee-dah", "To learn", "Verb")
    )),
    compactCourse("ga", "Irish", "Gaeilge", "é", "Ancient Celtic language of Ireland", "ga-IE", listOf(
        VocabSpec("Dia duit", "DEE-ah gwitch", "Hello", "Greeting"),
        VocabSpec("Go raibh maith agat", "guh rev mah ah-gut", "Thank you"),
        VocabSpec("Leabhar", "LYOW-er", "Book", "Noun"),
        VocabSpec("Uisce", "ISH-keh", "Water", "Noun"),
        VocabSpec("Cara", "KAH-rah", "Friend", "Noun"),
        VocabSpec("Foghlaim", "FOW-lim", "To learn", "Verb")
    )),
    compactCourse("cy", "Welsh", "Cymraeg", "ŷ", "Musical Brythonic Celtic tongue of Wales", "cy-GB", listOf(
        VocabSpec("Helo", "HEH-lo", "Hello", "Greeting"),
        VocabSpec("Diolch", "DEE-olkh", "Thank you"),
        VocabSpec("Llyfr", "HLEE-ver", "Book", "Noun"),
        VocabSpec("Dŵr", "door", "Water", "Noun"),
        VocabSpec("Ffrind", "frind", "Friend", "Noun"),
        VocabSpec("Dysgu", "DUS-kee", "To learn", "Verb")
    )),
    compactCourse("gd", "Scottish Gaelic", "Gàidhlig", "à", "Highland Celtic language of Scotland", "en-GB", listOf(
        VocabSpec("Halò", "hah-LO", "Hello", "Greeting"),
        VocabSpec("Tapadh leat", "TAH-pah let", "Thank you"),
        VocabSpec("Leabhar", "LYOW-er", "Book", "Noun"),
        VocabSpec("Uisge", "OOSH-keh", "Water", "Noun"),
        VocabSpec("Caraid", "KAH-rij", "Friend", "Noun"),
        VocabSpec("Ionnsachadh", "YOON-suh-khuh", "Learning", "Noun")
    )),
    compactCourse("ca", "Catalan", "Català", "ç", "Mediterranean language of Barcelona", "ca-ES", listOf(
        VocabSpec("Hola", "OH-lah", "Hello", "Greeting"),
        VocabSpec("Gràcies", "GRAH-syehs", "Thank you"),
        VocabSpec("Llibre", "LYEE-breh", "Book", "Noun"),
        VocabSpec("Aigua", "EYE-gwah", "Water", "Noun"),
        VocabSpec("Amic", "ah-MEEK", "Friend", "Noun"),
        VocabSpec("Aprendre", "ah-PREHN-dreh", "To learn", "Verb")
    )),
    compactCourse("eu", "Basque", "Euskara", "x", "Fascinating language isolate of the Pyrenees", "eu-ES", listOf(
        VocabSpec("Kaixo", "KY-sho", "Hello", "Greeting"),
        VocabSpec("Eskerrik asko", "es-KEH-rik AS-ko", "Thank you"),
        VocabSpec("Liburu", "lee-BOO-roo", "Book", "Noun"),
        VocabSpec("Ur", "oor", "Water", "Noun"),
        VocabSpec("Lagun", "LAH-goon", "Friend", "Noun"),
        VocabSpec("Ikasi", "ee-KAH-see", "To learn", "Verb")
    )),
    compactCourse("gl", "Galician", "Galego", "ñ", "Atlantic Romance language of NW Spain", "gl-ES", listOf(
        VocabSpec("Ola", "OH-lah", "Hello", "Greeting"),
        VocabSpec("Grazas", "GRAH-thahs", "Thank you"),
        VocabSpec("Libro", "LEE-broh", "Book", "Noun"),
        VocabSpec("Auga", "OW-gah", "Water", "Noun"),
        VocabSpec("Amigo", "ah-MEE-goh", "Friend", "Noun"),
        VocabSpec("Aprender", "ah-pren-DEHR", "To learn", "Verb")
    )),
    compactCourse("is", "Icelandic", "Íslenska", "ð", "Old Norse descendant spoken in Iceland", "is-IS", listOf(
        VocabSpec("Halló", "HAH-loh", "Hello", "Greeting"),
        VocabSpec("Takk", "tahk", "Thank you"),
        VocabSpec("Bók", "bohk", "Book", "Noun"),
        VocabSpec("Vatn", "vaht-n", "Water", "Noun"),
        VocabSpec("Vinur", "VEE-noor", "Friend", "Noun"),
        VocabSpec("Læra", "LIE-rah", "To learn", "Verb")
    )),
    compactCourse("sq", "Albanian", "Shqip", "ë", "Independent branch of Indo-European", "sq-AL", listOf(
        VocabSpec("Përshëndetje", "pur-shun-DEHT-yeh", "Hello", "Greeting"),
        VocabSpec("Faleminderit", "fah-leh-min-DEH-rit", "Thank you"),
        VocabSpec("Libër", "LEE-bur", "Book", "Noun"),
        VocabSpec("Ujë", "OO-yuh", "Water", "Noun"),
        VocabSpec("Mik", "meek", "Friend", "Noun"),
        VocabSpec("Mësoj", "muh-SOY", "I learn", "Verb")
    )),
    compactCourse("mk", "Macedonian", "Македонски", "ќ", "South Slavic language using Cyrillic", "mk-MK", listOf(
        VocabSpec("Здраво", "Zdravo", "Hello", "Greeting"),
        VocabSpec("Благодарам", "Blagodaram", "Thank you"),
        VocabSpec("Книга", "Kniga", "Book", "Noun"),
        VocabSpec("Вода", "Voda", "Water", "Noun"),
        VocabSpec("Пријател", "Prijatel", "Friend", "Noun"),
        VocabSpec("Учи", "Uči", "To learn", "Verb")
    ))
)
