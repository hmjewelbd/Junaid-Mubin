package com.example.data.content

import com.example.data.age.AgeRoutineEngine
import com.example.data.model.QuizQuestion
import com.example.data.model.QuizTopic
import kotlin.random.Random

object QuizGenerator {

    fun generateQuestions(topic: QuizTopic, count: Int = 6, childAgeYears: Int = 5): List<QuizQuestion> {
        val list = mutableListOf<QuizQuestion>()
        repeat(count) {
            val pickedTopic = if (topic == QuizTopic.MIX) {
                QuizTopic.entries.filter { it != QuizTopic.MIX }.random()
            } else topic
            list.add(buildSingleQuestion(pickedTopic, childAgeYears))
        }
        return list
    }

    private fun buildSingleQuestion(topic: QuizTopic, ageYears: Int): QuizQuestion {
        return when (topic) {
            QuizTopic.BANGLA -> buildBanglaQuestion()
            QuizTopic.ENGLISH -> buildEnglishQuestion()
            QuizTopic.MATH -> buildMathQuestion(ageYears)
            QuizTopic.ARABIC -> buildArabicQuestion()
            QuizTopic.PICTURE -> buildPictureQuestion()
            QuizTopic.MEANING -> buildMeaningQuestion()
            QuizTopic.ISLAMIC -> buildIslamicQuestion()
            QuizTopic.MIX -> buildPictureQuestion()
        }
    }

    private fun buildBanglaQuestion(): QuizQuestion {
        val correct = AlphabetContent.allBanglaLetters.random()
        val distractors = AlphabetContent.allBanglaLetters
            .filter { it.id != correct.id }
            .shuffled()
            .take(3)
        val options = (distractors + correct).shuffled()
        val correctIndex = options.indexOfFirst { it.id == correct.id }
        return QuizQuestion(
            promptBn = "‘${correct.word}’ কোন বর্ণ দিয়ে শুরু হয়?",
            visualBig = correct.emoji,
            options = options.map { it.letter },
            correctIndex = correctIndex,
            speechText = "${correct.word} কোন বর্ণ দিয়ে শুরু হয়?",
            topic = QuizTopic.BANGLA
        )
    }

    private fun buildEnglishQuestion(): QuizQuestion {
        val correct = AlphabetContent.englishLetters.random()
        val distractors = AlphabetContent.englishLetters
            .filter { it.id != correct.id }
            .shuffled()
            .take(3)
        val options = (distractors + correct).shuffled()
        val correctIndex = options.indexOfFirst { it.id == correct.id }
        return QuizQuestion(
            promptBn = "${correct.upper} দিয়ে কোন শব্দ হয়?",
            visualBig = correct.upper,
            options = options.map { "${it.emoji} ${it.word}" },
            correctIndex = correctIndex,
            speechText = "${correct.upper} for what?",
            topic = QuizTopic.ENGLISH
        )
    }

    private fun buildMathQuestion(ageYears: Int): QuizQuestion {
        val isCounting = Random.nextBoolean()
        if (isCounting) {
            val maxCount = if (ageYears <= 5) 7 else 10
            val count = Random.nextInt(1, maxCount + 1)
            val emoji = listOf("🍎", "⭐", "🎈", "🐟", "🌸", "🍊", "🦋").random()
            val visuals = List(count) { emoji }.joinToString(" ")
            val wrongs = mutableSetOf<Int>()
            while (wrongs.size < 3) {
                val cand = (count + Random.nextInt(-3, 4)).coerceIn(1, 12)
                if (cand != count) wrongs.add(cand)
            }
            val options = (wrongs + count).shuffled()
            return QuizQuestion(
                promptBn = "এখানে কয়টি $emoji আছে? গুনে বলো!",
                visualBig = visuals,
                options = options.map { "${AgeRoutineEngine.toBanglaDigits(it)} ($it)" },
                correctIndex = options.indexOf(count),
                speechText = "এখানে কয়টি ছবি আছে? গুনে বলো!",
                topic = QuizTopic.MATH
            )
        } else {
            val maxNum = if (ageYears <= 5) 5 else 9
            val a = Random.nextInt(1, maxNum + 1)
            val b = Random.nextInt(1, maxNum.coerceAtMost(6) + 1)
            val isAdd = ageYears < 6 || Random.nextBoolean()
            val x = if (isAdd) a else maxOf(a, b)
            val y = if (isAdd) b else minOf(a, b)
            val answer = if (isAdd) x + y else x - y
            val sign = if (isAdd) "+" else "−"
            val wrongs = mutableSetOf<Int>()
            while (wrongs.size < 3) {
                val cand = (answer + Random.nextInt(-3, 4)).coerceIn(0, 18)
                if (cand != answer) wrongs.add(cand)
            }
            val options = (wrongs + answer).shuffled()
            return QuizQuestion(
                promptBn = "সঠিক উত্তর কত হবে?",
                visualBig = "${AgeRoutineEngine.toBanglaDigits(x)} $sign ${AgeRoutineEngine.toBanglaDigits(y)} = ?",
                options = options.map { "${AgeRoutineEngine.toBanglaDigits(it)} ($it)" },
                correctIndex = options.indexOf(answer),
                speechText = "$x ${if (isAdd) "যোগ" else "বিয়োগ"} $y সমান কত?",
                topic = QuizTopic.MATH
            )
        }
    }

    private fun buildArabicQuestion(): QuizQuestion {
        val correct = AlphabetContent.arabicLetters.random()
        val distractors = AlphabetContent.arabicLetters
            .filter { it.id != correct.id }
            .shuffled()
            .take(3)
        val options = (distractors + correct).shuffled()
        val correctIndex = options.indexOfFirst { it.id == correct.id }
        return QuizQuestion(
            promptBn = "এই আরবি হরফটির নাম কী?",
            visualBig = correct.letter,
            options = options.map { it.nameBn },
            correctIndex = correctIndex,
            speechText = "এই আরবি হরফটির নাম কী?",
            topic = QuizTopic.ARABIC,
            isArabicVisual = true
        )
    }

    private fun buildPictureQuestion(): QuizQuestion {
        val correct = KnowledgeContent.pictureCards.random()
        val distractors = KnowledgeContent.pictureCards
            .filter { it.id != correct.id }
            .shuffled()
            .take(3)
        val options = (distractors + correct).shuffled()
        val correctIndex = options.indexOfFirst { it.id == correct.id }
        return QuizQuestion(
            promptBn = "ছবিটির নাম কী? (বাংলা + ইংরেজি)",
            visualBig = correct.emoji,
            options = options.map { "${it.nameBn} (${it.nameEn})" },
            correctIndex = correctIndex,
            speechText = "এই ছবিটির নাম কী?",
            topic = QuizTopic.PICTURE
        )
    }

    private fun buildMeaningQuestion(): QuizQuestion {
        val correct = WordsAndSpellingContent.wordMeanings.random()
        val distractors = WordsAndSpellingContent.wordMeanings
            .filter { it.id != correct.id }
            .shuffled()
            .take(3)
        val askEnToBn = Random.nextBoolean()
        val options = (distractors + correct).shuffled()
        val correctIndex = options.indexOfFirst { it.id == correct.id }
        return if (askEnToBn) {
            QuizQuestion(
                promptBn = "‘${correct.wordEn}’ এর বাংলা অর্থ কী?",
                visualBig = "${correct.emoji} ${correct.wordEn}",
                options = options.map { it.wordBn },
                correctIndex = correctIndex,
                speechText = "${correct.wordEn} এর বাংলা অর্থ কী?",
                topic = QuizTopic.MEANING
            )
        } else {
            QuizQuestion(
                promptBn = "‘${correct.wordBn}’ এর ইংরেজি কী?",
                visualBig = "${correct.emoji} ${correct.wordBn}",
                options = options.map { it.wordEn },
                correctIndex = correctIndex,
                speechText = "${correct.wordBn} এর ইংরেজি কী?",
                topic = QuizTopic.MEANING
            )
        }
    }

    private fun buildIslamicQuestion(): QuizQuestion {
        val useDua = Random.nextBoolean()
        return if (useDua) {
            val correct = IslamicContent.dailyDuas.random()
            val distractors = IslamicContent.dailyDuas
                .filter { it.id != correct.id }
                .shuffled()
                .take(3)
            val options = (distractors + correct).shuffled()
            QuizQuestion(
                promptBn = "কোন সময়ে আমরা ‘${correct.pronunciationBn.take(28)}${if (correct.pronunciationBn.length > 28) "…" else ""}’ পড়ি?",
                visualBig = correct.emoji,
                options = options.map { it.titleBn },
                correctIndex = options.indexOfFirst { it.id == correct.id },
                speechText = "কোন সময়ে এই দোয়া পড়ি?",
                topic = QuizTopic.ISLAMIC
            )
        } else {
            val correct = IslamicContent.islamicAdabList.random()
            val distractors = IslamicContent.islamicAdabList
                .filter { it.id != correct.id }
                .shuffled()
                .take(3)
            val options = (distractors + correct).shuffled()
            QuizQuestion(
                promptBn = "“${correct.ruleBn}” — এটি কোন সুন্দর আদব?",
                visualBig = correct.emoji,
                options = options.map { it.titleBn },
                correctIndex = options.indexOfFirst { it.id == correct.id },
                speechText = correct.ruleBn,
                topic = QuizTopic.ISLAMIC
            )
        }
    }
}
