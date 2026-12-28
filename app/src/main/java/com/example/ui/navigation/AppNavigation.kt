package com.example.ui.navigation

import com.example.data.model.QuizTopic

enum class BottomTab(val route: String, val labelBn: String) {
    HOME("home", "হোম"),
    LEARN("learn", "শেখো"),
    QUIZ("quiz", "কুইজ"),
    ISLAMIC("islamic", "দোয়া"),
    PROFILE("profile", "প্রোফাইল")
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
}
