package com.example.data.model

import androidx.compose.ui.graphics.Color

data class BanglaLetter(
    val id: String,
    val letter: String,
    val isVowel: Boolean,
    val word: String,
    val wordEn: String,
    val emoji: String,
    val sentence: String,
    val pronunciationHint: String
)

data class EnglishLetter(
    val id: String,
    val upper: String,
    val lower: String,
    val word: String,
    val meaningBn: String,
    val emoji: String,
    val phoneticBn: String
)

data class ArabicLetter(
    val id: String,
    val letter: String,
    val nameBn: String,
    val nameEn: String,
    val exampleWord: String,
    val exampleMeaningBn: String,
    val emoji: String
)

data class MathNumberItem(
    val number: Int,
    val banglaDigit: String,
    val wordBn: String,
    val wordEn: String,
    val emoji: String
)

data class ShapeOrColorItem(
    val id: String,
    val nameBn: String,
    val nameEn: String,
    val emoji: String,
    val color: Color,
    val descriptionBn: String,
    val isColor: Boolean
)

data class GeneralKnowledgeItem(
    val id: String,
    val category: String,
    val titleBn: String,
    val titleEn: String,
    val emoji: String,
    val factBn: String
)

data class PictureCardItem(
    val id: String,
    val category: String,
    val nameBn: String,
    val nameEn: String,
    val emoji: String,
    val colorHex: Long
)

data class SpellingWordItem(
    val id: String,
    val word: String,
    val tiles: List<String>, // Grapheme-safe clusters for Bangla & letters for English
    val hintBn: String,
    val meaningEn: String,
    val emoji: String,
    val isBangla: Boolean
)

data class WordMeaningItem(
    val id: String,
    val wordEn: String,
    val wordBn: String,
    val pronunciationBn: String,
    val category: String,
    val exampleEn: String,
    val exampleBn: String,
    val emoji: String
)

data class DuaItem(
    val id: String,
    val titleBn: String,
    val arabic: String,
    val pronunciationBn: String,
    val meaningBn: String,
    val meaningEn: String,
    val emoji: String,
    val whenToReadBn: String
)

data class AdabItem(
    val id: String,
    val titleBn: String,
    val titleEn: String,
    val ruleBn: String,
    val storyTipBn: String,
    val emoji: String,
    val badgeBn: String
)

enum class QuizTopic(val id: String, val labelBn: String, val labelEn: String, val emoji: String) {
    MIX("mix", "মজার মিক্স কুইজ", "Fun Mix Quiz", "🎲"),
    BANGLA("bangla", "বাংলা বর্ণমালা", "Bangla Letters", "অ"),
    ENGLISH("english", "ইংরেজি A-Z", "English Letters", "🅰️"),
    MATH("math", "গণিত ও সংখ্যা", "Math Fun", "🔢"),
    ARABIC("arabic", "আরবি হরফ", "Arabic Haruf", "🕌"),
    PICTURE("picture", "ছবি দেখে নাম", "Picture Name", "🖼️"),
    MEANING("meaning", "শব্দের অর্থ", "Word Meaning", "📖"),
    ISLAMIC("islamic", "দোয়া ও আদব", "Dua & Adab", "🌙")
}

data class QuizQuestion(
    val promptBn: String,
    val visualBig: String,
    val options: List<String>,
    val correctIndex: Int,
    val speechText: String,
    val topic: QuizTopic,
    val isArabicVisual: Boolean = false
)

data class DailyRoutineTask(
    val id: String,
    val timeLabelBn: String,
    val titleBn: String,
    val subtitleBn: String,
    val emoji: String,
    val starReward: Int,
    val linkedRoute: String? = null
)

data class AgeInfo(
    val years: Int,
    val months: Int,
    val days: Int,
    val totalDays: Long,
    val isBirthdayToday: Boolean,
    val daysUntilNextBirthday: Int,
    val stageTitleBn: String,
    val greetingBn: String,
    val birthdayMessageBn: String,
    val dailyTipBn: String,
    val dateKey: String,
    val formattedBanglaAge: String
)
