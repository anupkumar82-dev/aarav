package com.example.data.curriculum

import com.example.data.model.LanguageCourse

internal val extraLanguagesPart2: List<LanguageCourse> = listOf(
    // ===== EAST & SOUTHEAST ASIA (14) =====
    compactCourse("vi", "Vietnamese", "Tiếng Việt", "đ", "Tonal language written in expressive Latin", "vi-VN", listOf(
        VocabSpec("Xin chào", "sin chow", "Hello", "Greeting"),
        VocabSpec("Cảm ơn", "kahm uhn", "Thank you"),
        VocabSpec("Sách", "sak", "Book", "Noun"),
        VocabSpec("Nước", "nuhk", "Water", "Noun"),
        VocabSpec("Bạn", "bahn", "Friend", "Noun"),
        VocabSpec("Học", "hok", "To learn", "Verb")
    )),
    compactCourse("th", "Thai", "ภาษาไทย", "ก", "Graceful Southeast Asian script & tone", "th-TH", listOf(
        VocabSpec("สวัสดี", "Sawasdee", "Hello", "Greeting"),
        VocabSpec("ขอบคุณ", "Khob khun", "Thank you"),
        VocabSpec("หนังสือ", "Nangsue", "Book", "Noun"),
        VocabSpec("น้ำ", "Nam", "Water", "Noun"),
        VocabSpec("เพื่อน", "Phuean", "Friend", "Noun"),
        VocabSpec("เรียนรู้", "Rian ru", "To learn", "Verb")
    )),
    compactCourse("id", "Indonesian", "Bahasa Indonesia", "b", "Clear archipelago language with easy grammar", "id-ID", listOf(
        VocabSpec("Halo", "HAH-lo", "Hello", "Greeting"),
        VocabSpec("Terima kasih", "teh-REE-mah KAH-see", "Thank you"),
        VocabSpec("Buku", "BOO-koo", "Book", "Noun"),
        VocabSpec("Air", "AH-eer", "Water", "Noun"),
        VocabSpec("Teman", "TEH-mahn", "Friend", "Noun"),
        VocabSpec("Belajar", "beh-LAH-jar", "To learn", "Verb")
    )),
    compactCourse("ms", "Malay", "Bahasa Melayu", "m", "Widely spoken trade language of SE Asia", "ms-MY", listOf(
        VocabSpec("Selamat", "seh-LAH-maht", "Hello / Peace", "Greeting"),
        VocabSpec("Terima kasih", "teh-REE-mah KAH-see", "Thank you"),
        VocabSpec("Buku", "BOO-koo", "Book", "Noun"),
        VocabSpec("Air", "ah-EER", "Water", "Noun"),
        VocabSpec("Kawan", "KAH-wahn", "Friend", "Noun"),
        VocabSpec("Belajar", "beh-LAH-jar", "To learn", "Verb")
    )),
    compactCourse("tl", "Tagalog", "Filipino", "g", "Warm Austronesian language of the Philippines", "fil-PH", listOf(
        VocabSpec("Kumusta", "koo-moos-TAH", "Hello", "Greeting"),
        VocabSpec("Salamat", "sah-LAH-maht", "Thank you"),
        VocabSpec("Aklat", "ahk-LAHT", "Book", "Noun"),
        VocabSpec("Tubig", "TOO-big", "Water", "Noun"),
        VocabSpec("Kaibigan", "kah-ee-BEE-gahn", "Friend", "Noun"),
        VocabSpec("Matuto", "mah-TOO-toh", "To learn", "Verb")
    )),
    compactCourse("my", "Burmese", "မြန်မာ", "မ", "Circular script heritage of Myanmar", "my-MM", listOf(
        VocabSpec("မင်္ဂလာပါ", "Mingalaba", "Hello", "Greeting"),
        VocabSpec("ကျေးဇူးတင်ပါတယ်", "Chezu tinbade", "Thank you"),
        VocabSpec("စာအုပ်", "Sa-oke", "Book", "Noun"),
        VocabSpec("ရေ", "Ye", "Water", "Noun"),
        VocabSpec("သူငယ်ချင်း", "Thungechin", "Friend", "Noun"),
        VocabSpec("သင်ယူ", "Thin-yu", "To learn", "Verb")
    )),
    compactCourse("km", "Khmer", "ភាសាខ្មែរ", "ក", "Classical Angkor script of Cambodia", "km-KH", listOf(
        VocabSpec("សួស្តី", "Suostei", "Hello", "Greeting"),
        VocabSpec("អរគុណ", "Orkun", "Thank you"),
        VocabSpec("សៀវភៅ", "Sievphov", "Book", "Noun"),
        VocabSpec("ទឹក", "Teuk", "Water", "Noun"),
        VocabSpec("មិត្តភក្តិ", "Mittpheak", "Friend", "Noun"),
        VocabSpec("រៀន", "Rien", "To study", "Verb")
    )),
    compactCourse("lo", "Lao", "ພາສາລາວ", "ລ", "Gentle tonal language of Laos", "lo-LA", listOf(
        VocabSpec("ສະບາຍດີ", "Sabaidee", "Hello", "Greeting"),
        VocabSpec("ຂອບໃຈ", "Khop chai", "Thank you"),
        VocabSpec("ປຶ້ມ", "Puem", "Book", "Noun"),
        VocabSpec("ນ້ຳ", "Nam", "Water", "Noun"),
        VocabSpec("ໝູ່", "Muu", "Friend", "Noun"),
        VocabSpec("ຮຽນ", "Hian", "To learn", "Verb")
    )),
    compactCourse("yue", "Cantonese", "廣東話", "粵", "Lively tonal language of Hong Kong & Guangdong", "zh-HK", listOf(
        VocabSpec("你好", "Néih hóu", "Hello", "Greeting"),
        VocabSpec("多謝", "Dō jeh", "Thank you"),
        VocabSpec("書", "Syū", "Book", "Noun"),
        VocabSpec("水", "Séui", "Water", "Noun"),
        VocabSpec("朋友", "Pàhng-yáuh", "Friend", "Noun"),
        VocabSpec("學習", "Hohk-jaahp", "To learn", "Verb")
    )),
    compactCourse("jv", "Javanese", "Basa Jawa", "ꦗ", "Cultural heart language of Java, Indonesia", "jv-ID", listOf(
        VocabSpec("Halo", "HAH-lo", "Hello", "Greeting"),
        VocabSpec("Matur nuwun", "mah-TOOR noo-WOON", "Thank you"),
        VocabSpec("Buku", "BOO-koo", "Book", "Noun"),
        VocabSpec("Banyu", "BAH-nyoo", "Water", "Noun"),
        VocabSpec("Kanca", "KAHN-chah", "Friend", "Noun"),
        VocabSpec("Sinau", "see-NOW", "To study", "Verb")
    )),
    compactCourse("su", "Sundanese", "Basa Sunda", "ᮞ", "Warm mountain language of West Java", "su-ID", listOf(
        VocabSpec("Sampurasun", "sahm-poo-RAH-soon", "Hello", "Greeting"),
        VocabSpec("Hatur nuhun", "hah-TOOR noo-HOON", "Thank you"),
        VocabSpec("Buku", "BOO-koo", "Book", "Noun"),
        VocabSpec("Cai", "CHAH-ee", "Water", "Noun"),
        VocabSpec("Rerencangan", "reh-rehn-CHAH-ngan", "Friend", "Noun"),
        VocabSpec("Diajar", "dee-AH-jar", "To learn", "Verb")
    )),
    compactCourse("ceb", "Cebuano", "Binisaya", "s", "Major language of the central Philippines", "fil-PH", listOf(
        VocabSpec("Kumusta", "koo-moos-TAH", "Hello", "Greeting"),
        VocabSpec("Salamat", "sah-LAH-maht", "Thank you"),
        VocabSpec("Libro", "LEE-broh", "Book", "Noun"),
        VocabSpec("Tubig", "TOO-big", "Water", "Noun"),
        VocabSpec("Higala", "hee-GAH-lah", "Friend", "Noun"),
        VocabSpec("Tuon", "TOO-ohn", "To study", "Verb")
    )),
    compactCourse("mn", "Mongolian", "Монгол", "М", "Language of the vast Central Asian steppe", "mn-MN", listOf(
        VocabSpec("Сайн байна уу", "Sain bain uu", "Hello", "Greeting"),
        VocabSpec("Баярлалаа", "Bayarlalaa", "Thank you"),
        VocabSpec("Ном", "Nom", "Book", "Noun"),
        VocabSpec("Ус", "Us", "Water", "Noun"),
        VocabSpec("Найз", "Naiz", "Friend", "Noun"),
        VocabSpec("Сурах", "Surakh", "To learn", "Verb")
    )),
    compactCourse("bo", "Tibetan", "བོད་སྐད", "བ", "Himalayan script rooted in Indic tradition", "en-US", listOf(
        VocabSpec("བཀྲ་ཤིས་བདེ་ལེགས", "Tashi delek", "Hello / Blessings", "Greeting"),
        VocabSpec("ཐུགས་རྗེ་ཆེ", "Thukje che", "Thank you"),
        VocabSpec("དཔེ་ཆ", "Pecha", "Book", "Noun"),
        VocabSpec("ཆུ", "Chu", "Water", "Noun"),
        VocabSpec("གྲོགས་པོ", "Drokpo", "Friend", "Noun"),
        VocabSpec("སློབ་སྦྱོང", "Lob jong", "Study / Learning", "Noun")
    )),

    // ===== MIDDLE EAST & CENTRAL ASIA (12) =====
    compactCourse("tr", "Turkish", "Türkçe", "ğ", "Logical vowel-harmony bridge of two continents", "tr-TR", listOf(
        VocabSpec("Merhaba", "mehr-HAH-bah", "Hello", "Greeting"),
        VocabSpec("Teşekkürler", "teh-shek-KÜR-lehr", "Thank you"),
        VocabSpec("Kitap", "kee-TAHP", "Book", "Noun"),
        VocabSpec("Su", "soo", "Water", "Noun"),
        VocabSpec("Arkadaş", "ahr-kah-DAHSH", "Friend", "Noun"),
        VocabSpec("Öğrenmek", "uh-ren-MEK", "To learn", "Verb")
    )),
    compactCourse("fa", "Persian", "فارسی", "ف", "Poetic language of Rumi, Hafez & astronomy", "fa-IR", listOf(
        VocabSpec("سلام", "Salām", "Hello / Peace", "Greeting"),
        VocabSpec("ممنون", "Mamnoon", "Thank you"),
        VocabSpec("کتاب", "Ketāb", "Book", "Noun"),
        VocabSpec("آب", "Āb", "Water", "Noun"),
        VocabSpec("دوست", "Doost", "Friend", "Noun"),
        VocabSpec("یاد گرفتن", "Yād gereftan", "To learn", "Verb")
    )),
    compactCourse("he", "Hebrew", "עברית", "ש", "Ancient Semitic language revived for modern life", "he-IL", listOf(
        VocabSpec("שלום", "Shalom", "Hello / Peace", "Greeting"),
        VocabSpec("תודה", "Todah", "Thank you"),
        VocabSpec("ספר", "Sefer", "Book", "Noun"),
        VocabSpec("מים", "Mayim", "Water", "Noun"),
        VocabSpec("חבר", "Chaver", "Friend", "Noun"),
        VocabSpec("ללמוד", "Lilmod", "To learn", "Verb")
    )),
    compactCourse("ps", "Pashto", "پښتو", "ښ", "Mountain language of Afghanistan & NW Pakistan", "ps-AF", listOf(
        VocabSpec("سلام", "Salām", "Hello", "Greeting"),
        VocabSpec("مننه", "Manana", "Thank you"),
        VocabSpec("کتاب", "Kitāb", "Book", "Noun"),
        VocabSpec("اوبه", "Obah", "Water", "Noun"),
        VocabSpec("ملګری", "Malgarey", "Friend", "Noun"),
        VocabSpec("زده کول", "Zda kawul", "To learn", "Verb")
    )),
    compactCourse("ku", "Kurdish", "Kurdî", "ê", "Expressive Indo-Iranian language across highlands", "tr-TR", listOf(
        VocabSpec("Silav", "see-LAHV", "Hello", "Greeting"),
        VocabSpec("Spas", "spahs", "Thank you"),
        VocabSpec("Pirtûk", "peer-TOOK", "Book", "Noun"),
        VocabSpec("Av", "ahv", "Water", "Noun"),
        VocabSpec("Heval", "heh-VAHL", "Friend", "Noun"),
        VocabSpec("Fêrbûn", "fehr-BOON", "Learning", "Noun")
    )),
    compactCourse("az", "Azerbaijani", "Azərbaycanca", "ə", "Turkic language along the Caspian Sea", "az-AZ", listOf(
        VocabSpec("Salam", "sah-LAHM", "Hello", "Greeting"),
        VocabSpec("Təşəkkür", "teh-shek-KÜR", "Thank you"),
        VocabSpec("Kitab", "kee-TAHB", "Book", "Noun"),
        VocabSpec("Su", "soo", "Water", "Noun"),
        VocabSpec("Dost", "dohst", "Friend", "Noun"),
        VocabSpec("Öyrənmək", "uhy-ren-MEK", "To learn", "Verb")
    )),
    compactCourse("hy", "Armenian", "Հայերեն", "Ա", "Unique ancient alphabet of Mount Ararat", "hy-AM", listOf(
        VocabSpec("Բարև", "Barev", "Hello", "Greeting"),
        VocabSpec("Շնորհակալություն", "Shnorhakalutyun", "Thank you"),
        VocabSpec("Գիրք", "Girk", "Book", "Noun"),
        VocabSpec("Ջուր", "Jur", "Water", "Noun"),
        VocabSpec("Ընկեր", "Enker", "Friend", "Noun"),
        VocabSpec("Սովորել", "Sovorel", "To learn", "Verb")
    )),
    compactCourse("ka", "Georgian", "ქართული", "ქ", "Iconic curved Mkhedruli alphabet", "ka-GE", listOf(
        VocabSpec("გამარჯობა", "Gamarjoba", "Hello", "Greeting"),
        VocabSpec("მადლობა", "Madloba", "Thank you"),
        VocabSpec("წიგნი", "Tsigni", "Book", "Noun"),
        VocabSpec("წყალი", "Tsqali", "Water", "Noun"),
        VocabSpec("მეგობარი", "Megobari", "Friend", "Noun"),
        VocabSpec("სწავლა", "Stsavla", "Learning", "Noun")
    )),
    compactCourse("kk", "Kazakh", "Қазақша", "Қ", "Proud Turkic tongue of Kazakhstan", "kk-KZ", listOf(
        VocabSpec("Сәлем", "Sälem", "Hello", "Greeting"),
        VocabSpec("Рақмет", "Raqmet", "Thank you"),
        VocabSpec("Кітап", "Kitap", "Book", "Noun"),
        VocabSpec("Су", "Su", "Water", "Noun"),
        VocabSpec("Дос", "Dos", "Friend", "Noun"),
        VocabSpec("Үйрену", "Üirenu", "To learn", "Verb")
    )),
    compactCourse("uz", "Uzbek", "Oʻzbekcha", "oʻ", "Silk Road heritage of Samarkand & Bukhara", "uz-UZ", listOf(
        VocabSpec("Salom", "sah-LOM", "Hello", "Greeting"),
        VocabSpec("Rahmat", "rahkh-MAHT", "Thank you"),
        VocabSpec("Kitob", "kee-TOHB", "Book", "Noun"),
        VocabSpec("Suv", "soov", "Water", "Noun"),
        VocabSpec("Doʻst", "doost", "Friend", "Noun"),
        VocabSpec("Oʻrganish", "oor-gah-NISH", "Learning", "Noun")
    )),
    compactCourse("ky", "Kyrgyz", "Кыргызча", "ү", "Epic oral traditions of the Tien Shan", "ru-RU", listOf(
        VocabSpec("Салам", "Salam", "Hello", "Greeting"),
        VocabSpec("Рахмат", "Rakhmat", "Thank you"),
        VocabSpec("Китеп", "Kitep", "Book", "Noun"),
        VocabSpec("Суу", "Suu", "Water", "Noun"),
        VocabSpec("Дос", "Dos", "Friend", "Noun"),
        VocabSpec("Үйрөнүү", "Üirönüü", "Learning", "Noun")
    )),
    compactCourse("tg", "Tajik", "Тоҷикӣ", "ҷ", "Central Asian Persian in Cyrillic script", "ru-RU", listOf(
        VocabSpec("Салом", "Salom", "Hello", "Greeting"),
        VocabSpec("Раҳмат", "Rahmat", "Thank you"),
        VocabSpec("Китоб", "Kitob", "Book", "Noun"),
        VocabSpec("Об", "Ob", "Water", "Noun"),
        VocabSpec("Дӯст", "Düst", "Friend", "Noun"),
        VocabSpec("Омӯхтан", "Omükhtan", "To learn", "Verb")
    )),

    // ===== AFRICA (16) =====
    compactCourse("sw", "Swahili", "Kiswahili", "j", "Widely spoken unifying tongue of East Africa", "sw-KE", listOf(
        VocabSpec("Jambo", "JAHM-boh", "Hello", "Greeting"),
        VocabSpec("Asante", "ah-SAHN-teh", "Thank you"),
        VocabSpec("Kitabu", "kee-TAH-boo", "Book", "Noun"),
        VocabSpec("Maji", "MAH-jee", "Water", "Noun"),
        VocabSpec("Rafiki", "rah-FEE-kee", "Friend", "Noun"),
        VocabSpec("Kujifunza", "koo-jee-FOON-zah", "To learn", "Verb")
    )),
    compactCourse("yo", "Yoruba", "Yorùbá", "ẹ", "Rhythmic tonal language of West Africa", "en-NG", listOf(
        VocabSpec("Báwo", "BAH-woh", "Hello", "Greeting"),
        VocabSpec("Ẹ ṣé", "eh sheh", "Thank you"),
        VocabSpec("Ìwé", "ee-WEH", "Book", "Noun"),
        VocabSpec("Omi", "OH-mee", "Water", "Noun"),
        VocabSpec("Ọ̀rẹ́", "oh-REH", "Friend", "Noun"),
        VocabSpec("Kọ́", "koh", "To learn", "Verb")
    )),
    compactCourse("ig", "Igbo", "Asụsụ Igbo", "ụ", "Proverb-rich language of southeastern Nigeria", "en-NG", listOf(
        VocabSpec("Ndewo", "n-DEH-woh", "Hello", "Greeting"),
        VocabSpec("Daalụ", "DAH-loo", "Thank you"),
        VocabSpec("Akwụkwọ", "ah-KWOO-kwo", "Book", "Noun"),
        VocabSpec("Mmiri", "m-MEE-ree", "Water", "Noun"),
        VocabSpec("Enyi", "EH-nyee", "Friend", "Noun"),
        VocabSpec("Mụta", "MOO-tah", "To learn", "Verb")
    )),
    compactCourse("ha", "Hausa", "Hausa", "ƙ", "Major trade & literary language across West Africa", "en-NG", listOf(
        VocabSpec("Sannu", "SAHN-noo", "Hello", "Greeting"),
        VocabSpec("Na gode", "nah GOH-deh", "Thank you"),
        VocabSpec("Littafi", "lit-TAH-fee", "Book", "Noun"),
        VocabSpec("Ruwa", "ROO-wah", "Water", "Noun"),
        VocabSpec("Aboki", "ah-BOH-kee", "Friend", "Noun"),
        VocabSpec("Koyo", "KOH-yoh", "Learning", "Noun")
    )),
    compactCourse("zu", "Zulu", "isiZulu", "z", "Resonant Bantu language of South Africa", "zu-ZA", listOf(
        VocabSpec("Sawubona", "sah-woo-BOH-nah", "Hello", "Greeting"),
        VocabSpec("Ngiyabonga", "n-gee-yah-BOH-ngah", "Thank you"),
        VocabSpec("Incwadi", "een-CHWAH-dee", "Book", "Noun"),
        VocabSpec("Amanzi", "ah-MAHN-zee", "Water", "Noun"),
        VocabSpec("Umngane", "oom-NGAH-neh", "Friend", "Noun"),
        VocabSpec("Funda", "FOON-dah", "To learn", "Verb")
    )),
    compactCourse("xh", "Xhosa", "isiXhosa", "x", "Expressive click-consonant language of South Africa", "en-ZA", listOf(
        VocabSpec("Molo", "MOH-loh", "Hello", "Greeting"),
        VocabSpec("Enkosi", "en-KOH-see", "Thank you"),
        VocabSpec("Incwadi", "een-CHWAH-dee", "Book", "Noun"),
        VocabSpec("Amanzi", "ah-MAHN-zee", "Water", "Noun"),
        VocabSpec("Umhlobo", "oom-HLOH-boh", "Friend", "Noun"),
        VocabSpec("Funda", "FOON-dah", "To study", "Verb")
    )),
    compactCourse("am", "Amharic", "አማርኛ", "አ", "Historic Ge'ez script language of Ethiopia", "am-ET", listOf(
        VocabSpec("ሰላም", "Selam", "Hello / Peace", "Greeting"),
        VocabSpec("አመሰግናለሁ", "Ameseginalehu", "Thank you"),
        VocabSpec("መጽሐፍ", "Metsihaf", "Book", "Noun"),
        VocabSpec("ውሃ", "Wuha", "Water", "Noun"),
        VocabSpec("ጓደኛ", "Gwadenya", "Friend", "Noun"),
        VocabSpec("መማር", "Memar", "To learn", "Verb")
    )),
    compactCourse("so", "Somali", "Soomaali", "q", "Poetic Cushitic language of the Horn of Africa", "so-SO", listOf(
        VocabSpec("Salaam", "sah-LAAM", "Hello", "Greeting"),
        VocabSpec("Mahadsanid", "mah-had-SAH-nid", "Thank you"),
        VocabSpec("Buug", "boog", "Book", "Noun"),
        VocabSpec("Biyo", "BEE-yoh", "Water", "Noun"),
        VocabSpec("Saaxiib", "SAH-kheeb", "Friend", "Noun"),
        VocabSpec("Barasho", "bah-RAH-sho", "Learning", "Noun")
    )),
    compactCourse("af", "Afrikaans", "Afrikaans", "ë", "Crisp Germanic sister language in southern Africa", "af-ZA", listOf(
        VocabSpec("Hallo", "HAH-lo", "Hello", "Greeting"),
        VocabSpec("Dankie", "DAHN-kee", "Thank you"),
        VocabSpec("Boek", "book", "Book", "Noun"),
        VocabSpec("Water", "VAH-ter", "Water", "Noun"),
        VocabSpec("Vriend", "freent", "Friend", "Noun"),
        VocabSpec("Leer", "lehr", "To learn", "Verb")
    )),
    compactCourse("sn", "Shona", "chiShona", "v", "Widely spoken melodic tongue of Zimbabwe", "en-ZW", listOf(
        VocabSpec("Mhoro", "MHO-roh", "Hello", "Greeting"),
        VocabSpec("Tatenda", "tah-TEHN-dah", "Thank you"),
        VocabSpec("Bhuku", "BHOO-koo", "Book", "Noun"),
        VocabSpec("Mvura", "m-VOO-rah", "Water", "Noun"),
        VocabSpec("Shamwari", "shahm-WAH-ree", "Friend", "Noun"),
        VocabSpec("Dzidza", "DZEE-dzah", "To learn", "Verb")
    )),
    compactCourse("mg", "Malagasy", "Malagasy", "g", "Austronesian island language of Madagascar", "mg-MG", listOf(
        VocabSpec("Salama", "sah-LAH-mah", "Hello", "Greeting"),
        VocabSpec("Misaotra", "mee-SOW-trah", "Thank you"),
        VocabSpec("Boky", "BOO-kee", "Book", "Noun"),
        VocabSpec("Rano", "RAH-noo", "Water", "Noun"),
        VocabSpec("Namana", "NAH-mah-nah", "Friend", "Noun"),
        VocabSpec("Mianatra", "mee-AH-nah-trah", "To learn", "Verb")
    )),
    compactCourse("rw", "Kinyarwanda", "Kinyarwanda", "k", "Warm uniting language of Rwanda", "rw-RW", listOf(
        VocabSpec("Muraho", "moo-RAH-ho", "Hello", "Greeting"),
        VocabSpec("Murakoze", "moo-rah-KOH-zeh", "Thank you"),
        VocabSpec("Igitabo", "ee-gee-TAH-boh", "Book", "Noun"),
        VocabSpec("Amazi", "ah-MAH-zee", "Water", "Noun"),
        VocabSpec("Inshuti", "een-SHOO-tee", "Friend", "Noun"),
        VocabSpec("Kwiga", "KWEE-gah", "To learn", "Verb")
    )),
    compactCourse("wo", "Wolof", "Wolof", "ë", "Friendly cultural language of Senegal", "fr-SN", listOf(
        VocabSpec("Nanga def", "NAHN-gah def", "Hello / How are you", "Greeting"),
        VocabSpec("Jërëjëf", "jeh-reh-JEHF", "Thank you"),
        VocabSpec("Téere", "TEH-reh", "Book", "Noun"),
        VocabSpec("Ndox", "ndokh", "Water", "Noun"),
        VocabSpec("Xarit", "KHAH-reet", "Friend", "Noun"),
        VocabSpec("Jang", "jahng", "To learn", "Verb")
    )),
    compactCourse("ny", "Chichewa", "Chichewa", "c", "Warm everyday language of Malawi", "en-MW", listOf(
        VocabSpec("Moni", "MOH-nee", "Hello", "Greeting"),
        VocabSpec("Zikomo", "zee-KOH-moh", "Thank you"),
        VocabSpec("Buku", "BOO-koo", "Book", "Noun"),
        VocabSpec("Madzi", "MAH-dzee", "Water", "Noun"),
        VocabSpec("Mnzanga", "m-NZAH-ngah", "Friend", "Noun"),
        VocabSpec("Phunzira", "phoon-ZEE-rah", "To learn", "Verb")
    )),
    compactCourse("om", "Oromo", "Afaan Oromoo", "q", "Major Cushitic language across Ethiopia & Kenya", "en-ET", listOf(
        VocabSpec("Akkam", "AHK-kahm", "Hello", "Greeting"),
        VocabSpec("Galatoomi", "gah-lah-TOH-mee", "Thank you"),
        VocabSpec("Kitaaba", "kee-TAH-bah", "Book", "Noun"),
        VocabSpec("Bishaan", "bee-SHAAN", "Water", "Noun"),
        VocabSpec("Hiriyaa", "hee-REE-yah", "Friend", "Noun"),
        VocabSpec("Barachuu", "bah-RAH-choo", "To learn", "Verb")
    )),
    compactCourse("ti", "Tigrinya", "ትግርኛ", "ት", "Semitic Ge'ez script tongue of Eritrea & Tigray", "am-ET", listOf(
        VocabSpec("ሰላም", "Selam", "Hello / Peace", "Greeting"),
        VocabSpec("የቐንየለይ", "Yekenyelay", "Thank you"),
        VocabSpec("መጽሓፍ", "Metsihaf", "Book", "Noun"),
        VocabSpec("ማይ", "May", "Water", "Noun"),
        VocabSpec("ዓርኪ", "Arki", "Friend", "Noun"),
        VocabSpec("ምምሃር", "Mimhar", "Learning", "Noun")
    )),

    // ===== AMERICAS, PACIFIC & MORE EUROPE (8) =====
    compactCourse("qu", "Quechua", "Runasimi", "q", "Living heritage language of the Andes", "es-PE", listOf(
        VocabSpec("Rimaykullayki", "ree-my-koo-LYE-kee", "Hello", "Greeting"),
        VocabSpec("Añay", "AH-nyai", "Thank you"),
        VocabSpec("Qillqa", "KEEL-kah", "Book / Writing", "Noun"),
        VocabSpec("Yaku", "YAH-koo", "Water", "Noun"),
        VocabSpec("Masi", "MAH-see", "Friend", "Noun"),
        VocabSpec("Yachay", "YAH-chye", "To learn / Knowledge", "Verb")
    )),
    compactCourse("gn", "Guarani", "Avañe'ẽ", "ỹ", "Co-official Indigenous language of Paraguay", "es-PY", listOf(
        VocabSpec("Mba'éichapa", "m-bah-EH-ee-shah-pah", "Hello", "Greeting"),
        VocabSpec("Aguyje", "ah-gwee-ZHEH", "Thank you"),
        VocabSpec("Aranduka", "ah-rahn-DOO-kah", "Book", "Noun"),
        VocabSpec("Y", "ee", "Water", "Noun"),
        VocabSpec("Angirũ", "ahn-gee-ROO", "Friend", "Noun"),
        VocabSpec("Ñemoarandu", "nyeh-moh-ah-rahn-DOO", "Learning", "Noun")
    )),
    compactCourse("ht", "Haitian Creole", "Kreyòl", "ò", "Expressive everyday language of Haiti", "fr-HT", listOf(
        VocabSpec("Bonjou", "bohn-ZHOO", "Hello", "Greeting"),
        VocabSpec("Mèsi", "MEH-see", "Thank you"),
        VocabSpec("Liv", "leev", "Book", "Noun"),
        VocabSpec("Dlo", "dloh", "Water", "Noun"),
        VocabSpec("Zanmi", "zahn-MEE", "Friend", "Noun"),
        VocabSpec("Aprann", "ah-PRAHN", "To learn", "Verb")
    )),
    compactCourse("mi", "Maori", "Te Reo Māori", "ā", "Vibrant Polynesian language of Aotearoa", "en-NZ", listOf(
        VocabSpec("Kia ora", "KEE-ah OH-rah", "Hello / Be well", "Greeting"),
        VocabSpec("Ngā mihi", "ngah MEE-hee", "Thank you"),
        VocabSpec("Pukapuka", "POO-kah-poo-kah", "Book", "Noun"),
        VocabSpec("Wai", "why", "Water", "Noun"),
        VocabSpec("Hoa", "HOH-ah", "Friend", "Noun"),
        VocabSpec("Ako", "AH-koh", "To learn / teach", "Verb")
    )),
    compactCourse("sm", "Samoan", "Gagana Sāmoa", "ā", "Graceful Polynesian tongue of Samoa", "en-US", listOf(
        VocabSpec("Talofa", "tah-LOH-fah", "Hello", "Greeting"),
        VocabSpec("Fa'afetai", "fah-ah-feh-TIE", "Thank you"),
        VocabSpec("Tusi", "TOO-see", "Book", "Noun"),
        VocabSpec("Vai", "vye", "Water", "Noun"),
        VocabSpec("Uō", "oo-OH", "Friend", "Noun"),
        VocabSpec("A'oa'o", "ah-oh-AH-oh", "To learn", "Verb")
    )),
    compactCourse("haw", "Hawaiian", "ʻŌlelo Hawaiʻi", "ō", "Musical Pacific language of aloha", "en-US", listOf(
        VocabSpec("Aloha", "ah-LOH-hah", "Hello / Love", "Greeting"),
        VocabSpec("Mahalo", "mah-HAH-loh", "Thank you"),
        VocabSpec("Puke", "POO-keh", "Book", "Noun"),
        VocabSpec("Wai", "vye", "Water", "Noun"),
        VocabSpec("Hoaloha", "ho-ah-LOH-hah", "Friend", "Noun"),
        VocabSpec("Aʻo", "AH-oh", "To learn", "Verb")
    )),
    compactCourse("mt", "Maltese", "Malti", "ħ", "Unique Semitic language in Latin script", "mt-MT", listOf(
        VocabSpec("Bonġu", "BOHN-joo", "Hello", "Greeting"),
        VocabSpec("Grazzi", "GRAHT-tsee", "Thank you"),
        VocabSpec("Ktieb", "kteeb", "Book", "Noun"),
        VocabSpec("Ilma", "EEL-mah", "Water", "Noun"),
        VocabSpec("Ħabib", "hah-BEEB", "Friend", "Noun"),
        VocabSpec("Titgħallem", "teet-AH-lem", "To learn", "Verb")
    )),
    compactCourse("lb", "Luxembourgish", "Lëtzebuergesch", "ë", "Charming Moselle Franconian tongue", "lb-LU", listOf(
        VocabSpec("Moien", "MOY-en", "Hello", "Greeting"),
        VocabSpec("Merci", "MEHR-see", "Thank you"),
        VocabSpec("Buch", "bookh", "Book", "Noun"),
        VocabSpec("Waasser", "VAH-ser", "Water", "Noun"),
        VocabSpec("Frënd", "fruhnt", "Friend", "Noun"),
        VocabSpec("Léieren", "LAY-eh-ren", "To learn", "Verb")
    ))
)
