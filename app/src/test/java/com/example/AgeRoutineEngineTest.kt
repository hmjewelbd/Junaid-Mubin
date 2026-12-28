package com.example

import com.example.data.age.AgeRoutineEngine
import com.example.data.content.QuizGenerator
import com.example.data.model.QuizTopic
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
    fun quizGeneratorProducesValidQuestionsForAllTopics() {
        QuizTopic.entries.forEach { topic ->
            val questions = QuizGenerator.generateQuestions(topic, count = 4, childAgeYears = 5)
            assertEquals(4, questions.size)
            questions.forEach { q ->
                assertEquals(4, q.options.size)
                assertTrue(q.correctIndex in 0..3)
            }
        }
    }
}
