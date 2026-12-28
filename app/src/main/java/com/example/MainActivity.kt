package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoStories
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Mosque
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Quiz
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Mosque
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.components.ConfettiCelebrationOverlay
import com.example.ui.navigation.AppScreen
import com.example.ui.navigation.BottomTab
import com.example.ui.navigation.RetroGame
import com.example.ui.screens.ArabicAlphabetScreen
import com.example.ui.screens.BanglaAlphabetScreen
import com.example.ui.screens.EnglishAlphabetScreen
import com.example.ui.screens.GeneralKnowledgeScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.IslamicHubScreen
import com.example.ui.screens.LearnHubScreen
import com.example.ui.screens.MathWorldScreen
import com.example.ui.screens.ParentChecklistScreen
import com.example.ui.screens.ParentsDashboardScreen
import com.example.ui.screens.PictureToNameScreen
import com.example.ui.screens.ProfileScreen
import com.example.ui.screens.QuizHubScreen
import com.example.ui.screens.QuizPlayScreen
import com.example.ui.screens.SpellingGameScreen
import com.example.ui.screens.SplashScreen
import com.example.ui.screens.WordMeaningScreen
import com.example.ui.screens.games.BreakoutGameScreen
import com.example.ui.screens.games.DinoRunnerGameScreen
import com.example.ui.screens.games.FlappyStarGameScreen
import com.example.ui.screens.games.Game2048Screen
import com.example.ui.screens.games.ParentsGamesHubScreen
import com.example.ui.screens.games.SnakeGameScreen
import com.example.ui.theme.JunaidMubinTheme
import com.example.ui.theme.MintEmeraldDeep
import com.example.ui.viewmodel.AppViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val vm: AppViewModel = viewModel()
            val isDarkMode by vm.isDarkMode.collectAsStateWithLifecycle()
            val colorTheme by vm.colorTheme.collectAsStateWithLifecycle()
            JunaidMubinTheme(darkTheme = isDarkMode, colorTheme = colorTheme) {
                JunaidMubinApp(vm = vm)
            }
        }
    }
}

@Composable
private fun JunaidMubinApp(vm: AppViewModel = viewModel()) {
    val ageInfo by vm.ageInfo.collectAsStateWithLifecycle()
    val routineTasks by vm.dailyRoutine.collectAsStateWithLifecycle()
    val completedRoutineIds by vm.completedRoutineIdsToday.collectAsStateWithLifecycle()
    val totalStars by vm.totalStars.collectAsStateWithLifecycle()
    val learnedKeys by vm.learnedItemKeys.collectAsStateWithLifecycle()
    val parentsStats by vm.parentsStats.collectAsStateWithLifecycle()
    val isMuted by vm.isMuted.collectAsStateWithLifecycle()
    val isDarkMode by vm.isDarkMode.collectAsStateWithLifecycle()
    val colorTheme by vm.colorTheme.collectAsStateWithLifecycle()
    val confettiKey by vm.confettiTrigger.collectAsStateWithLifecycle()
    val toastBanner by vm.toastBanner.collectAsStateWithLifecycle()
    val checklistItems by vm.checklistItems.collectAsStateWithLifecycle()
    val checklistCheckedIds by vm.checklistCheckedIdsToday.collectAsStateWithLifecycle()
    val highScores by vm.highScores.collectAsStateWithLifecycle()

    val backStack = remember { mutableStateListOf<AppScreen>(AppScreen.Splash) }
    var currentTab by remember { mutableStateOf(BottomTab.HOME) }
    val pagerState = rememberPagerState(initialPage = 0, pageCount = { BottomTab.entries.size })
    val coroutineScope = rememberCoroutineScope()
    val currentScreen = backStack.lastOrNull() ?: AppScreen.MainTabs(currentTab)

    LaunchedEffect(pagerState.currentPage) {
        val pageTab = BottomTab.entries.getOrNull(pagerState.currentPage) ?: BottomTab.HOME
        if (currentTab != pageTab) {
            currentTab = pageTab
        }
    }

    fun selectTab(tab: BottomTab) {
        currentTab = tab
        if (backStack.lastOrNull() !is AppScreen.MainTabs) {
            backStack.clear()
            backStack.add(AppScreen.MainTabs(tab))
        }
        coroutineScope.launch {
            pagerState.animateScrollToPage(tab.ordinal)
        }
    }

    fun pushScreen(screen: AppScreen) {
        if (screen is AppScreen.MainTabs) {
            selectTab(screen.selectedTab)
        } else {
            backStack.add(screen)
        }
    }

    fun popBack() {
        if (backStack.size > 1) {
            backStack.removeAt(backStack.lastIndex)
        } else {
            selectTab(BottomTab.HOME)
        }
    }

    // Auto-clear celebratory toast banner
    LaunchedEffect(toastBanner) {
        if (toastBanner != null) {
            delay(2200L)
            vm.clearBanner()
        }
    }

    // Refresh age & daily routine when entering home
    LaunchedEffect(Unit) {
        vm.refreshTodayInfo()
    }

    // Back handling for secondary screens and non-home tabs
    val isSubScreen = currentScreen !is AppScreen.Splash && currentScreen !is AppScreen.MainTabs
    BackHandler(enabled = isSubScreen || (currentScreen is AppScreen.MainTabs && currentTab != BottomTab.HOME)) {
        if (isSubScreen) {
            popBack()
        } else {
            selectTab(BottomTab.HOME)
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        if (currentScreen is AppScreen.Splash) {
            SplashScreen(
                ageInfo = ageInfo,
                onContinue = {
                    backStack.clear()
                    backStack.add(AppScreen.MainTabs(BottomTab.HOME))
                },
                onSpeakWelcome = { vm.voiceManager.speakBangla(it) }
            )
        } else {
            Scaffold(
                containerColor = MaterialTheme.colorScheme.background,
                contentWindowInsets = WindowInsets.safeDrawing,
                bottomBar = {
                    if (currentScreen is AppScreen.MainTabs) {
                        KidsBottomBar(
                            selectedTab = currentTab,
                            onSelectTab = { tab -> selectTab(tab) }
                        )
                    }
                }
            ) { innerPadding ->
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {
                    AnimatedContent(
                        targetState = currentScreen,
                        transitionSpec = {
                            fadeIn(tween(220)) togetherWith fadeOut(tween(160))
                        },
                        label = "screen_transition"
                    ) { screen ->
                        when (screen) {
                            is AppScreen.Splash -> Unit
                            is AppScreen.MainTabs -> {
                                HorizontalPager(
                                    state = pagerState,
                                    beyondViewportPageCount = 1,
                                    modifier = Modifier.fillMaxSize()
                                ) { page ->
                                    when (BottomTab.entries[page]) {
                                        BottomTab.HOME -> HomeScreen(
                                            ageInfo = ageInfo,
                                            routineTasks = routineTasks,
                                            completedRoutineIds = completedRoutineIds,
                                            totalStars = totalStars,
                                            isMuted = isMuted,
                                            onToggleMute = { vm.toggleMute() },
                                            onToggleDarkMode = { vm.toggleDarkMode() },
                                            onSpeak = { vm.voiceManager.speakBangla(it) },
                                            onToggleRoutineTask = { vm.toggleRoutineTask(it) },
                                            onNavigate = { pushScreen(it) }
                                        )
                                        BottomTab.LEARN -> LearnHubScreen(
                                            learnedKeys = learnedKeys,
                                            totalStars = totalStars,
                                            isMuted = isMuted,
                                            onToggleMute = { vm.toggleMute() },
                                            onNavigate = { pushScreen(it) }
                                        )
                                        BottomTab.QUIZ -> QuizHubScreen(
                                            totalStars = totalStars,
                                            isMuted = isMuted,
                                            onToggleMute = { vm.toggleMute() },
                                            onSelectTopic = { pushScreen(AppScreen.QuizPlay(it)) }
                                        )
                                        BottomTab.ISLAMIC -> IslamicHubScreen(
                                            initialTab = 0,
                                            onBack = null,
                                            learnedKeys = learnedKeys,
                                            totalStars = totalStars,
                                            isMuted = isMuted,
                                            onToggleMute = { vm.toggleMute() },
                                            onSpeakAr = { ar, fb -> vm.voiceManager.speakArabic(ar, fb) },
                                            onSpeakBn = { vm.voiceManager.speakBangla(it) },
                                            onMarkLearned = { subj, id, lbl -> vm.markLearned(subj, id, lbl) },
                                            onStartIslamicQuiz = { pushScreen(AppScreen.QuizPlay(it)) }
                                        )
                                        BottomTab.PROFILE -> ProfileScreen(
                                            ageInfo = ageInfo,
                                            totalStars = totalStars,
                                            routineCompleted = completedRoutineIds.size,
                                            routineTotal = routineTasks.size,
                                            checklistDoneCount = checklistItems.count { checklistCheckedIds.contains(it.id) },
                                            checklistTotalCount = checklistItems.size,
                                            isMuted = isMuted,
                                            isDarkMode = isDarkMode,
                                            selectedTheme = colorTheme,
                                            onToggleDarkMode = { vm.toggleDarkMode() },
                                            onSelectTheme = { vm.selectColorTheme(it) },
                                            onToggleMute = { vm.toggleMute() },
                                            onOpenParentsDashboard = { pushScreen(AppScreen.ParentsDashboard) },
                                            onOpenChecklist = { pushScreen(AppScreen.ParentChecklist) },
                                            onOpenGames = { pushScreen(AppScreen.ParentsGamesHub) },
                                            onSpeak = { vm.voiceManager.speakBangla(it) }
                                        )
                                    }
                                }
                            }
                            is AppScreen.BanglaAlphabet -> BanglaAlphabetScreen(
                                learnedKeys = learnedKeys,
                                totalStars = totalStars,
                                isMuted = isMuted,
                                onToggleMute = { vm.toggleMute() },
                                onSpeakBn = { vm.voiceManager.speakBangla(it) },
                                onMarkLearned = { s, id, lbl -> vm.markLearned(s, id, lbl) },
                                onBack = { popBack() }
                            )
                            is AppScreen.EnglishAlphabet -> EnglishAlphabetScreen(
                                learnedKeys = learnedKeys,
                                totalStars = totalStars,
                                isMuted = isMuted,
                                onToggleMute = { vm.toggleMute() },
                                onSpeakEn = { vm.voiceManager.speakEnglish(it) },
                                onMarkLearned = { s, id, lbl -> vm.markLearned(s, id, lbl) },
                                onBack = { popBack() }
                            )
                            is AppScreen.ArabicAlphabet -> ArabicAlphabetScreen(
                                learnedKeys = learnedKeys,
                                totalStars = totalStars,
                                isMuted = isMuted,
                                onToggleMute = { vm.toggleMute() },
                                onSpeakAr = { ar, fb -> vm.voiceManager.speakArabic(ar, fb) },
                                onMarkLearned = { s, id, lbl -> vm.markLearned(s, id, lbl) },
                                onBack = { popBack() }
                            )
                            is AppScreen.MathWorld -> MathWorldScreen(
                                ageYears = ageInfo.years,
                                learnedKeys = learnedKeys,
                                totalStars = totalStars,
                                isMuted = isMuted,
                                onToggleMute = { vm.toggleMute() },
                                onSpeakBn = { vm.voiceManager.speakBangla(it) },
                                onSpeakEn = { vm.voiceManager.speakEnglish(it) },
                                onMarkLearned = { s, id, lbl -> vm.markLearned(s, id, lbl) },
                                onCelebrate = { vm.triggerCelebration(it) },
                                onBack = { popBack() }
                            )
                            is AppScreen.GeneralKnowledge -> GeneralKnowledgeScreen(
                                learnedKeys = learnedKeys,
                                totalStars = totalStars,
                                isMuted = isMuted,
                                onToggleMute = { vm.toggleMute() },
                                onSpeakBn = { vm.voiceManager.speakBangla(it) },
                                onMarkLearned = { s, id, lbl -> vm.markLearned(s, id, lbl) },
                                onBack = { popBack() }
                            )
                            is AppScreen.PictureToName -> PictureToNameScreen(
                                learnedKeys = learnedKeys,
                                totalStars = totalStars,
                                isMuted = isMuted,
                                onToggleMute = { vm.toggleMute() },
                                onSpeakBn = { vm.voiceManager.speakBangla(it) },
                                onMarkLearned = { s, id, lbl -> vm.markLearned(s, id, lbl) },
                                onStartQuiz = { pushScreen(AppScreen.QuizPlay(it)) },
                                onBack = { popBack() }
                            )
                            is AppScreen.SpellingGame -> SpellingGameScreen(
                                totalStars = totalStars,
                                isMuted = isMuted,
                                onToggleMute = { vm.toggleMute() },
                                onSpeakBn = { vm.voiceManager.speakBangla(it) },
                                onSpeakEn = { vm.voiceManager.speakEnglish(it) },
                                onSolved = { vm.rewardSpellingSolved(it) },
                                onOops = { vm.voiceManager.playGentleOopsChime() },
                                onBack = { popBack() }
                            )
                            is AppScreen.WordMeanings -> WordMeaningScreen(
                                learnedKeys = learnedKeys,
                                totalStars = totalStars,
                                isMuted = isMuted,
                                onToggleMute = { vm.toggleMute() },
                                onSpeakBn = { vm.voiceManager.speakBangla(it) },
                                onSpeakEn = { vm.voiceManager.speakEnglish(it) },
                                onMarkLearned = { s, id, lbl -> vm.markLearned(s, id, lbl) },
                                onStartQuiz = { pushScreen(AppScreen.QuizPlay(it)) },
                                onBack = { popBack() }
                            )
                            is AppScreen.QuizPlay -> QuizPlayScreen(
                                topic = screen.topic,
                                childAgeYears = ageInfo.years,
                                totalStars = totalStars,
                                isMuted = isMuted,
                                onToggleMute = { vm.toggleMute() },
                                onSpeakBn = { vm.voiceManager.speakBangla(it) },
                                onOops = { vm.voiceManager.playGentleOopsChime() },
                                onQuizFinished = { topic, sc, tot -> vm.recordQuizFinished(topic, sc, tot) },
                                onBack = { popBack() }
                            )
                            is AppScreen.IslamicDuas -> IslamicHubScreen(
                                initialTab = 0,
                                onBack = { popBack() },
                                learnedKeys = learnedKeys,
                                totalStars = totalStars,
                                isMuted = isMuted,
                                onToggleMute = { vm.toggleMute() },
                                onSpeakAr = { ar, fb -> vm.voiceManager.speakArabic(ar, fb) },
                                onSpeakBn = { vm.voiceManager.speakBangla(it) },
                                onMarkLearned = { s, id, lbl -> vm.markLearned(s, id, lbl) },
                                onStartIslamicQuiz = { pushScreen(AppScreen.QuizPlay(it)) }
                            )
                            is AppScreen.IslamicAdab -> IslamicHubScreen(
                                initialTab = 1,
                                onBack = { popBack() },
                                learnedKeys = learnedKeys,
                                totalStars = totalStars,
                                isMuted = isMuted,
                                onToggleMute = { vm.toggleMute() },
                                onSpeakAr = { ar, fb -> vm.voiceManager.speakArabic(ar, fb) },
                                onSpeakBn = { vm.voiceManager.speakBangla(it) },
                                onMarkLearned = { s, id, lbl -> vm.markLearned(s, id, lbl) },
                                onStartIslamicQuiz = { pushScreen(AppScreen.QuizPlay(it)) }
                            )
                            is AppScreen.ParentsDashboard -> ParentsDashboardScreen(
                                ageInfo = ageInfo,
                                stats = parentsStats,
                                checklistDoneCount = checklistItems.count { checklistCheckedIds.contains(it.id) },
                                checklistTotalCount = checklistItems.size,
                                isMuted = isMuted,
                                onToggleMute = { vm.toggleMute() },
                                onToggleDarkMode = { vm.toggleDarkMode() },
                                onOpenChecklist = { pushScreen(AppScreen.ParentChecklist) },
                                onResetProgress = { vm.resetAllProgress() },
                                onBack = { popBack() }
                            )
                            is AppScreen.ParentChecklist -> ParentChecklistScreen(
                                items = checklistItems,
                                checkedIds = checklistCheckedIds,
                                totalStars = totalStars,
                                isMuted = isMuted,
                                onToggleMute = { vm.toggleMute() },
                                onToggleDarkMode = { vm.toggleDarkMode() },
                                onAddCustomItem = { title, cat -> vm.addChecklistItem(title, cat) },
                                onToggleCheck = { id -> vm.toggleChecklistItem(id) },
                                onDeleteItem = { id -> vm.deleteChecklistItem(id) },
                                onBack = { popBack() }
                            )
                            is AppScreen.ParentsGamesHub -> ParentsGamesHubScreen(
                                hasPassword = vm.hasGamesPassword(),
                                highScores = highScores,
                                totalStars = totalStars,
                                isMuted = isMuted,
                                onToggleMute = { vm.toggleMute() },
                                onToggleDarkMode = { vm.toggleDarkMode() },
                                onVerifyPassword = { vm.verifyGamesPassword(it) },
                                onSetPassword = { vm.setGamesPassword(it) },
                                onSelectGame = { pushScreen(AppScreen.RetroGamePlay(it)) },
                                onBack = { popBack() }
                            )
                            is AppScreen.RetroGamePlay -> when (screen.game) {
                                RetroGame.DINO -> DinoRunnerGameScreen(
                                    highScore = highScores[RetroGame.DINO.id] ?: 0,
                                    totalStars = totalStars,
                                    isMuted = isMuted,
                                    onToggleMute = { vm.toggleMute() },
                                    onToggleDarkMode = { vm.toggleDarkMode() },
                                    onSubmitScore = { vm.submitGameScore(RetroGame.DINO, it) },
                                    onBack = { popBack() }
                                )
                                RetroGame.SNAKE -> SnakeGameScreen(
                                    highScore = highScores[RetroGame.SNAKE.id] ?: 0,
                                    totalStars = totalStars,
                                    isMuted = isMuted,
                                    onToggleMute = { vm.toggleMute() },
                                    onToggleDarkMode = { vm.toggleDarkMode() },
                                    onSubmitScore = { vm.submitGameScore(RetroGame.SNAKE, it) },
                                    onBack = { popBack() }
                                )
                                RetroGame.BREAKOUT -> BreakoutGameScreen(
                                    highScore = highScores[RetroGame.BREAKOUT.id] ?: 0,
                                    totalStars = totalStars,
                                    isMuted = isMuted,
                                    onToggleMute = { vm.toggleMute() },
                                    onToggleDarkMode = { vm.toggleDarkMode() },
                                    onSubmitScore = { vm.submitGameScore(RetroGame.BREAKOUT, it) },
                                    onBack = { popBack() }
                                )
                                RetroGame.FLAPPY -> FlappyStarGameScreen(
                                    highScore = highScores[RetroGame.FLAPPY.id] ?: 0,
                                    totalStars = totalStars,
                                    isMuted = isMuted,
                                    onToggleMute = { vm.toggleMute() },
                                    onToggleDarkMode = { vm.toggleDarkMode() },
                                    onSubmitScore = { vm.submitGameScore(RetroGame.FLAPPY, it) },
                                    onBack = { popBack() }
                                )
                                RetroGame.GAME_2048 -> Game2048Screen(
                                    highScore = highScores[RetroGame.GAME_2048.id] ?: 0,
                                    totalStars = totalStars,
                                    isMuted = isMuted,
                                    onToggleMute = { vm.toggleMute() },
                                    onToggleDarkMode = { vm.toggleDarkMode() },
                                    onSubmitScore = { vm.submitGameScore(RetroGame.GAME_2048, it) },
                                    onBack = { popBack() }
                                )
                            }
                        }
                    }
                }
            }
        }

        // Global Celebratory Confetti Overlay
        ConfettiCelebrationOverlay(triggerKey = confettiKey)

        // Floating Reward Toast
        AnimatedVisibility(
            visible = toastBanner != null,
            enter = fadeIn() + slideInVertically { -40 },
            exit = fadeOut() + slideOutVertically { -40 },
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = 64.dp)
        ) {
            Surface(
                shape = RoundedCornerShape(50.dp),
                color = MintEmeraldDeep,
                shadowElevation = 8.dp
            ) {
                Text(
                    text = toastBanner.orEmpty(),
                    style = MaterialTheme.typography.titleMedium,
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 22.dp, vertical = 10.dp)
                )
            }
        }
    }
}

@Composable
private fun KidsBottomBar(
    selectedTab: BottomTab,
    onSelectTab: (BottomTab) -> Unit
) {
    val primary = MaterialTheme.colorScheme.primary
    val primaryContainer = MaterialTheme.colorScheme.primaryContainer
    val secondary = MaterialTheme.colorScheme.secondary
    val secondaryContainer = MaterialTheme.colorScheme.secondaryContainer
    val tertiary = MaterialTheme.colorScheme.tertiary
    val tertiaryContainer = MaterialTheme.colorScheme.tertiaryContainer

    NavigationBar(
        containerColor = MaterialTheme.colorScheme.surface,
        tonalElevation = 6.dp,
        windowInsets = WindowInsets.navigationBars
    ) {
        val items = listOf(
            Triple(BottomTab.HOME, Icons.Rounded.Home to Icons.Outlined.Home, primary to primaryContainer),
            Triple(BottomTab.LEARN, Icons.Rounded.AutoStories to Icons.Outlined.AutoStories, secondary to secondaryContainer),
            Triple(BottomTab.QUIZ, Icons.Rounded.Quiz to Icons.Outlined.Quiz, primary to primaryContainer),
            Triple(BottomTab.ISLAMIC, Icons.Rounded.Mosque to Icons.Outlined.Mosque, tertiary to tertiaryContainer),
            Triple(BottomTab.PROFILE, Icons.Rounded.Person to Icons.Outlined.Person, secondary to secondaryContainer)
        )

        items.forEach { (tab, icons, colors) ->
            val selected = selectedTab == tab
            NavigationBarItem(
                selected = selected,
                onClick = { onSelectTab(tab) },
                icon = {
                    Icon(
                        imageVector = if (selected) icons.first else icons.second,
                        contentDescription = tab.labelBn
                    )
                },
                label = {
                    Text(
                        text = tab.labelBn,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = if (selected) FontWeight.ExtraBold else FontWeight.SemiBold,
                        maxLines = 1
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = colors.first,
                    selectedTextColor = colors.first,
                    indicatorColor = colors.second,
                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                ),
                modifier = Modifier.testTag("nav_tab_${tab.route}")
            )
        }
    }
}
