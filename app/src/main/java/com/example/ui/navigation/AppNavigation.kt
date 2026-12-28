package com.example.ui.navigation

import com.example.data.model.QuizTopic

enum class BottomTab(val route: String, val labelBn: String) {
    HOME("home", "হোম"),
    LEARN("learn", "শেখো"),
    QUIZ("quiz", "কুইজ"),
    ISLAMIC("islamic", "দোয়া"),
    PROFILE("profile", "প্রোফাইল")
}

enum class RetroGame(
    val id: String,
    val titleBn: String,
    val titleEn: String,
    val subtitleBn: String,
    val emoji: String
) {
    DINO("dino", "ডাইনো রান", "Dino Runner", "ক্রোম অফলাইন রানিং গেম — লাফিয়ে কাঁটাগাছ পেরিয়ে যাও!", "🦖"),
    SNAKE("snake", "ক্লাসিক স্নেক", "Nokia Snake", "নোকিয়া স্টাইল স্নেক — আপেল খেয়ে লম্বা হও!", "🐍"),
    BREAKOUT("breakout", "ব্রিক ব্রেকার", "Brick Breaker", "প্যাডেল ঘুরিয়ে বল দিয়ে সব রঙিন ইট ভাঙো!", "🧱"),
    FLAPPY("flappy", "ফ্ল্যাপি স্টার", "Flappy Star", "ট্যাপ করে উড়ে চলো অসীম পাইপের ফাঁকে!", "🐤"),
    GAME_2048("g2048", "ম্যাজিক ২০৪৮", "Classic 2048", "সুয়াইপ করে একসাথে মিলিয়ে বড় সংখ্যা বানাও!", "🔢")
}

sealed interface AppScreen {
    data object Splash : AppScreen
    data class MainTabs(val selectedTab: BottomTab = BottomTab.HOME) : AppScreen
    data object BanglaAlphabet : AppScreen
    data object EnglishAlphabet : AppScreen
    data object ArabicAlphabet : AppScreen
    data object MathWorld : AppScreen
    data object GeneralKnowledge : AppScreen
    data object PictureToName : AppScreen
    data object SpellingGame : AppScreen
    data object WordMeanings : AppScreen
    data class QuizPlay(val topic: QuizTopic) : AppScreen
    data object IslamicDuas : AppScreen
    data object IslamicAdab : AppScreen
    data object ParentsDashboard : AppScreen
    data object ParentChecklist : AppScreen
    data object ParentsGamesHub : AppScreen
    data class RetroGamePlay(val game: RetroGame) : AppScreen
}
