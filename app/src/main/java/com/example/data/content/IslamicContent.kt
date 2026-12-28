package com.example.data.content

import com.example.data.model.AdabItem
import com.example.data.model.DuaItem

object IslamicContent {

    val dailyDuas: List<DuaItem> = listOf(
        DuaItem(
            id = "dua_bismillah",
            titleBn = "যেকোনো ভালো কাজের আগে",
            arabic = "بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ",
            pronunciationBn = "বিসমিল্লাহির রাহমানির রাহীম",
            meaningBn = "পরম করুণাময় ও অসীম দয়ালু আল্লাহর নামে শুরু করছি।",
            meaningEn = "In the name of Allah, the Most Gracious, the Most Merciful.",
            emoji = "✨",
            whenToReadBn = "পড়া, খাওয়া ও যেকোনো ভালো কাজ শুরুর আগে"
        ),
        DuaItem(
            id = "dua_eat_before",
            titleBn = "খাবার শুরুর দোয়া",
            arabic = "بِسْمِ اللَّهِ وَعَلَىٰ بَرَكَةِ اللَّهِ",
            pronunciationBn = "বিসমিল্লাহি ওয়া আলা বারাকাতিল্লাহ",
            meaningBn = "আল্লাহর নামে ও আল্লাহর বরকতে শুরু করছি।",
            meaningEn = "In the name of Allah and with the blessings of Allah.",
            emoji = "🍽️",
            whenToReadBn = "খাওয়ার ঠিক আগে ডান হাত ধুয়ে"
        ),
        DuaItem(
            id = "dua_eat_after",
            titleBn = "খাবার শেষের দোয়া",
            arabic = "الْحَمْدُ لِلَّهِ الَّذِي أَطْعَمَنَا وَسَقَانَا وَجَعَلَنَا مُسْلِمِينَ",
            pronunciationBn = "আলহামদুলিল্লাহিল্লাযী আতআমানা ওয়া সাকানা ওয়া জাআলানা মুসলিমীন",
            meaningBn = "সব প্রশংসা আল্লাহর, যিনি আমাদের খাওয়ালেন, পান করালেন এবং মুসলমান বানালেন।",
            meaningEn = "All praise is due to Allah who fed us, gave us drink, and made us Muslims.",
            emoji = "🥣",
            whenToReadBn = "খাওয়া শেষ হলেই"
        ),
        DuaItem(
            id = "dua_knowledge",
            titleBn = "জ্ঞান বৃদ্ধির দোয়া",
            arabic = "رَبِّ زِدْنِي عِلْمًا",
            pronunciationBn = "রব্বি যিদনী ইলমা",
            meaningBn = "হে আমার রব! আমার জ্ঞান বাড়িয়ে দিন।",
            meaningEn = "O my Lord! Increase me in knowledge.",
            emoji = "📖",
            whenToReadBn = "পড়াশোনা শুরু করার আগে"
        ),
        DuaItem(
            id = "dua_parents",
            titleBn = "মা-বাবার জন্য দোয়া",
            arabic = "رَبِّ ارْحَمْهُمَا كَمَا رَبَّيَانِي صَغِيرًا",
            pronunciationBn = "রব্বির হামহুমা কামা রব্বাইয়ানী সাগীরা",
            meaningBn = "হে আমার রব! তাদের প্রতি দয়া করুন যেমন তারা ছোটবেলায় আমাকে আদর করে বড় করেছেন।",
            meaningEn = "My Lord, have mercy upon them as they brought me up when I was small.",
            emoji = "❤️",
            whenToReadBn = "প্রতিদিন নামাজের পর ও রাতে"
        ),
        DuaItem(
            id = "dua_sleep_before",
            titleBn = "ঘুমানোর আগের দোয়া",
            arabic = "اللَّهُمَّ بِاسْمِكَ أَمُوتُ وَأَحْيَا",
            pronunciationBn = "আল্লাহুম্মা বিসমিকা আমূতু ওয়া আহইয়া",
            meaningBn = "হে আল্লাহ! আপনার নামেই আমি ঘুমাচ্ছি এবং জেগে উঠব।",
            meaningEn = "O Allah, in Your name I die and I live.",
            emoji = "🌙",
            whenToReadBn = "রাতে বিছানায় ডান কাত হয়ে শুয়ে"
        ),
        DuaItem(
            id = "dua_wake_up",
            titleBn = "ঘুম থেকে ওঠার দোয়া",
            arabic = "الْحَمْدُ لِلَّهِ الَّذِي أَحْيَانَا بَعْدَ مَا أَمَاتَنَا وَإِلَيْهِ النُّشُورُ",
            pronunciationBn = "আলহামদুলিল্লাহিল্লাযী আহইয়ানা বা'দা মা আমাতানা ওয়া ইলাইহিন নুশূর",
            meaningBn = "সব প্রশংসা আল্লাহর, যিনি ঘুমের পর আমাদের আবার জাগিয়ে দিলেন।",
            meaningEn = "All praise is for Allah who gave us life after death (sleep).",
            emoji = "☀️",
            whenToReadBn = "সকালে ঘুম ভাঙলেই"
        ),
        DuaItem(
            id = "dua_home_out",
            titleBn = "বাড়ি থেকে বের হওয়ার দোয়া",
            arabic = "بِسْمِ اللَّهِ تَوَكَّلْتُ عَلَى اللَّهِ",
            pronunciationBn = "বিসমিল্লাহি তাওয়াক্কালতু আলাল্লাহ",
            meaningBn = "আল্লাহর নামে বের হলাম এবং আল্লাহর ওপর ভরসা করলাম।",
            meaningEn = "In the name of Allah, I place my trust in Allah.",
            emoji = "🚪",
            whenToReadBn = "বাইরে খেলতে বা স্কুলে যাওয়ার সময়"
        ),
        DuaItem(
            id = "dua_salam",
            titleBn = "সালাম দেওয়া",
            arabic = "السَّلَامُ عَلَيْكُمْ وَرَحْمَةُ اللَّهِ",
            pronunciationBn = "আসসালামু আলাইকুম ওয়া রাহমাতুল্লাহ",
            meaningBn = "আপনার ওপর শান্তি ও আল্লাহর রহমত বর্ষিত হোক।",
            meaningEn = "Peace and mercy of Allah be upon you.",
            emoji = "🤝",
            whenToReadBn = "মা-বাবা, বন্ধু বা বড়দের সাথে দেখা হলে"
        ),
        DuaItem(
            id = "dua_sneeze",
            titleBn = "হাঁচি দেওয়ার পর",
            arabic = "الْحَمْدُ لِلَّهِ",
            pronunciationBn = "আলহামদুলিল্লাহ",
            meaningBn = "সব প্রশংসা মহান আল্লাহর জন্য।",
            meaningEn = "All praise is due to Allah.",
            emoji = "🤧",
            whenToReadBn = "হাঁচি দিলে (অন্যজন বলবে: ইয়ারহামুকাল্লাহ)"
        ),
        DuaItem(
            id = "dua_thanks",
            titleBn = "ধন্যবাদ জানানোর দোয়া",
            arabic = "جَزَاكَ اللَّهُ خَيْرًا",
            pronunciationBn = "জাযাকাল্লাহু খাইরান",
            meaningBn = "আল্লাহ আপনাকে উত্তম প্রতিদান দিন।",
            meaningEn = "May Allah reward you with goodness.",
            emoji = "🎁",
            whenToReadBn = "কেউ উপকার করলে বা উপহার দিলে"
        ),
        DuaItem(
            id = "dua_milk",
            titleBn = "দুধ পান করার দোয়া",
            arabic = "اللَّهُمَّ بَارِكْ لَنَا فِيهِ وَزِدْنَا مِنْهُ",
            pronunciationBn = "আল্লাহুম্মা বারিক লানা ফীহি ওয়া যিদনা মিনহু",
            meaningBn = "হে আল্লাহ! এতে আমাদের বরকত দিন এবং আরও বৃদ্ধি করে দিন।",
            meaningEn = "O Allah, bless it for us and give us more of it.",
            emoji = "🥛",
            whenToReadBn = "মিষ্টি দুধ পান করার আগে"
        )
    )

    val islamicAdabList: List<AdabItem> = listOf(
        AdabItem(
            id = "adab_salam",
            titleBn = "হাসিমুখে সালাম দেওয়া",
            titleEn = "Give Salam with a Smile",
            ruleBn = "কারো সাথে দেখা হলেই আগে মিষ্টি হাসি দিয়ে বলো: আসসালামু আলাইকুম।",
            storyTipBn = "নবীজি (সা.) ছোটদেরকেও আগে সালাম দিতেন!",
            emoji = "😊",
            badgeBn = "ভালোবাসার আদব"
        ),
        AdabItem(
            id = "adab_parents",
            titleBn = "মা-বাবার কথা শোনা",
            titleEn = "Obey & Love Parents",
            ruleBn = "মা-বাবা ডাকলে সঙ্গে সঙ্গে সুন্দর করে 'জি মা', 'জি বাবা' বলে সাড়া দাও।",
            storyTipBn = "মায়ের পায়ের নিচে সন্তানের জান্নাত!",
            emoji = "❤️",
            badgeBn = "সেরা আদব"
        ),
        AdabItem(
            id = "adab_right_hand",
            titleBn = "ডান হাতে খাওয়া ও পান করা",
            titleEn = "Eat with the Right Hand",
            ruleBn = "বসে, বিসমিল্লাহ বলে, ডান হাতে আর নিজের সামনে থেকে খাবার খাও।",
            storyTipBn = "খাবার কখনো নষ্ট করবে না, শেষ হলে আলহামদুলিল্লাহ বলবে।",
            emoji = "🍽️",
            badgeBn = "খাওয়ার আদব"
        ),
        AdabItem(
            id = "adab_truth",
            titleBn = "সবসময় সত্য কথা বলা",
            titleEn = "Always Speak the Truth",
            ruleBn = "ভুল হয়ে গেলেও মিথ্যা বলো না। সত্য বললে আল্লাহ খুশি হন।",
            storyTipBn = "নবীজি (সা.)-কে সবাই আল-আমীন বা সত্যবাদী বলত।",
            emoji = "💎",
            badgeBn = "সততার আদব"
        ),
        AdabItem(
            id = "adab_clean",
            titleBn = "পরিষ্কার-পরিচ্ছন্ন থাকা",
            titleEn = "Stay Clean & Tidy",
            ruleBn = "সকালে ও রাতে দাঁত ব্রাশ করো, হাত ধোও এবং ময়লা নির্দিষ্ট ঝুড়িতে ফেলো।",
            storyTipBn = "পরিষ্কার-পরিচ্ছন্নতা ঈমানের অর্ধেক!",
            emoji = "🧼",
            badgeBn = "সুন্নত আদব"
        ),
        AdabItem(
            id = "adab_elders",
            titleBn = "বড়দের সম্মান ও ছোটদের স্নেহ",
            titleEn = "Respect Elders, Love Youngers",
            ruleBn = "দাদা-দাদি, নানা-নানি ও শিক্ষকদের সাথে নরম সুরে ও সম্মানের সাথে কথা বলো।",
            storyTipBn = "ছোট ভাই-বোন ও বন্ধুদের সাথে রাগ করো না, আদর করো।",
            emoji = "🤝",
            badgeBn = "সম্মানের আদব"
        ),
        AdabItem(
            id = "adab_share",
            titleBn = "খেলনা ও খাবার শেয়ার করা",
            titleEn = "Sharing is Caring",
            ruleBn = "বন্ধুরা আসলে নিজের খেলনা ও খাবার ভাগ করে নিলে সবাই আনন্দ পায়।",
            storyTipBn = "যার ভেতর ভালোবাসা আছে, সে অন্যের সাথে ভাগ করে নেয়।",
            emoji = "🧸",
            badgeBn = "বন্ধুত্বের আদব"
        ),
        AdabItem(
            id = "adab_kind_animals",
            titleBn = "পশু-পাখিকে ভালোবাসা",
            titleEn = "Be Kind to Animals",
            ruleBn = "বিড়াল, পাখি বা কোনো প্রাণীকে কষ্ট দিও না। পারলে পানি বা খাবার দাও।",
            storyTipBn = "আল্লাহর সব সৃষ্টিকে ভালোবাসা অনেক বড় সওয়াব।",
            emoji = "🐱",
            badgeBn = "দয়ার আদব"
        ),
        AdabItem(
            id = "adab_knock",
            titleBn = "অনুমতি নিয়ে ঘরে ঢোকা",
            titleEn = "Ask Permission Before Entering",
            ruleBn = "অন্যের ঘরে ঢোকার আগে দরজায় আস্তে টোকা দাও ও সালাম দিয়ে ভেতরে যাও।",
            storyTipBn = "এটি খুব ভদ্র ও স্মার্ট বাচ্চাদের অভ্যাস।",
            emoji = "🚪",
            badgeBn = "ভদ্রতার আদব"
        ),
        AdabItem(
            id = "adab_sorry_thanks",
            titleBn = "ধন্যবাদ ও মাফ চাওয়া",
            titleEn = "Say Thanks & Sorry",
            ruleBn = "কেউ কিছু দিলে বলো জাযাকাল্লাহ/ধন্যবাদ, আর ভুল হলে বলো সরি/মাফ করুন।",
            storyTipBn = "মিষ্টি দুটো কথা মনকে খুব সুন্দর করে দেয়।",
            emoji = "🌸",
            badgeBn = "মিষ্টি কথার আদব"
        ),
        AdabItem(
            id = "adab_mosque",
            titleBn = "মসজিদের আদব",
            titleEn = "Mosque Manners",
            ruleBn = "মসজিদে ডান পা দিয়ে ঢোকো, চুপচাপ শান্ত হয়ে বসো ও দৌড়াদৌড়ি করো না।",
            storyTipBn = "মসজিদ হলো আল্লাহর পবিত্র ঘর।",
            emoji = "🕌",
            badgeBn = "ইবাদতের আদব"
        ),
        AdabItem(
            id = "adab_sleep",
            titleBn = "তাড়াতাড়ি ঘুমানো ও ভোরে ওঠা",
            titleEn = "Sleep Early, Wake Fresh",
            ruleBn = "রাতে দোয়া পড়ে ডান কাত হয়ে ঘুমাও এবং সকালে হাসিমুখে ফজর/সকাল শুরু করো।",
            storyTipBn = "ভালো ঘুম তোমাকে দিনভর চটপটে ও বুদ্ধিমান রাখে।",
            emoji = "🌟",
            badgeBn = "সুস্থতার আদব"
        )
    )
}
