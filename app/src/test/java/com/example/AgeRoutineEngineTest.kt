package com.example

import com.example.data.age.AgeRoutineEngine
import com.example.data.content.CuratedQuizBank
import com.example.data.content.IslamicContent
import com.example.data.content.KnowledgeContent
import com.example.data.content.QuizGenerator
import com.example.data.local.AppColorTheme
import com.example.data.local.DefaultParentChecklist
import com.example.data.model.QuizTopic
import com.example.ui.navigation.RetroGame
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.util.Calendar

class AgeRoutineEngineTest {

    @Test
    fun birthdayIsDetectedOnAugust3() {
        val bday = Calendar.getInstance().apply {
            set(2026, Calendar.AUGUST, 3, 10, 0, 0)
        }
        val info = AgeRoutineEngine.calculateAgeInfo(bday)
        assertEquals(5, info.years)
        assertEquals(0, info.months)
        assertEquals(0, info.days)
        assertTrue(info.isBirthdayToday)
        assertTrue(info.birthdayMessageBn.contains("শুভ জন্মদিন"))

        val routine = AgeRoutineEngine.getDailyRoutine(info, bday)
        assertTrue(routine.any { it.id == "birthday_special" })
    }

    @Test
    fun normalDayCalculatesAgeAndCountdown() {
        val dec28 = Calendar.getInstance().apply {
            set(2026, Calendar.DECEMBER, 28, 9, 0, 0)
        }
        val info = AgeRoutineEngine.calculateAgeInfo(dec28)
        assertEquals(5, info.years)
        assertEquals(4, info.months)
        assertEquals(25, info.days)
        assertFalse(info.isBirthdayToday)
        assertTrue(info.daysUntilNextBirthday > 0)
    }

    @Test
    fun dailyRoutineRotatesAcrossDays() {
        val day1 = Calendar.getInstance().apply { set(2026, Calendar.DECEMBER, 28) }
        val day2 = Calendar.getInstance().apply { set(2026, Calendar.DECEMBER, 29) }
        val info1 = AgeRoutineEngine.calculateAgeInfo(day1)
        val info2 = AgeRoutineEngine.calculateAgeInfo(day2)
        val r1 = AgeRoutineEngine.getDailyRoutine(info1, day1).map { it.titleBn }
        val r2 = AgeRoutineEngine.getDailyRoutine(info2, day2).map { it.titleBn }
        assertTrue(r1 != r2)
    }

    @Test
    fun quizGeneratorAndCuratedBankHaveOver100ValidQuestions() {
        assertTrue(
            "Expected at least 100 curated quiz questions, got ${CuratedQuizBank.totalCuratedCount}",
            CuratedQuizBank.totalCuratedCount >= 100
        )
        CuratedQuizBank.bank.forEach { q ->
            assertEquals(4, q.options.size)
            assertTrue(q.correctIndex in 0..3)
        }
        QuizTopic.entries.forEach { topic ->
            val questions = QuizGenerator.generateQuestions(topic, count = 10, childAgeYears = 5)
            assertEquals(10, questions.size)
            questions.forEach { q ->
                assertEquals(4, q.options.size)
                assertTrue(q.correctIndex in 0..3)
            }
        }
    }

    @Test
    fun expandedPictureDuasAdabAndThemesAreValid() {
        assertTrue(
            "Expected 130+ picture cards, got ${KnowledgeContent.pictureCards.size}",
            KnowledgeContent.pictureCards.size >= 130
        )
        val uniquePicIds = KnowledgeContent.pictureCards.map { it.id }.toSet()
        assertEquals("Duplicate picture IDs found!", KnowledgeContent.pictureCards.size, uniquePicIds.size)

        assertTrue("Expected 24+ duas", IslamicContent.dailyDuas.size >= 24)
        assertTrue("Expected 24+ adab items", IslamicContent.islamicAdabList.size >= 24)
        assertTrue("Expected 5 color themes", AppColorTheme.entries.size >= 5)
    }

    @Test
    fun checklistAndGamesAreConfigured() {
        assertEquals(10, DefaultParentChecklist.items.size)
        assertEquals(3, DefaultParentChecklist.categories.size)
        assertEquals(4, DefaultParentChecklist.items.count { it.categoryBn == DefaultParentChecklist.CAT_DAILY })
        assertEquals(3, DefaultParentChecklist.items.count { it.categoryBn == DefaultParentChecklist.CAT_EXAM })
        assertEquals(3, DefaultParentChecklist.items.count { it.categoryBn == DefaultParentChecklist.CAT_SAFETY })
        assertEquals(5, RetroGame.entries.size)
    }
}
