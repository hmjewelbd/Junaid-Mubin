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
            id = "dua_eat_forgot",
            titleBn = "খাওয়ার শুরুতে বিসমিল্লাহ ভুলে গেলে",
            arabic = "بِسْمِ اللَّهِ أَوَّلَهُ وَآخِرَهُ",
            pronunciationBn = "বিসমিল্লাহি আওয়ালাহু ওয়া আখিরাহু",
            meaningBn = "এর শুরুতে এবং শেষে আল্লাহর নামে।",
            meaningEn = "In the name of Allah at the beginning and the end.",
            emoji = "🙏",
            whenToReadBn = "খাওয়ার মাঝখানে মনে পড়লেই"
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
            id = "dua_home_in",
            titleBn = "বাড়িতে প্রবেশের দোয়া",
            arabic = "اللَّهُمَّ إِنِّي أَسْأَلُكَ خَيْرَ الْمَوْلَجِ وَخَيْرَ الْمَخْرَجِ",
            pronunciationBn = "আল্লাহুম্মা ইন্নী আসআলুকা খাইরাল মাওলাজি ওয়া খাইরাল মাখরাজি",
            meaningBn = "হে আল্লাহ! আমি আপনার কাছে কল্যাণময় প্রবেশ ও কল্যাণময় প্রস্থান চাই।",
            meaningEn = "O Allah, I ask You for the best entering and the best exiting.",
            emoji = "🏠",
            whenToReadBn = "বাড়িতে ঢুকে সালাম দিয়ে"
        ),
        DuaItem(
            id = "dua_toilet_in",
            titleBn = "ওয়াশরুমে প্রবেশের দোয়া",
            arabic = "اللَّهُمَّ إِنِّي أَعُوذُ بِكَ مِنَ الْخُبُثِ وَالْخَبَائِثِ",
            pronunciationBn = "আল্লাহুম্মা ইন্নী আউযু বিকা মিনাল খুবুসি ওয়াল খাবায়িস",
            meaningBn = "হে আল্লাহ! আমি সব খারাপ ও অপবিত্রতা থেকে আপনার আশ্রয় চাই।",
            meaningEn = "O Allah, I seek refuge in You from all evil.",
            emoji = "🚿",
            whenToReadBn = "বাম পা দিয়ে ওয়াশরুমে ঢোকার আগে"
        ),
        DuaItem(
            id = "dua_toilet_out",
            titleBn = "ওয়াশরুম থেকে বের হওয়ার দোয়া",
            arabic = "غُفْرَانَكَ",
            pronunciationBn = "গুফরানাকা",
            meaningBn = "হে আল্লাহ! আমি আপনার ক্ষমা প্রার্থনা করছি।",
            meaningEn = "I seek Your forgiveness, O Allah.",
            emoji = "🧼",
            whenToReadBn = "ডান পা দিয়ে বের হয়ে"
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
        ),
        DuaItem(
            id = "dua_mirror",
            titleBn = "আয়না দেখার দোয়া",
            arabic = "اللَّهُمَّ أَنْتَ حَسَّنْتَ خَلْقِي فَحَسِّنْ خُلُقِي",
            pronunciationBn = "আল্লাহুম্মা আনতা হাসসানতা খালকী ফাহাসসিন খুলুকী",
            meaningBn = "হে আল্লাহ! আপনি যেমন আমার চেহারা সুন্দর করেছেন, আমার চরিত্রও সুন্দর করে দিন।",
            meaningEn = "O Allah, as You made my appearance good, make my character good too.",
            emoji = "🪞",
            whenToReadBn = "আয়নায় নিজের সুন্দর মুখ দেখে"
        ),
        DuaItem(
            id = "dua_rain",
            titleBn = "বৃষ্টির দোয়া",
            arabic = "اللَّهُمَّ صَيِّبًا نَافِعًا",
            pronunciationBn = "আল্লাহুম্মা সাইয়িবান নাফিআ",
            meaningBn = "হে আল্লাহ! আমাদের জন্য উপকারী বৃষ্টি বর্ষণ করুন।",
            meaningEn = "O Allah, make it a beneficial rain.",
            emoji = "🌧️",
            whenToReadBn = "আকাশ থেকে বৃষ্টি নামলে"
        ),
        DuaItem(
            id = "dua_travel",
            titleBn = "যানবাহনে ওঠার দোয়া",
            arabic = "سُبْحَانَ الَّذِي سَخَّرَ لَنَا هَٰذَا وَمَا كُنَّا لَهُ مُقْرِنِينَ",
            pronunciationBn = "সুবহানাল্লাযী সাখখারা লানা হাযা ওয়া মা কুন্না লাহু মুকরিনীন",
            meaningBn = "পবিত্র সেই আল্লাহ যিনি এটি আমাদের জন্য বশীভূত করে দিয়েছেন।",
            meaningEn = "Glory be to Him who has placed this vehicle at our service.",
            emoji = "🚗",
            whenToReadBn = "গাড়ি, বাস বা নৌকায় উঠে"
        ),
        DuaItem(
            id = "dua_mosque_in",
            titleBn = "মসজিদে প্রবেশের দোয়া",
            arabic = "اللَّهُمَّ افْتَحْ لِي أَبْوَابَ رَحْمَتِكَ",
            pronunciationBn = "আল্লাহুম্মাফতাহ লী আবওয়াবা রাহমাতিক",
            meaningBn = "হে আল্লাহ! আমার জন্য আপনার রহমতের দরজা খুলে দিন।",
            meaningEn = "O Allah, open for me the doors of Your mercy.",
            emoji = "🕌",
            whenToReadBn = "ডান পা দিয়ে মসজিদে ঢুকে"
        ),
        DuaItem(
            id = "dua_mosque_out",
            titleBn = "মসজিদ থেকে বের হওয়ার দোয়া",
            arabic = "اللَّهُمَّ إِنِّي أَسْأَلُكَ مِنْ فَضْلِكَ",
            pronunciationBn = "আল্লাহুম্মা ইন্নী আসআলুকা মিন ফাদলিক",
            meaningBn = "হে আল্লাহ! আমি আপনার অনুগ্রহ প্রার্থনা করছি।",
            meaningEn = "O Allah, I ask You from Your bounty.",
            emoji = "🌟",
            whenToReadBn = "বাম পা দিয়ে মসজিদ থেকে বের হয়ে"
        ),
        DuaItem(
            id = "dua_new_clothes",
            titleBn = "নতুন জামা পরার দোয়া",
            arabic = "الْحَمْدُ لِلَّهِ الَّذِي كَسَانِي هَٰذَا",
            pronunciationBn = "আলহামদুলিল্লাহিল্লাযী কাসানী হাযা",
            meaningBn = "সব প্রশংসা আল্লাহর, যিনি আমাকে এই সুন্দর পোশাক পরালেন।",
            meaningEn = "All praise is for Allah who clothed me with this.",
            emoji = "👕",
            whenToReadBn = "নতুন জামা বা ঈদের কাপড় পরলে"
        ),
        DuaItem(
            id = "dua_anger",
            titleBn = "রাগ বা ভয় লাগলে",
            arabic = "أَعُوذُ بِاللَّهِ مِنَ الشَّيْطَانِ الرَّجِيمِ",
            pronunciationBn = "আউযু বিল্লাহি মিনাশ শাইতানির রাজীম",
            meaningBn = "আমি বিতাড়িত শয়তান থেকে আল্লাহর আশ্রয় চাইছি।",
            meaningEn = "I seek refuge in Allah from the accursed Shaytan.",
            emoji = "🕊️",
            whenToReadBn = "রাগ উঠে গেলে বা ভয় লাগলে"
        ),
        DuaItem(
            id = "dua_istighfar",
            titleBn = "ছোট্ট ইস্তেগফার (ক্ষমা চাওয়া)",
            arabic = "أَسْتَغْفِرُ اللَّهَ الْعَظِيمَ",
            pronunciationBn = "আস্তাগফিরুল্লাহাল আযীম",
            meaningBn = "আমি মহান আল্লাহর কাছে ক্ষমা প্রার্থনা করছি।",
            meaningEn = "I seek forgiveness from Allah, the Almighty.",
            emoji = "💚",
            whenToReadBn = "ভুল হয়ে গেলে বা সবসময়"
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
        ),
        AdabItem(
            id = "adab_drink_water",
            titleBn = "বসে ৩ শ্বাসে পানি পান",
            titleEn = "Drink Water Sitting Down",
            ruleBn = "দাঁড়িয়ে নয়, বসে বিসমিল্লাহ বলে ৩ চুমুকে ধীরে ধীরে পানি পান করো।",
            storyTipBn = "এটি আমাদের প্রিয় নবীজি (সা.)-এর সুন্দর সুন্নত!",
            emoji = "💧",
            badgeBn = "পানির আদব"
        ),
        AdabItem(
            id = "adab_sneeze_yawn",
            titleBn = "হাঁচি ও হাই তোলার আদব",
            titleEn = "Cover Mouth When Sneezing",
            ruleBn = "হাঁচি বা হাই এলে মুখে হাত/রুমাল দাও, হাঁচির পর আলহামদুলিল্লাহ বলো।",
            storyTipBn = "এতে অন্য বন্ধুদের অসুখ ছড়ায় না এবং তুমি ভদ্র দেখাও।",
            emoji = "🤧",
            badgeBn = "স্বাস্থ্য আদব"
        ),
        AdabItem(
            id = "adab_listen_quiet",
            titleBn = "কথার মাঝে বাধা না দেওয়া",
            titleEn = "Do Not Interrupt",
            ruleBn = "বড়রা কথা বললে মনোযোগ দিয়ে শোনো, মাঝখানে চিৎকার করে কথা বলো না।",
            storyTipBn = "আগে শোনা, তারপর সুন্দর করে বলা হলো বুদ্ধিমানের কাজ।",
            emoji = "👂",
            badgeBn = "কথার আদব"
        ),
        AdabItem(
            id = "adab_no_waste_food",
            titleBn = "খাবার ও পানি অপচয় না করা",
            titleEn = "Never Waste Food or Water",
            ruleBn = "থালায় যতটুকু খেতে পারবে ততটুকুই নাও এবং ব্রাশ করার সময় কল বন্ধ রাখো।",
            storyTipBn = "আল্লাহ অপচয়কারীকে পছন্দ করেন না।",
            emoji = "🍚",
            badgeBn = "শুকরিয়ার আদব"
        ),
        AdabItem(
            id = "adab_anger_control",
            titleBn = "রাগ নিয়ন্ত্রণ করা",
            titleEn = "Control Your Anger",
            ruleBn = "রাগ উঠলে জোরে চিৎকার না করে আউযুবিল্লাহ পড়ো, পানি খাও ও শান্ত হয়ে বসো।",
            storyTipBn = "যে রাগ সামলাতে পারে, সেই আসল শক্তিশালী ও হিরো!",
            emoji = "🕊️",
            badgeBn = "ধৈর্যের আদব"
        ),
        AdabItem(
            id = "adab_books_respect",
            titleBn = "বই ও কুরআনের আদব",
            titleEn = "Respect Books & Quran",
            ruleBn = "কুরআন ও পড়ার বই কখনো মাটিতে রেখো না, পাতা ছিঁড়ো না ও গুছিয়ে রাখো।",
            storyTipBn = "বই হলো আমাদের সবচেয়ে ভালো বন্ধু।",
            emoji = "📚",
            badgeBn = "পড়ার আদব"
        ),
        AdabItem(
            id = "adab_neighbors",
            titleBn = "প্রতিবেশীর সাথে ভালো ব্যবহার",
            titleEn = "Be Kind to Neighbors",
            ruleBn = "পাশের বাসার সবাইকে সালাম দাও, জোরে শব্দ করে কষ্ট দিও না।",
            storyTipBn = "ভালো প্রতিবেশী হলে সবার জীবন আনন্দে ভরে ওঠে।",
            emoji = "🏡",
            badgeBn = "সমাজের আদব"
        ),
        AdabItem(
            id = "adab_self_work",
            titleBn = "নিজের কাজ নিজে করা",
            titleEn = "Do Your Own Tasks",
            ruleBn = "খেলনা, জুতা ও কাপড় নির্দিষ্ট জায়গায় নিজের হাতেই গুছিয়ে রাখো।",
            storyTipBn = "ছোট থেকেই স্বাবলম্বী হলে মা-বাবা অনেক খুশি হন!",
            emoji = "🎒",
            badgeBn = "স্মার্ট আদব"
        ),
        AdabItem(
            id = "adab_no_mock",
            titleBn = "কাউকে নিয়ে ঠাট্টা না করা",
            titleEn = "Never Tease Others",
            ruleBn = "কোনো বন্ধুর নাম বিকৃত করো না বা কাউকে দেখে হেসো না।",
            storyTipBn = "মিষ্টি কথা বলা হলো একটি বড় সদকা বা দান!",
            emoji = "💛",
            badgeBn = "দয়ার আদব"
        ),
        AdabItem(
            id = "adab_soft_voice",
            titleBn = "নরম ও মিষ্টি সুরে কথা",
            titleEn = "Speak Softly",
            ruleBn = "ঘরে বা বাইরে চিৎকার করে কথা বলো না, সবসময় শান্ত ও ভদ্র কণ্ঠে বলো।",
            storyTipBn = "সবার সাথে মিষ্টি করে কথা বললে সবাই তোমাকে ভালোবাসবে।",
            emoji = "🎶",
            badgeBn = "আচরণের আদব"
        ),
        AdabItem(
            id = "adab_greet_guests",
            titleBn = "মেহমানকে সম্মান করা",
            titleEn = "Welcome Guests Warmly",
            ruleBn = "বাসায় মেহমান এলে হাসিমুখে সালাম দাও ও পানি দিতে সাহায্য করো।",
            storyTipBn = "মেহমান আল্লাহর রহমত নিয়ে আসেন।",
            emoji = "🫖",
            badgeBn = "অতিথির আদব"
        ),
        AdabItem(
            id = "adab_thankful_heart",
            titleBn = "প্রতিদিন আলহামদুলিল্লাহ বলা",
            titleEn = "Always Be Grateful",
            ruleBn = "ভালো কিছু পেলেই বা সুস্থ থাকলেই বলো: আলহামদুলিল্লাহ।",
            storyTipBn = "কৃতজ্ঞ হলে আল্লাহ আরও অনেক সুন্দর নেয়ামত দান করেন।",
            emoji = "🤲",
            badgeBn = "ইমানি আদব"
        )
    )
}
