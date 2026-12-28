package com.example.data.local

import kotlinx.coroutines.flow.Flow

class ProgressRepository(private val dao: ProgressDao) {
    val learnedItems: Flow<List<LearnedItemEntity>> = dao.observeLearnedItems()
    val quizResults: Flow<List<QuizResultEntity>> = dao.observeQuizResults()
    val allRoutineCompletions: Flow<List<RoutineCompletionEntity>> = dao.observeAllRoutineCompletions()
    val starEvents: Flow<List<StarEventEntity>> = dao.observeStarEvents()
    val totalStars: Flow<Int> = dao.observeTotalStars()
    val activeDates: Flow<List<String>> = dao.observeActiveDates()

    fun routineForDate(dateKey: String): Flow<List<RoutineCompletionEntity>> =
        dao.observeRoutineForDate(dateKey)

    suspend fun markItemLearned(subject: String, itemId: String, labelBn: String, dateKey: String): Boolean {
        val key = "$subject:$itemId"
        val inserted = dao.insertLearnedItem(LearnedItemEntity(itemKey = key, subject = subject))
        if (inserted != -1L) {
            dao.insertStarEvent(
                StarEventEntity(
                    subject = subject,
                    reasonBn = labelBn,
                    stars = 1,
                    dateKey = dateKey
                )
            )
            return true
        }
        return false
    }

    suspend fun recordQuizResult(
        topicId: String,
        topicLabelBn: String,
        score: Int,
        total: Int,
        starsEarned: Int,
        dateKey: String
    ) {
        dao.insertQuizResult(
            QuizResultEntity(
                topicId = topicId,
                topicLabelBn = topicLabelBn,
                score = score,
                totalQuestions = total,
                starsEarned = starsEarned
            )
        )
        if (starsEarned > 0) {
            dao.insertStarEvent(
                StarEventEntity(
                    subject = topicId,
                    reasonBn = "$topicLabelBn কুইজ ($score/$total)",
                    stars = starsEarned,
                    dateKey = dateKey
                )
            )
        }
    }

    suspend fun awardBonusStars(subject: String, reasonBn: String, stars: Int, dateKey: String) {
        if (stars > 0) {
            dao.insertStarEvent(
                StarEventEntity(
                    subject = subject,
                    reasonBn = reasonBn,
                    stars = stars,
                    dateKey = dateKey
                )
            )
        }
    }

    suspend fun toggleRoutineTask(
        dateKey: String,
        taskId: String,
        taskTitleBn: String,
        starReward: Int,
        currentlyDone: Boolean
    ) {
        val key = "$dateKey:$taskId"
        if (currentlyDone) {
            dao.deleteRoutineCompletion(key)
        } else {
            dao.insertRoutineCompletion(
                RoutineCompletionEntity(
                    taskDateKey = key,
                    dateKey = dateKey,
                    taskId = taskId,
                    starReward = starReward
                )
            )
            dao.insertStarEvent(
                StarEventEntity(
                    subject = "routine",
                    reasonBn = "রুটিন: $taskTitleBn",
                    stars = starReward,
                    dateKey = dateKey
                )
            )
        }
    }

    suspend fun resetAllProgress() {
        dao.clearLearnedItems()
        dao.clearQuizResults()
        dao.clearRoutineCompletions()
        dao.clearStarEvents()
    }
}
