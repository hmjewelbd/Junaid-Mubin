package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.audio.KidsVoiceManager
import com.example.data.age.AgeRoutineEngine
import com.example.data.local.AppColorTheme
import com.example.data.local.JunaidDatabase
import com.example.data.local.LearnedItemEntity
import com.example.data.local.ParentChecklistCheckEntity
import com.example.data.local.ParentChecklistItemEntity
import com.example.data.local.ProgressRepository
import com.example.data.local.QuizResultEntity
import com.example.data.local.RoutineCompletionEntity
import com.example.data.local.StarEventEntity
import com.example.data.local.ThemePreferences
import com.example.data.model.AgeInfo
import com.example.data.model.DailyRoutineTask
import com.example.data.model.QuizTopic
import com.example.ui.navigation.RetroGame
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.Calendar
import java.util.Locale

data class ParentsDashboardStats(
    val totalStars: Int = 0,
    val streakDays: Int = 0,
    val totalQuizzesPlayed: Int = 0,
    val quizAccuracyPercent: Int = 0,
    val learnedCountBySubject: Map<String, Int> = emptyMap(),
    val routineCompletedToday: Int = 0,
    val routineTotalToday: Int = 0,
    val recentQuizzes: List<QuizResultEntity> = emptyList(),
    val recentEvents: List<StarEventEntity> = emptyList()
)

class AppViewModel(application: Application) : AndroidViewModel(application) {

    private val database = JunaidDatabase.getInstance(application)
    private val repository = ProgressRepository(database.progressDao())
    private val themePrefs = ThemePreferences(application)
    val voiceManager = KidsVoiceManager(application)

    private val _isDarkMode = MutableStateFlow(themePrefs.isDarkMode())
    val isDarkMode: StateFlow<Boolean> = _isDarkMode.asStateFlow()

    private val _colorTheme = MutableStateFlow(themePrefs.getColorTheme())
    val colorTheme: StateFlow<AppColorTheme> = _colorTheme.asStateFlow()

    private val _highScores = MutableStateFlow(
        RetroGame.entries.associate { it.id to themePrefs.getHighScore(it.id) }
    )
    val highScores: StateFlow<Map<String, Int>> = _highScores.asStateFlow()

    private val _ageInfo = MutableStateFlow(AgeRoutineEngine.calculateAgeInfo())
    val ageInfo: StateFlow<AgeInfo> = _ageInfo.asStateFlow()

    private val _dailyRoutine = MutableStateFlow(AgeRoutineEngine.getDailyRoutine(_ageInfo.value))
    val dailyRoutine: StateFlow<List<DailyRoutineTask>> = _dailyRoutine.asStateFlow()

    private val _confettiTrigger = MutableStateFlow(0)
    val confettiTrigger: StateFlow<Int> = _confettiTrigger.asStateFlow()

    private val _toastBanner = MutableStateFlow<String?>(null)
    val toastBanner: StateFlow<String?> = _toastBanner.asStateFlow()

    val isMuted: StateFlow<Boolean> = voiceManager.isMuted

    val totalStars: StateFlow<Int> = repository.totalStars.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = 0
    )

    val learnedItemKeys: StateFlow<Set<String>> = repository.learnedItems
        .combine(_ageInfo) { items: List<LearnedItemEntity>, _ -> items.map { it.itemKey }.toSet() }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptySet()
        )

    val completedRoutineIdsToday: StateFlow<Set<String>> =
        repository.routineForDate(_ageInfo.value.dateKey)
            .combine(_dailyRoutine) { completions: List<RoutineCompletionEntity>, _ ->
                completions.map { it.taskId }.toSet()
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000),
                initialValue = emptySet()
            )

    val checklistItems: StateFlow<List<ParentChecklistItemEntity>> =
        repository.checklistItems.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val checklistCheckedIdsToday: StateFlow<Set<Int>> =
        repository.checklistChecksForDate(_ageInfo.value.dateKey)
            .combine(_ageInfo) { checks: List<ParentChecklistCheckEntity>, _ ->
                checks.map { it.itemId }.toSet()
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000),
                initialValue = emptySet()
            )

    val parentsStats: StateFlow<ParentsDashboardStats> = combine(
        repository.totalStars,
        repository.learnedItems,
        repository.quizResults,
        repository.starEvents,
        repository.activeDates
    ) { stars, learned, quizzes, events, activeDates ->
        val totalQ = quizzes.sumOf { it.totalQuestions }
        val totalCorrect = quizzes.sumOf { it.score }
        val accuracy = if (totalQ > 0) ((totalCorrect * 100f) / totalQ).toInt() else 0
        val bySubject = learned.groupingBy { it.subject }.eachCount()
        val streak = calculateStreakDays(activeDates)

        ParentsDashboardStats(
            totalStars = stars,
            streakDays = streak,
            totalQuizzesPlayed = quizzes.size,
            quizAccuracyPercent = accuracy,
            learnedCountBySubject = bySubject,
            recentQuizzes = quizzes.take(10),
            recentEvents = events.take(15)
        )
    }.combine(completedRoutineIdsToday) { stats, doneToday ->
        stats.copy(
            routineCompletedToday = doneToday.size,
            routineTotalToday = _dailyRoutine.value.size
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = ParentsDashboardStats()
    )

    init {
        viewModelScope.launch {
            repository.ensureDefaultChecklistSeeded()
        }
    }

    fun refreshTodayInfo() {
        val fresh = AgeRoutineEngine.calculateAgeInfo()
        _ageInfo.value = fresh
        _dailyRoutine.value = AgeRoutineEngine.getDailyRoutine(fresh)
    }

    fun triggerCelebration(messageBn: String? = null) {
        _confettiTrigger.value += 1
        voiceManager.playSuccessChime()
        if (messageBn != null) {
            _toastBanner.value = messageBn
        }
    }

    fun clearBanner() {
        _toastBanner.value = null
    }

    fun toggleMute() {
        voiceManager.toggleMute()
    }

    fun toggleDarkMode() {
        val next = !_isDarkMode.value
        _isDarkMode.value = next
        themePrefs.setDarkMode(next)
    }

    fun selectColorTheme(theme: AppColorTheme) {
        _colorTheme.value = theme
        themePrefs.setColorTheme(theme)
        _toastBanner.value = "থিম পরিবর্তন হয়েছে: ${theme.labelBn} ${theme.emoji}"
    }

    // Parent Pocket Checklist Actions
    fun addChecklistItem(titleBn: String, categoryBn: String) {
        viewModelScope.launch {
            repository.addCustomChecklistItem(titleBn, categoryBn)
            _toastBanner.value = "নতুন চেক পয়েন্ট যোগ হয়েছে ✓"
        }
    }

    fun toggleChecklistItem(itemId: Int) {
        val alreadyChecked = checklistCheckedIdsToday.value.contains(itemId)
        viewModelScope.launch {
            repository.toggleChecklistCheck(_ageInfo.value.dateKey, itemId, alreadyChecked)
        }
    }

    fun deleteChecklistItem(itemId: Int) {
        viewModelScope.launch {
            repository.deleteChecklistItem(itemId)
        }
    }

    // Parents Retro Games Password & High Score Actions
    fun hasGamesPassword(): Boolean = themePrefs.hasGamesPassword()

    fun verifyGamesPassword(input: String): Boolean = themePrefs.verifyGamesPassword(input)

    fun setGamesPassword(newPassword: String) {
        themePrefs.setGamesPassword(newPassword)
        _toastBanner.value = "গেম কর্নার পাসওয়ার্ড সংরক্ষিত হয়েছে 🔒"
    }

    fun submitGameScore(game: RetroGame, score: Int) {
        val best = themePrefs.updateHighScore(game.id, score)
        _highScores.value = _highScores.value + (game.id to best)
    }

    fun markLearned(subject: String, itemId: String, labelBn: String) {
        viewModelScope.launch {
            val isNew = repository.markItemLearned(
                subject = subject,
                itemId = itemId,
                labelBn = labelBn,
                dateKey = _ageInfo.value.dateKey
            )
            if (isNew) {
                triggerCelebration("সাবাশ! +১ তারা ⭐")
            }
        }
    }

    fun recordQuizFinished(topic: QuizTopic, score: Int, total: Int) {
        val stars = score + if (score == total && total >= 3) 3 else 0
        viewModelScope.launch {
            repository.recordQuizResult(
                topicId = topic.id,
                topicLabelBn = topic.labelBn,
                score = score,
                total = total,
                starsEarned = stars,
                dateKey = _ageInfo.value.dateKey
            )
            if (stars > 0) {
                triggerCelebration("দারুণ খেলেছো! +${AgeRoutineEngine.toBanglaDigits(stars)} তারা ⭐")
            }
        }
    }

    fun rewardSpellingSolved(word: String) {
        viewModelScope.launch {
            repository.awardBonusStars(
                subject = "spelling",
                reasonBn = "বানান: $word",
                stars = 2,
                dateKey = _ageInfo.value.dateKey
            )
            triggerCelebration("মাশাআল্লাহ! সঠিক বানান! +২ তারা ⭐")
        }
    }

    fun toggleRoutineTask(task: DailyRoutineTask) {
        val alreadyDone = completedRoutineIdsToday.value.contains(task.id)
        viewModelScope.launch {
            repository.toggleRoutineTask(
                dateKey = _ageInfo.value.dateKey,
                taskId = task.id,
                taskTitleBn = task.titleBn,
                starReward = task.starReward,
                currentlyDone = alreadyDone
            )
            if (!alreadyDone) {
                triggerCelebration("শাবাশ জুনাইদ! +${AgeRoutineEngine.toBanglaDigits(task.starReward)} তারা ⭐")
            }
        }
    }

    fun resetAllProgress() {
        viewModelScope.launch {
            repository.resetAllProgress()
            _toastBanner.value = "সব প্রোগ্রেস নতুন করে শুরু করা হয়েছে।"
        }
    }

    private fun calculateStreakDays(sortedDescDates: List<String>): Int {
        if (sortedDescDates.isEmpty()) return 0
        val dateSet = sortedDescDates.toSet()
        val cal = Calendar.getInstance()
        var streak = 0
        for (offset in 0..365) {
            val key = String.format(
                Locale.US,
                "%04d-%02d-%02d",
                cal.get(Calendar.YEAR),
                cal.get(Calendar.MONTH) + 1,
                cal.get(Calendar.DAY_OF_MONTH)
            )
            if (dateSet.contains(key)) {
                streak++
            } else if (offset > 0) {
                break
            }
            cal.add(Calendar.DAY_OF_MONTH, -1)
        }
        return streak
    }

    override fun onCleared() {
        super.onCleared()
        voiceManager.release()
    }
}
