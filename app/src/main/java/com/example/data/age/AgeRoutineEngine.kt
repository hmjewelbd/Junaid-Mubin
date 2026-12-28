package com.example.data.age

import com.example.data.model.AgeInfo
import com.example.data.model.DailyRoutineTask
import java.util.Calendar
import java.util.Locale
import kotlin.math.abs

object AgeRoutineEngine {

    // Junaid Mubin's Date of Birth: 03 August 2021
    private const val DOB_YEAR = 2021
    private const val DOB_MONTH = Calendar.AUGUST // 7 (0-indexed)
    private const val DOB_DAY = 3

    fun toBanglaDigits(value: Int): String = toBanglaDigits(value.toString())

    fun toBanglaDigits(text: String): String {
        val bnDigits = charArrayOf('০', '১', '২', '৩', '৪', '৫', '৬', '৭', '৮', '৯')
        return buildString {
            for (ch in text) {
                if (ch in '0'..'9') append(bnDigits[ch - '0']) else append(ch)
            }
        }
    }

    fun calculateAgeInfo(now: Calendar = Calendar.getInstance()): AgeInfo {
        val todayYear = now.get(Calendar.YEAR)
        val todayMonth = now.get(Calendar.MONTH)
        val todayDay = now.get(Calendar.DAY_OF_MONTH)

        val dateKey = String.format(Locale.US, "%04d-%02d-%02d", todayYear, todayMonth + 1, todayDay)

        val dobCal = Calendar.getInstance().apply {
            set(DOB_YEAR, DOB_MONTH, DOB_DAY, 0, 0, 0)
            set(Calendar.MILLISECOND, 0)
        }
        val todayStart = Calendar.getInstance().apply {
            set(todayYear, todayMonth, todayDay, 0, 0, 0)
            set(Calendar.MILLISECOND, 0)
        }

        val totalDays = ((todayStart.timeInMillis - dobCal.timeInMillis) / (24L * 60L * 60L * 1000L))
            .coerceAtLeast(0L)

        var years = todayYear - DOB_YEAR
        var months = todayMonth - DOB_MONTH
        var days = todayDay - DOB_DAY

        if (days < 0) {
            months -= 1
            val prevMonthCal = Calendar.getInstance().apply {
                set(todayYear, todayMonth, 1)
                add(Calendar.DAY_OF_MONTH, -1)
            }
            days += prevMonthCal.get(Calendar.DAY_OF_MONTH)
        }
        if (months < 0) {
            years -= 1
            months += 12
        }
        if (years < 0) {
            years = 0; months = 0; days = 0
        }

        val isBirthdayToday = (todayMonth == DOB_MONTH && todayDay == DOB_DAY)

        val nextBirthday = Calendar.getInstance().apply {
            set(todayYear, DOB_MONTH, DOB_DAY, 0, 0, 0)
            set(Calendar.MILLISECOND, 0)
            if (timeInMillis <= todayStart.timeInMillis && !isBirthdayToday) {
                add(Calendar.YEAR, 1)
            }
        }
        val daysUntilBirthday = if (isBirthdayToday) {
            0
        } else {
            (((nextBirthday.timeInMillis - todayStart.timeInMillis) / (24L * 60L * 60L * 1000L)).toInt())
                .coerceAtLeast(1)
        }

        val formattedAge = buildString {
            append("${toBanglaDigits(years)} বছর ")
            append("${toBanglaDigits(months)} মাস ")
            append("${toBanglaDigits(days)} দিন")
        }

        val stageTitleBn = when {
            years <= 4 -> "ছোট্ট অনুসন্ধানকারী 🌟"
            years == 5 -> "বর্ণমালার জাদুকর ✨"
            years == 6 -> "খুদে পণ্ডিত ও বন্ধু 🚀"
            years == 7 -> "মেধাবী চ্যাম্পিয়ন 🏆"
            else -> "সুপার স্টার লার্নার 🌈"
        }

        val birthdayMessageBn = if (isBirthdayToday) {
            "শুভ জন্মদিন, জুনাইদ মুবিন! 🎉 আজ তুমি পূর্ণ ${toBanglaDigits(years)} বছর বয়সে পা দিলে! আল্লাহ তোমাকে নেক হায়াত, সুস্থতা ও অনেক জ্ঞান দান করুন। আমিন!"
        } else {
            "আর মাত্র ${toBanglaDigits(daysUntilBirthday)} দিন পর তোমার ${toBanglaDigits(years + 1)} তম জন্মদিন! 🎂 প্রতিদিন একটু করে শিখে আরও বড় ও সুন্দর হও।"
        }

        val daySeed = todayYear * 400 + now.get(Calendar.DAY_OF_YEAR)
        val greetingOptions = when (now.get(Calendar.HOUR_OF_DAY)) {
            in 5..11 -> listOf(
                "সুপ্রভাত, জুনাইদ মুবিন! আজ দারুণ কিছু শিখব!",
                "আসসালামু আলাইকুম! সুন্দর সকাল শুরু হোক বিসমিল্লাহ বলে!"
            )
            in 12..16 -> listOf(
                "শুভ দুপুর, ছোট্ট বন্ধু জুনাইদ! চলো একটু খেলি ও শিখি!",
                "মাশাআল্লাহ! আজ তোমার শেখার দিন দারুণ কাটছে!"
            )
            in 17..20 -> listOf(
                "শুভ সন্ধ্যা, জুনাইদ মুবিন! আজকের দোয়া ও কুইজ করবে?",
                "সন্ধ্যায় একটু মজার গল্প আর বানান শিখলে কেমন হয়?"
            )
            else -> listOf(
                "শুভ রাত্রি, সোনা! ঘুমানোর আগে দোয়া পড়ে নাও।",
                "মিষ্টি ঘুমের আগে আজকের তারাগুলো দেখে নাও!"
            )
        }
        val greetingBn = greetingOptions[abs(daySeed) % greetingOptions.size]

        val ageTips = when {
            years <= 5 -> listOf(
                "আজকের বয়সভিত্তিক লক্ষ্য: ছবি দেখে ৫টি নতুন শব্দ জোরে বলো!",
                "আজকের মজা: বাংলা স্বরবর্ণগুলো সুর করে পড়ো ও একটা দোয়া শেখো।",
                "আজকের চ্যালেঞ্জ: ১ থেকে ১০ পর্যন্ত আঙুলে গুনে দেখো!"
            )
            years == 6 -> listOf(
                "আজকের বয়সভিত্তিক লক্ষ্য: ৩টি সহজ বানান ও ছোট যোগের অঙ্ক করো!",
                "আজকের মজা: আরবি ৩টি হরফ এবং ১টি ইসলামি আদব শিখে মা-বাবাকে দেখাও।",
                "আজকের চ্যালেঞ্জ: ছবি দেখে বাংলা ও ইংরেজি নাম কুইজ খেলো!"
            )
            else -> listOf(
                "আজকের বয়সভিত্তিক লক্ষ্য: ৫টি নতুন ইংরেজি শব্দের অর্থ ও ১টি সাধারণ জ্ঞান জানো!",
                "আজকের মজা: গণিতের কুইজে ৫/৫ পাওয়ার চেষ্টা করো!",
                "আজকের চ্যালেঞ্জ: আজকের সবগুলো রুটিন কাজ শেষ করে বোনাস তারা জিতো!"
            )
        }
        val dailyTipBn = ageTips[abs(daySeed) % ageTips.size]

        return AgeInfo(
            years = years,
            months = months,
            days = days,
            totalDays = totalDays,
            isBirthdayToday = isBirthdayToday,
            daysUntilNextBirthday = daysUntilBirthday,
            stageTitleBn = stageTitleBn,
            greetingBn = greetingBn,
            birthdayMessageBn = birthdayMessageBn,
            dailyTipBn = dailyTipBn,
            dateKey = dateKey,
            formattedBanglaAge = formattedAge
        )
    }

    /**
     * Generates a daily-changing, age-adapted routine for Junaid Mubin.
     */
    fun getDailyRoutine(ageInfo: AgeInfo, now: Calendar = Calendar.getInstance()): List<DailyRoutineTask> {
        val seed = now.get(Calendar.YEAR) * 366 + now.get(Calendar.DAY_OF_YEAR) + ageInfo.years

        val studySlot1 = when (seed % 3) {
            0 -> DailyRoutineTask("study_alpha", "সকাল ০৯:০০", "বাংলা বর্ণমালা অনুশীলন", "৫টি বর্ণ জোরে জোরে পড়ে শোনাও", "অ", 2, "bangla")
            1 -> DailyRoutineTask("study_alpha", "সকাল ০৯:০০", "ইংরেজি A–Z ফান", "নতুন ৫টি অক্ষর ও শব্দ চেনো", "🅰️", 2, "english")
            else -> DailyRoutineTask("study_alpha", "সকাল ০৯:০০", "আরবি হরফ পড়া", "৫টি হরফ সুন্দর উচ্চারণে বলো", "🕌", 2, "arabic")
        }

        val studySlot2 = when ((seed + ageInfo.months) % 3) {
            0 -> DailyRoutineTask("study_math", "দুপুর ১২:০০", if (ageInfo.years >= 6) "মজার যোগ ও বিয়োগ" else "ছবি গুনে সংখ্যা শেখা", "খেলাচ্ছলে গণিতের ৫টি প্রশ্ন", "🔢", 2, "math")
            1 -> DailyRoutineTask("study_math", "দুপুর ১২:০০", "ছবি দেখে নাম (বাংলা+ইংরেজি)", "নতুন ৫টি ফল বা প্রাণীর নাম বলো", "🖼️", 2, "picture")
            else -> DailyRoutineTask("study_math", "দুপুর ১২:০০", "সাধারণ জ্ঞানের আসর", "আজকের মজার তথ্য জেনে নাও", "🌍", 2, "gk")
        }

        val wordSlot = when ((seed + 1) % 3) {
            0 -> DailyRoutineTask("study_word", "বিকাল ০৪:৩০", "বানান খেলার সময়", "৩টি নতুন শব্দের বানান সাজাও", "🧩", 3, "spelling")
            1 -> DailyRoutineTask("study_word", "বিকাল ০৪:৩০", "Random শব্দের অর্থ", "৫টি নতুন শব্দের অর্থ জানো", "📖", 3, "meanings")
            else -> DailyRoutineTask("study_word", "বিকাল ০৪:৩০", "রঙিন কুইজ চ্যালেঞ্জ", "১টি মজার কুইজ খেলে তারা জিতো", "🎲", 3, "quiz")
        }

        val adabSlot = when (seed % 4) {
            0 -> DailyRoutineTask("evening_adab", "সন্ধ্যা ০৬:৩০", "সালাম ও হাসিমুখ", "বড়দের সালাম দাও ও সুন্দর করে কথা বলো", "🤲", 2, "adab")
            1 -> DailyRoutineTask("evening_adab", "সন্ধ্যা ০৬:৩০", "মা-বাবার জন্য দোয়া", "হাত তুলে মা-বাবার জন্য দোয়া পড়ো", "🌙", 2, "dua")
            2 -> DailyRoutineTask("evening_adab", "সন্ধ্যা ০৬:৩০", "খেলনা গুছিয়ে রাখা", "নিজের খেলনা ও বই জায়গামতো রাখো", "🧸", 2, "adab")
            else -> DailyRoutineTask("evening_adab", "সন্ধ্যা ০৬:৩০", "সত্য কথা ও দয়া", "আজ সবার সাথে ভালো ব্যবহার করো", "💚", 2, "adab")
        }

        val birthdayBonus = if (ageInfo.isBirthdayToday) {
            listOf(
                DailyRoutineTask(
                    "birthday_special",
                    "বিশেষ",
                    "জন্মদিনের শুকরানা! 🎂",
                    "আলহামদুলিল্লাহ বলো ও মা-বাবাকে জড়িয়ে ধরো!",
                    "🎉",
                    5,
                    null
                )
            )
        } else emptyList()

        return birthdayBonus + listOf(
            DailyRoutineTask("morning_dua", "সকাল ০৭:৩০", "ঘুম থেকে ওঠার দোয়া ও ব্রাশ", "বিসমিল্লাহ বলে সুন্দর সকাল শুরু করো", "☀️", 2, "dua"),
            studySlot1,
            studySlot2,
            wordSlot,
            adabSlot,
            DailyRoutineTask("night_dua", "রাত ০৮:৩০", "ঘুমানোর আগের দোয়া", "রাতের দোয়া পড়ে মিষ্টি ঘুমে যাও", "🌟", 2, "dua")
        )
    }

    /**
     * Featured spotlight activity that rotates automatically every day based on age.
     */
    fun getTodaySpotlightTitle(ageInfo: AgeInfo, now: Calendar = Calendar.getInstance()): Triple<String, String, String> {
        val idx = (now.get(Calendar.DAY_OF_YEAR) + ageInfo.years) % 5
        return when (idx) {
            0 -> Triple("বানান শেখা", "আজকের মজার চ্যালেঞ্জ: ৩টি বাংলা ও ইংরেজি বানান সাজাও!", "spelling")
            1 -> Triple("Random শব্দের অর্থ", "আজ ৫টি নতুন বাংলা-ইংরেজি শব্দের অর্থ জানবে?", "meanings")
            2 -> Triple("ছবি দেখে নাম", "রঙিন ছবি দেখে বাংলা আর ইংরেজি নাম বলো!", "picture")
            3 -> Triple("মজার কুইজ", "কুইজ খেলে চকচকে তারা জিতে নাও জুনাইদ!", "quiz")
            else -> Triple("দোয়া ও ইসলামি আদব", "আজ ১টি নতুন দোয়া ও সুন্দর আদব শিখো।", "dua")
        }
    }
}
