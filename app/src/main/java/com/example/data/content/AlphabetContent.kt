package com.example.data.content

import com.example.data.model.ArabicLetter
import com.example.data.model.BanglaLetter
import com.example.data.model.EnglishLetter

object AlphabetContent {

    val banglaVowels: List<BanglaLetter> = listOf(
        BanglaLetter("bn_o", "অ", true, "অজগর", "Python", "🐍", "অ-তে অজগর আসছে তেড়ে।", "অ"),
        BanglaLetter("bn_aa", "আ", true, "আম", "Mango", "🥭", "আ-তে আমটি আমি খাব পেড়ে।", "আ"),
        BanglaLetter("bn_i", "ই", true, "ইঁদুর", "Mouse", "🐭", "ই-তে ইঁদুর ছানা ভয়ে মরে।", "হ্রস্ব ই"),
        BanglaLetter("bn_ii", "ঈ", true, "ঈগল", "Eagle", "🦅", "ঈ-তে ঈগল পাখি উড়ে চলে।", "দীর্ঘ ঈ"),
        BanglaLetter("bn_u", "উ", true, "উট", "Camel", "🐪", "উ-তে উট চলেছে মুখটি তুলে।", "হ্রস্ব উ"),
        BanglaLetter("bn_uu", "ঊ", true, "ঊষা", "Dawn", "🌅", "ঊ-তে ঊষা হাসে পূব আকাশে।", "দীর্ঘ ঊ"),
        BanglaLetter("bn_ri", "ঋ", true, "ঋষি", "Sage", "🧘", "ঋ-তে ঋষি মশাই বসেন ধ্যানে।", "ঋ"),
        BanglaLetter("bn_e", "এ", true, "একতারা", "Ektara", "🎶", "এ-তে একতারাটি বাজে বেশ।", "এ"),
        BanglaLetter("bn_oi", "ঐ", true, "ঐরাবত", "Elephant", "🐘", "ঐ-তে ঐরাবত আসছে বেশ।", "ঐ"),
        BanglaLetter("bn_oo", "ও", true, "ওলকপি", "Turnip", "🥬", "ও-তে ওলকপি খেতে মজা।", "ও"),
        BanglaLetter("bn_ou", "ঔ", true, "ঔষধ", "Medicine", "💊", "ঔ-তে ঔষধ খেলে অসুখ সারে।", "ঔ")
    )

    val banglaConsonants: List<BanglaLetter> = listOf(
        BanglaLetter("bn_ko", "ক", false, "কলা", "Banana", "🍌", "ক-তে কলা খেতে ভারি মজা।", "ক"),
        BanglaLetter("bn_kho", "খ", false, "খরগোশ", "Rabbit", "🐇", "খ-তে খরগোশ লাফিয়ে চলে।", "খ"),
        BanglaLetter("bn_go", "গ", false, "গরু", "Cow", "🐄", "গ-তে গরু আমাদের দুধ দেয়।", "গ"),
        BanglaLetter("bn_gho", "ঘ", false, "ঘোড়া", "Horse", "🐴", "ঘ-তে ঘোড়া দৌড়ে যায়।", "ঘ"),
        BanglaLetter("bn_umo", "ঙ", false, "ব্যাঙ", "Frog", "🐸", "ঙ-তে ব্যাঙ ডাকে ঘ্যাঙর ঘ্যাঙ।", "ঙ"),
        BanglaLetter("bn_co", "চ", false, "চাঁদ", "Moon", "🌙", "চ-তে চাঁদ উঠেছে আকাশে।", "চ"),
        BanglaLetter("bn_cho", "ছ", false, "ছাতা", "Umbrella", "☂️", "ছ-তে ছাতা ধরো বৃষ্টি এলে।", "ছ"),
        BanglaLetter("bn_jo", "জ", false, "জাহাজ", "Ship", "🚢", "জ-তে জাহাজ ভাসে নীল সাগরে।", "জ"),
        BanglaLetter("bn_jho", "ঝ", false, "ঝিনুক", "Shell", "🐚", "ঝ-তে ঝিনুকের ভেতর মুক্তা।", "ঝ"),
        BanglaLetter("bn_iyo", "ঞ", false, "মিঞা", "Cat sound", "🐱", "ঞ-তে মিঞা ডাকে বিড়ালছানা।", "ঞ"),
        BanglaLetter("bn_to", "ট", false, "টমেটো", "Tomato", "🍅", "ট-তে টমেটো লাল টুকটুকে।", "ট"),
        BanglaLetter("bn_tho", "ঠ", false, "ঠোঁট", "Lips", "😊", "ঠ-তে ঠোঁটে থাকে মিষ্টি হাসি।", "ঠ"),
        BanglaLetter("bn_do", "ড", false, "ডিম", "Egg", "🥚", "ড-তে ডিমে আছে অনেক পুষ্টি।", "ড"),
        BanglaLetter("bn_dho", "ঢ", false, "ঢোল", "Drum", "🥁", "ঢ-তে ঢোল বাজে ঢুম ঢুম।", "ঢ"),
        BanglaLetter("bn_nno", "ণ", false, "হরিণ", "Deer", "🦌", "ণ-তে হরিণ ছোটে বনের মাঝে।", "মূর্ধন্য ণ"),
        BanglaLetter("bn_tto", "ত", false, "তারা", "Star", "⭐", "ত-তে তারা ঝিকিমিকি করে।", "ত"),
        BanglaLetter("bn_ttho", "থ", false, "থালা", "Plate", "🍽️", "থ-তে থালায় সাজাই খাবার।", "থ"),
        BanglaLetter("bn_ddo", "দ", false, "দোয়া", "Prayer", "🤲", "দ-তে দোয়া পড়ি প্রতিদিন।", "দ"),
        BanglaLetter("bn_ddho", "ধ", false, "ধান", "Paddy", "🌾", "ধ-তে ধান থেকে হয় ভাত।", "ধ"),
        BanglaLetter("bn_no", "ন", false, "নৌকা", "Boat", "⛵", "ন-তে নৌকা চলে নদীতে।", "ন"),
        BanglaLetter("bn_po", "প", false, "পাখি", "Bird", "🐦", "প-তে পাখি ডাকে কিচিরমিচির।", "প"),
        BanglaLetter("bn_pho", "ফ", false, "ফুল", "Flower", "🌸", "ফ-তে ফুল ফুটেছে বাগানে।", "ফ"),
        BanglaLetter("bn_bo", "ব", false, "বই", "Book", "📚", "ব-তে বই পড়ি আনন্দে।", "ব"),
        BanglaLetter("bn_bho", "ভ", false, "ভালুক", "Bear", "🐻", "ভ-তে ভালুক ভালোবাসে মধু।", "ভ"),
        BanglaLetter("bn_mo", "ম", false, "মাছ", "Fish", "🐟", "ম-তে মাছ সাঁতরে বেড়ায় জলে।", "ম"),
        BanglaLetter("bn_yo", "য", false, "যানবাহন", "Vehicle", "🚌", "য-তে যানবাহন চলে রাস্তায়।", "য"),
        BanglaLetter("bn_ro", "র", false, "রংধনু", "Rainbow", "🌈", "র-তে রংধনুতে সাতটি রঙ।", "র"),
        BanglaLetter("bn_lo", "ল", false, "লেবু", "Lemon", "🍋", "ল-তে লেবু ভারি টক মিষ্টি।", "ল"),
        BanglaLetter("bn_sh", "শ", false, "শাপলা", "Water Lily", "🪷", "শ-তে শাপলা আমাদের জাতীয় ফুল।", "তালব্য শ"),
        BanglaLetter("bn_ss", "ষ", false, "ষাঁড়", "Bull", "🐂", "ষ-তে ষাঁড় মাঠে চরে।", "মূর্ধন্য ষ"),
        BanglaLetter("bn_s", "স", false, "সূর্য", "Sun", "☀️", "স-তে সূর্য ওঠে পূর্ব দিকে।", "দন্ত্য স"),
        BanglaLetter("bn_h", "হ", false, "হাতি", "Elephant", "🐘", "হ-তে হাতি চলে হেলেদুলে।", "হ"),
        BanglaLetter("bn_rro", "ড়", false, "ঘড়ি", "Clock", "⏰", "ড়-তে ঘড়ি বলে টিক টিক।", "ড-এ শূন্য ড়"),
        BanglaLetter("bn_rrho", "ঢ়", false, "আষাঢ়", "Rainy month", "🌧️", "ঢ়-তে আষাঢ় মাসে নামে বৃষ্টি।", "ঢ-এ শূন্য ঢ়"),
        BanglaLetter("bn_yoo", "য়", false, "ময়ূর", "Peacock", "🦚", "য়-তে ময়ূর নাচে পেখম মেলে।", "অন্তস্থ য়"),
        BanglaLetter("bn_kt", "ৎ", false, "মৎস্য", "Fish", "🐠", "ৎ-তে মৎস্য মানেই মাছ।", "খণ্ড ত"),
        BanglaLetter("bn_ong", "ং", false, "চিংড়ি", "Shrimp", "🦐", "ং-তে চিংড়ি দারুণ সুস্বাদু।", "অনুস্বার"),
        BanglaLetter("bn_vis", "ঃ", false, "দুঃখ", "Kind heart", "💛", "ঃ-তে সবার প্রতি দয়ালু হও।", "বিসর্গ"),
        BanglaLetter("bn_chandra", "ঁ", false, "চাঁদ", "Moon", "🌙", "ঁ-তে চাঁদের আলো মিষ্টি।", "চন্দ্রবিন্দু")
    )

    val allBanglaLetters: List<BanglaLetter> = banglaVowels + banglaConsonants

    val englishLetters: List<EnglishLetter> = listOf(
        EnglishLetter("en_a", "A", "a", "Apple", "আপেল", "🍎", "এ - অ্যাপল"),
        EnglishLetter("en_b", "B", "b", "Ball", "বল", "⚽", "বি - বল"),
        EnglishLetter("en_c", "C", "c", "Cat", "বিড়াল", "🐱", "সি - ক্যাট"),
        EnglishLetter("en_d", "D", "d", "Duck", "হাঁস", "🦆", "ডি - ডাক"),
        EnglishLetter("en_e", "E", "e", "Elephant", "হাতি", "🐘", "ই - এলিফ্যান্ট"),
        EnglishLetter("en_f", "F", "f", "Fish", "মাছ", "🐟", "এফ - ফিশ"),
        EnglishLetter("en_g", "G", "g", "Grapes", "আঙুর", "🍇", "জি - গ্রেপস"),
        EnglishLetter("en_h", "H", "h", "House", "বাড়ি", "🏠", "এইচ - হাউস"),
        EnglishLetter("en_i", "I", "i", "Ice Cream", "আইসক্রিম", "🍦", "আই - আইসক্রিম"),
        EnglishLetter("en_j", "J", "j", "Juice", "ফলের রস", "🧃", "জে - জুস"),
        EnglishLetter("en_k", "K", "k", "Kite", "ঘুড়ি", "🪁", "কে - কাইট"),
        EnglishLetter("en_l", "L", "l", "Lion", "সিংহ", "🦁", "এল - লায়ন"),
        EnglishLetter("en_m", "M", "m", "Mango", "আম", "🥭", "এম - ম্যাঙ্গো"),
        EnglishLetter("en_n", "N", "n", "Nest", "পাখির বাসা", "🪺", "এন - নেস্ট"),
        EnglishLetter("en_o", "O", "o", "Orange", "কমলা", "🍊", "ও - অরেঞ্জ"),
        EnglishLetter("en_p", "P", "p", "Parrot", "টিয়া পাখি", "🦜", "পি - প্যারট"),
        EnglishLetter("en_q", "Q", "q", "Quran", "কুরআন মাজীদ", "📖", "কিউ - কুরআন"),
        EnglishLetter("en_r", "R", "r", "Rainbow", "রংধনু", "🌈", "আর - রেইনবো"),
        EnglishLetter("en_s", "S", "s", "Sun", "সূর্য", "☀️", "এস - সান"),
        EnglishLetter("en_t", "T", "t", "Tiger", "বাঘ", "🐯", "টি - টাইগার"),
        EnglishLetter("en_u", "U", "u", "Umbrella", "ছাতা", "☂️", "ইউ - আমব্রেলা"),
        EnglishLetter("en_v", "V", "v", "Van", "ভ্যান গাড়ি", "🚐", "ভি - ভ্যান"),
        EnglishLetter("en_w", "W", "w", "Watermelon", "তরমুজ", "🍉", "ডব্লিউ - ওয়াটারমেলন"),
        EnglishLetter("en_x", "X", "x", "Xylophone", "জাইলোফোন", "🎵", "এক্স - জাইলোফোন"),
        EnglishLetter("en_y", "Y", "y", "Yo-yo", "ইয়ো-ইয়ো", "🪀", "ওয়াই - ইয়ো ইয়ো"),
        EnglishLetter("en_z", "Z", "z", "Zebra", "জেব্রা", "🦓", "জেড - জেব্রা")
    )

    val arabicLetters: List<ArabicLetter> = listOf(
        ArabicLetter("ar_1", "ا", "আলিফ", "Alif", "أَسَد (আসাদ)", "সিংহ", "🦁"),
        ArabicLetter("ar_2", "ب", "বা", "Ba", "بَيْت (বাইত)", "বাড়ি", "🏠"),
        ArabicLetter("ar_3", "ت", "তা", "Ta", "تُفَّاح (তুফফাহ)", "আপেল", "🍎"),
        ArabicLetter("ar_4", "ث", "সা", "Tha", "ثَوْب (সাওব)", "পোশাক", "👕"),
        ArabicLetter("ar_5", "ج", "জীম", "Jeem", "جَمَل (জামাল)", "উট", "🐪"),
        ArabicLetter("ar_6", "ح", "হা", "Ha", "حَلِيب (হালীব)", "দুধ", "🥛"),
        ArabicLetter("ar_7", "خ", "খা", "Kha", "خُبْز (খুবয)", "রুটি", "🍞"),
        ArabicLetter("ar_8", "د", "দাল", "Dal", "دِيك (দীক)", "মোরগ", "🐓"),
        ArabicLetter("ar_9", "ذ", "যাল", "Dhal", "ذَهَب (যাহাব)", "সোনা", "✨"),
        ArabicLetter("ar_10", "ر", "রা", "Ra", "رُمَّان (রুম্মান)", "ডালিম", "🍎"),
        ArabicLetter("ar_11", "ز", "যা", "Zay", "زَهْرَة (যাহরাহ)", "ফুল", "🌸"),
        ArabicLetter("ar_12", "س", "সীন", "Seen", "سَمَك (সামাক)", "মাছ", "🐟"),
        ArabicLetter("ar_13", "ش", "শীন", "Sheen", "شَمْس (শামস)", "সূর্য", "☀️"),
        ArabicLetter("ar_14", "ص", "ছোয়াদ", "Sad", "صَبَاح (সাবাহ)", "সকাল", "🌅"),
        ArabicLetter("ar_15", "ض", "দোয়াদ", "Dad", "ضَوْء (দও)", "আলো", "💡"),
        ArabicLetter("ar_16", "ط", "তোয়া", "Ta (emphatic)", "طَائِر (ত্বায়ির)", "পাখি", "🐦"),
        ArabicLetter("ar_17", "ظ", "যোয়া", "Za", "ظِلّ (যিল্ল)", "ছায়া", "🌳"),
        ArabicLetter("ar_18", "ع", "আইন", "Ayn", "عَسَل (আসাল)", "মধু", "🍯"),
        ArabicLetter("ar_19", "غ", "গাইন", "Ghayn", "غَزَال (গাযাল)", "হরিণ", "🦌"),
        ArabicLetter("ar_20", "ف", "ফা", "Fa", "فِيل (ফীল)", "হাতি", "🐘"),
        ArabicLetter("ar_21", "ق", "ক্বাফ", "Qaf", "قَمَر (ক্বামার)", "চাঁদ", "🌙"),
        ArabicLetter("ar_22", "ك", "কাফ", "Kaf", "كِتَاب (কিতাব)", "বই", "📖"),
        ArabicLetter("ar_23", "ل", "লাম", "Lam", "لَيْمُون (লাইমুন)", "লেবু", "🍋"),
        ArabicLetter("ar_24", "م", "মীম", "Meem", "مَسْجِد (মাসজিদ)", "মসজিদ", "🕌"),
        ArabicLetter("ar_25", "ن", "নূন", "Noon", "نَجْم (নাজম)", "তারা", "⭐"),
        ArabicLetter("ar_26", "و", "ওয়াও", "Waw", "وَرْد (ওয়ারদ)", "গোলাপ", "🌹"),
        ArabicLetter("ar_27", "ه", "হা (গোল)", "Ha (soft)", "هِلَال (হিলাল)", "নতুন চাঁদ", "🌙"),
        ArabicLetter("ar_28", "ء", "হামযাহ", "Hamza", "إِيمَان (ঈমান)", "বিশ্বাস", "💚"),
        ArabicLetter("ar_29", "ي", "ইয়া", "Ya", "يَد (ইয়াদ)", "হাত", "✋")
    )
}
