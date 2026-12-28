package com.example.data.local

import kotlinx.coroutines.flow.Flow

object DefaultParentChecklist {
    const val CAT_DAILY = "দৈনন্দিন অভ্যাস"
    const val CAT_EXAM = "পরীক্ষা প্রস্তুতি"
    const val CAT_SAFETY = "নিরাপত্তা ও মানসিক স্বাস্থ্য"

    val categories = listOf(CAT_DAILY, CAT_EXAM, CAT_SAFETY)

    val items: List<ParentChecklistItemEntity> = listOf(
        ParentChecklistItemEntity(titleBn = "সকালে পুষ্টিকর নাশতা ও পানির বোতল সাথে দিয়েছি", categoryBn = CAT_DAILY),
        ParentChecklistItemEntity(titleBn = "রুটিন অনুযায়ী বই-খাতা ও প্রয়োজনীয় পেনসিল বক্স চেক করেছি", categoryBn = CAT_DAILY),
        ParentChecklistItemEntity(titleBn = "স্কুল থেকে ফিরে ১৫ মিনিট সারাদিনের গল্প শুনেছি", categoryBn = CAT_DAILY),
        ParentChecklistItemEntity(titleBn = "সন্ধ্যায় স্ক্রিন/মোবাইল ছাড়াই নির্দিষ্ট পড়ার সময় রেখেছি", categoryBn = CAT_DAILY),
        ParentChecklistItemEntity(titleBn = "পরীক্ষার আগে নতুন চাপ না দিয়ে পুরোনো বিষয় রিভিশন করতে বলেছি", categoryBn = CAT_EXAM),
        ParentChecklistItemEntity(titleBn = "ভুল হলে বকা না দিয়ে “কোথায় আটকেছ?” সেটা জানতে চেয়েছি", categoryBn = CAT_EXAM),
        ParentChecklistItemEntity(titleBn = "প্রতি মাসে অন্তত একবার শ্রেণিশিক্ষকের সাথে খোঁজ নিয়েছি", categoryBn = CAT_EXAM),
        ParentChecklistItemEntity(titleBn = "প্রতিদিন অন্তত ৩০ মিনিট খোলা মাঠে খেলা বা হাঁটার সুযোগ দিয়েছি", categoryBn = CAT_SAFETY),
        ParentChecklistItemEntity(titleBn = "সন্তানের জরুরি ফোনে বাবা-মা ও স্কুলের নম্বর সেভ আছে", categoryBn = CAT_SAFETY),
        ParentChecklistItemEntity(titleBn = "রাতে পর্যাপ্ত ৭–৮ ঘণ্টা ঘুম নিশ্চিত করেছি", categoryBn = CAT_SAFETY)
    )
}

class ProgressRepository(private val dao: ProgressDao) {
    val learnedItems: Flow<List<LearnedItemEntity>> = dao.observeLearnedItems()
    val quizResults: Flow<List<QuizResultEntity>> = dao.observeQuizResults()
    val allRoutineCompletions: Flow<List<RoutineCompletionEntity>> = dao.observeAllRoutineCompletions()
    val starEvents: Flow<List<StarEventEntity>> = dao.observeStarEvents()
    val totalStars: Flow<Int> = dao.observeTotalStars()
    val activeDates: Flow<List<String>> = dao.observeActiveDates()
    val checklistItems: Flow<List<ParentChecklistItemEntity>> = dao.observeChecklistItems()

    fun routineForDate(dateKey: String): Flow<List<RoutineCompletionEntity>> =
        dao.observeRoutineForDate(dateKey)

    fun checklistChecksForDate(dateKey: String): Flow<List<ParentChecklistCheckEntity>> =
        dao.observeChecklistChecksForDate(dateKey)

    suspend fun ensureDefaultChecklistSeeded() {
        if (dao.countChecklistItems() == 0) {
            dao.insertChecklistItems(DefaultParentChecklist.items)
        }
    }

    suspend fun addCustomChecklistItem(titleBn: String, categoryBn: String) {
        val clean = titleBn.trim()
        if (clean.isEmpty()) return
        dao.insertChecklistItem(
            ParentChecklistItemEntity(
                titleBn = clean,
                categoryBn = categoryBn,
                isCustom = true
            )
        )
    }

    suspend fun deleteChecklistItem(id: Int) {
        dao.deleteChecklistItem(id)
    }

    suspend fun toggleChecklistCheck(dateKey: String, itemId: Int, currentlyChecked: Boolean) {
        val key = "$dateKey:$itemId"
        if (currentlyChecked) {
            dao.deleteChecklistCheck(key)
        } else {
            dao.insertChecklistCheck(
                ParentChecklistCheckEntity(
                    itemDateKey = key,
                    dateKey = dateKey,
                    itemId = itemId
                )
            )
        }
    }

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
