package com.example.data.content

import com.example.data.model.QuizQuestion
import com.example.data.model.QuizTopic

/**
 * Rich static pool of 100+ handcrafted, kid-friendly bilingual quizzes
 * working 100% offline. Combined with QuizGenerator's dynamic builders,
 * the app provides hundreds of unique questions plus endless random play!
 */
object CuratedQuizBank {

    val bank: List<QuizQuestion> = buildList {
        // 1. General Knowledge & Nature (24 questions)
        add(q("বাংলাদেশের জাতীয় ফুল কোনটি?", "🪷", listOf("শাপলা", "গোলাপ", "জবা", "বেলি"), 0, QuizTopic.MIX))
        add(q("বাংলাদেশের জাতীয় ফল কোনটি?", "🍈", listOf("আম", "কাঁঠাল", "লিচু", "কলা"), 1, QuizTopic.MIX))
        add(q("বাংলাদেশের জাতীয় পাখি কোনটি?", "🐦", listOf("কাক", "টিয়া", "দোয়েল", "কবুতর"), 2, QuizTopic.MIX))
        add(q("বাংলাদেশের জাতীয় পশু কোনটি?", "🐯", listOf("রয়েল বেঙ্গল টাইগার", "সিংহ", "হাতি", "হরিণ"), 0, QuizTopic.MIX))
        add(q("বাংলাদেশের জাতীয় মাছ কোনটি?", "🐟", listOf("রুই", "কাতলা", "ইলিশ", "পাঙ্গাশ"), 2, QuizTopic.MIX))
        add(q("রংধনুতে কয়টি রঙ থাকে?", "🌈", listOf("৫টি", "৬টি", "৭টি", "৮টি"), 2, QuizTopic.MIX))
        add(q("সূর্য কোন দিকে ওঠে?", "☀️", listOf("পশ্চিম", "পূর্ব", "উত্তর", "দক্ষিণ"), 1, QuizTopic.MIX))
        add(q("সপ্তাহে কয়টি দিন?", "📅", listOf("৫ দিন", "৬ দিন", "৭ দিন", "১০ দিন"), 2, QuizTopic.MIX))
        add(q("এক বছরে কয়টি মাস?", "🗓️", listOf("১০ মাস", "১১ মাস", "১২ মাস", "১৪ মাস"), 2, QuizTopic.MIX))
        add(q("কোন দিনটি মুসলমানদের জুমার দিন?", "🕌", listOf("সোমবার", "বুধবার", "শুক্রবার", "রবিবার"), 2, QuizTopic.ISLAMIC))
        add(q("রাতে আকাশে কোনটি আলো দেয়?", "🌙", listOf("চাঁদ ও তারা", "সূর্য", "মেঘ", "বাতাস"), 0, QuizTopic.MIX))
        add(q("আমাদের শরীরের কোন অঙ্গ দিয়ে দেখি?", "👀", listOf("কান", "চোখ", "নাক", "হাত"), 1, QuizTopic.MIX))
        add(q("কোন অঙ্গ দিয়ে আমরা গান ও কথা শুনি?", "👂", listOf("চোখ", "কান", "জিভ", "পা"), 1, QuizTopic.MIX))
        add(q("কোন অঙ্গ দিয়ে গন্ধ শুঁকি?", "👃", listOf("নাক", "দাঁত", "চুল", "হাত"), 0, QuizTopic.MIX))
        add(q("একটি মানুষের কয়টি হাত?", "✋", listOf("১টি", "২টি", "৩টি", "৪টি"), 1, QuizTopic.MATH))
        add(q("মৌমাছি কী তৈরি করে?", "🐝", listOf("দুধ", "মধু", "তেল", "পানি"), 1, QuizTopic.MIX))
        add(q("কোন প্রাণীটি সবচেয়ে লম্বা গলার?", "🦒", listOf("হাতি", "জিরাফ", "সিংহ", "খরগোশ"), 1, QuizTopic.PICTURE))
        add(q("কোন প্রাণীটিকে মরুভূমির জাহাজ বলে?", "🐪", listOf("ঘোড়া", "উট", "গরু", "ভেড়া"), 1, QuizTopic.PICTURE))
        add(q("কোন পাখিটি বরফে থাকে ও সাঁতার কাটে?", "🐧", listOf("পেঙ্গুইন", "ঈগল", "টিয়া", "কাক"), 0, QuizTopic.PICTURE))
        add(q("কোন ফলের রঙ হলুদ ও লম্বা?", "🍌", listOf("আপেল", "কলা", "আঙুর", "তরমুজ"), 1, QuizTopic.PICTURE))
        add(q("গাছ আমাদের কী দেয়?", "🌳", listOf("অক্সিজেন ও ছায়া", "গাড়ি", "প্লাস্টিক", "ইট"), 0, QuizTopic.MIX))
        add(q("কোন রঙটি আকাশ ও সাগরের?", "🔵", listOf("লাল", "নীল", "হলুদ", "বেগুনি"), 1, QuizTopic.MIX))
        add(q("কোন রঙটি গাছের পাতার?", "🟢", listOf("সবুজ", "কালো", "গোলাপি", "সাদা"), 0, QuizTopic.MIX))
        add(q("কোন যানটি আকাশে ওড়ে?", "✈️", listOf("নৌকা", "বাস", "উড়োজাহাজ", "সাইকেল"), 2, QuizTopic.PICTURE))

        // 2. Islamic Duas, Prophets & Adab (24 questions)
        add(q("যে কোনো ভালো কাজ শুরুর আগে কী বলি?", "✨", listOf("বিসমিল্লাহ", "গুড বাই", "থাক", "না"), 0, QuizTopic.ISLAMIC))
        add(q("খাওয়া শেষ হলে কী বলতে হয়?", "🥣", listOf("আলহামদুলিল্লাহ", "সুবহানাল্লাহ", "মাশাআল্লাহ", "ইনশাআল্লাহ"), 0, QuizTopic.ISLAMIC))
        add(q("কারো সাথে দেখা হলে প্রথমে কী বলবো?", "🤝", listOf("আসসালামু আলাইকুম", "হাই", "চলো", "যাও"), 0, QuizTopic.ISLAMIC))
        add(q("জ্ঞান বৃদ্ধির দোয়া কোনটি?", "📖", listOf("রব্বি যিদনী ইলমা", "গুফরানাকা", "আলহামদুলিল্লাহ", "ইন্নালিল্লাহ"), 0, QuizTopic.ISLAMIC))
        add(q("ওয়াশরুম থেকে বের হয়ে কী বলি?", "🧼", listOf("গুফরানাকা", "রব্বি যিদনী ইলমা", "সালাম", "আমিন"), 0, QuizTopic.ISLAMIC))
        add(q("হাঁচি দেওয়ার পর কী বলতে হয়?", "🤧", listOf("আলহামদুলিল্লাহ", "সরি", "ওকে", "বিসমিল্লাহ"), 0, QuizTopic.ISLAMIC))
        add(q("কেউ উপহার বা সাহায্য করলে কী বলবো?", "🎁", listOf("জাযাকাল্লাহু খাইরান", "থাক", "এখন না", "বাই"), 0, QuizTopic.ISLAMIC))
        add(q("কোন হাতে খাবার খাওয়া সুন্নত?", "🍽️", listOf("ডান হাত", "বাম হাত", "যেকোনো হাত", "দাঁড়িয়ে"), 0, QuizTopic.ISLAMIC))
        add(q("পানি কীভাবে পান করতে হয়?", "💧", listOf("বসে ৩ চুমুকে", "দাঁড়িয়ে", "দৌড়ে", "শুয়ে"), 0, QuizTopic.ISLAMIC))
        add(q("মসজিদে কোন পা দিয়ে ঢুকতে হয়?", "🕌", listOf("ডান পা", "বাম পা", "লাফ দিয়ে", "দৌড়ে"), 0, QuizTopic.ISLAMIC))
        add(q("ওয়াশরুমে কোন পা দিয়ে ঢুকতে হয়?", "🚿", listOf("ডান পা", "বাম পা", "দুই পা", "হাঁটু গেড়ে"), 1, QuizTopic.ISLAMIC))
        add(q("আমাদের সর্বশেষ নবীজির নাম কী?", "💚", listOf("হযরত মুহাম্মদ (সা.)", "হযরত নূহ (আ.)", "হযরত ইউসুফ (আ.)", "হযরত দাউদ (আ.)"), 0, QuizTopic.ISLAMIC))
        add(q("মুসলমানদের পবিত্র গ্রন্থের নাম কী?", "📖", listOf("কুরআন মাজীদ", "গল্পের বই", "খাতা", "ক্যালেন্ডার"), 0, QuizTopic.ISLAMIC))
        add(q("দিনে কয় ওয়াক্ত নামাজ ফরজ?", "🕌", listOf("৩ ওয়াক্ত", "৪ ওয়াক্ত", "৫ ওয়াক্ত", "৬ ওয়াক্ত"), 2, QuizTopic.ISLAMIC))
        add(q("মায়ের পায়ের নিচে সন্তানের কী?", "❤️", listOf("জান্নাত", "খেলনা", "বাড়ি", "গাড়ি"), 0, QuizTopic.ISLAMIC))
        add(q("পরিষ্কার-পরিচ্ছন্নতা কিসের অর্ধেক?", "🧼", listOf("ঈমানের", "খেলার", "ঘুমের", "কাজের"), 0, QuizTopic.ISLAMIC))
        add(q("সবসময় কেমন কথা বলতে হয়?", "💎", listOf("সত্য কথা", "মিথ্যা কথা", "চিৎকার করে", "রাগী কথা"), 0, QuizTopic.ISLAMIC))
        add(q("ভুল হয়ে গেলে আল্লাহর কাছে কী বলবো?", "🤲", listOf("আস্তাগফিরুল্লাহ", "বাই", "না", "ভুলে যাও"), 0, QuizTopic.ISLAMIC))
        add(q("কোনটি ভালো আদব?", "😊", listOf("বড়দের সম্মান করা", "রাগ দেখানো", "খেলনা ছোড়া", "মিথ্যা বলা"), 0, QuizTopic.ISLAMIC))
        add(q("মসজিদের ভেতরে কী করা উচিত?", "🕌", listOf("শান্ত হয়ে বসা", "দৌড়াদৌড়ি করা", "চিৎকার করা", "খেলা করা"), 0, QuizTopic.ISLAMIC))
        add(q("ঘুমানোর আগে কোন কাত হয়ে শোয়া সুন্নত?", "🌙", listOf("ডান কাত", "বাম কাত", "দাঁড়িয়ে", "বসে"), 0, QuizTopic.ISLAMIC))
        add(q("অন্যের ঘরে ঢোকার আগে কী করতে হবে?", "🚪", listOf("টোকা ও সালাম দেওয়া", "হঠাৎ ঢোকা", "দরজা ধাক্কা দেওয়া", "চিৎকার করা"), 0, QuizTopic.ISLAMIC))
        add(q("নতুন জামা পরলে কী বলি?", "👕", listOf("আলহামদুলিল্লাহ", "গুড নাইট", "ওহ", "না"), 0, QuizTopic.ISLAMIC))
        add(q("রাগ উঠলে কোনটি পড়া ভালো?", "🕊️", listOf("আউযুবিল্লাহ", "চিৎকার", "ঝগড়া", "কান্না"), 0, QuizTopic.ISLAMIC))

        // 3. Bangla Alphabet & Word Sense (16 questions)
        add(q("স্বরবর্ণ কয়টি?", "অ", listOf("৯টি", "১০টি", "১১টি", "১২টি"), 2, QuizTopic.BANGLA))
        add(q("ব্যঞ্জনবর্ণ কয়টি?", "ক", listOf("৩৬টি", "৩৮টি", "৩৯টি", "৪০টি"), 2, QuizTopic.BANGLA))
        add(q("বাংলা বর্ণমালায় মোট বর্ণ কয়টি?", "অ ক", listOf("৪৫টি", "৪৮টি", "৫০টি", "৫২টি"), 2, QuizTopic.BANGLA))
        add(q("‘অ’ দিয়ে কোন শব্দ হয়?", "🐍", listOf("অজগর", "আম", "ইঁদুর", "উট"), 0, QuizTopic.BANGLA))
        add(q("‘আ’ দিয়ে কোন রসালো ফল হয়?", "🥭", listOf("আম", "কলা", "আপেল", "লেবু"), 0, QuizTopic.BANGLA))
        add(q("‘ক’-এর পর কোন বর্ণ আসে?", "ক → ?", listOf("গ", "খ", "ঘ", "ঙ"), 1, QuizTopic.BANGLA))
        add(q("‘চ’ দিয়ে কোনটি আকাশে ওঠে?", "🌙", listOf("চাঁদ", "মাছ", "বই", "ফুল"), 0, QuizTopic.BANGLA))
        add(q("‘ব’ দিয়ে কী পড়ি?", "📚", listOf("বই", "আম", "কলা", "ঘড়ি"), 0, QuizTopic.BANGLA))
        add(q("‘ফ’ দিয়ে বাগানে কী ফোটে?", "🌸", listOf("ফুল", "গাছ", "মাছ", "নৌকা"), 0, QuizTopic.BANGLA))
        add(q("‘ম’ দিয়ে কোনটি পানিতে সাঁতরে বেড়ায়?", "🐟", listOf("মাছ", "পাখি", "বাঘ", "হাতি"), 0, QuizTopic.BANGLA))
        add(q("‘শ’ দিয়ে আমাদের জাতীয় ফুল?", "🪷", listOf("শাপলা", "গোলাপ", "পদ্ম", "বেলি"), 0, QuizTopic.BANGLA))
        add(q("‘স’ দিয়ে সকালে পূর্ব দিকে ওঠে কোনটি?", "☀️", listOf("সূর্য", "চাঁদ", "তারা", "রংধনু"), 0, QuizTopic.BANGLA))
        add(q("‘ন’ দিয়ে নদীতে কী চলে?", "⛵", listOf("নৌকা", "গাড়ি", "বিমান", "ঘোড়া"), 0, QuizTopic.BANGLA))
        add(q("‘হ’ দিয়ে বড় প্রাণী কোনটি?", "🐘", listOf("হাতি", "বিড়াল", "খরগোশ", "ইঁদুর"), 0, QuizTopic.BANGLA))
        add(q("‘ই’ দিয়ে ছোট প্রাণী?", "🐭", listOf("ইঁদুর", "উট", "ঈগল", "ঘোড়া"), 0, QuizTopic.BANGLA))
        add(q("‘ত’ দিয়ে রাতে ঝিকিমিকি করে?", "⭐", listOf("তারা", "থালা", "ধান", "বই"), 0, QuizTopic.BANGLA))

        // 4. English Phonics & Vocabulary (16 questions)
        add(q("ইংরেজি বর্ণমালায় কয়টি Letter আছে?", "A–Z", listOf("২৪টি", "২৫টি", "২৬টি", "২৮টি"), 2, QuizTopic.ENGLISH))
        add(q("Vowel কয়টি? (A, E, I, O, U)", "🅰️", listOf("৩টি", "৪টি", "৫টি", "৬টি"), 2, QuizTopic.ENGLISH))
        add(q("A এর পর কোন Letter আসে?", "A → ?", listOf("C", "B", "D", "E"), 1, QuizTopic.ENGLISH))
        add(q("‘Apple’ এর বাংলা অর্থ কী?", "🍎", listOf("কলা", "আপেল", "আম", "কমলা"), 1, QuizTopic.MEANING))
        add(q("‘Book’ মানে কী?", "📚", listOf("কলম", "খাতা", "বই", "ব্যাগ"), 2, QuizTopic.MEANING))
        add(q("‘Water’ এর অর্থ কী?", "💧", listOf("দুধ", "মধু", "পানি", "জুস"), 2, QuizTopic.MEANING))
        add(q("‘Sun’ মানে কী?", "☀️", listOf("চাঁদ", "তারা", "সূর্য", "মেঘ"), 2, QuizTopic.MEANING))
        add(q("‘Cat’ এর বাংলা কী?", "🐱", listOf("বিড়াল", "কুকুর", "বাঘ", "সিংহ"), 0, QuizTopic.MEANING))
        add(q("‘Happy’ মানে কী?", "😄", listOf("খুশি", "দুঃখী", "রাগী", "ঘুমন্ত"), 0, QuizTopic.MEANING))
        add(q("‘Mother’ মানে কী?", "❤️", listOf("বাবা", "মা", "ভাই", "বোন"), 1, QuizTopic.MEANING))
        add(q("‘Father’ মানে কী?", "👨‍👦", listOf("মা", "বাবা", "দাদা", "মামা"), 1, QuizTopic.MEANING))
        add(q("‘Friend’ মানে কী?", "🤝", listOf("বন্ধু", "শিক্ষক", "শিশু", "পাখি"), 0, QuizTopic.MEANING))
        add(q("‘Bird’ এর বাংলা কী?", "🐦", listOf("মাছ", "পাখি", "ফুল", "গাছ"), 1, QuizTopic.MEANING))
        add(q("‘Flower’ মানে কী?", "🌸", listOf("পাতা", "গাছ", "ফুল", "নদী"), 2, QuizTopic.MEANING))
        add(q("‘Milk’ মানে কী?", "🥛", listOf("পানি", "দুধ", "মধু", "ভাত"), 1, QuizTopic.MEANING))
        add(q("‘School’ এর অর্থ?", "🎒", listOf("বাড়ি", "বিদ্যালয়", "বাজার", "পার্ক"), 1, QuizTopic.MEANING))

        // 5. Math Shapes, Logic & Numbers (16 questions)
        add(q("বৃত্ত (Circle) দেখতে কেমন?", "⭕", listOf("গোল", "তিন কোণা", "চার কোণা", "লম্বা"), 0, QuizTopic.MATH))
        add(q("ত্রিভুজ (Triangle)-এর কয়টি কোণ?", "🔺", listOf("২টি", "৩টি", "৪টি", "৫টি"), 1, QuizTopic.MATH))
        add(q("বর্গ (Square)-এর কয়টি সমান বাহু?", "🟥", listOf("২টি", "৩টি", "৪টি", "৬টি"), 2, QuizTopic.MATH))
        add(q("৫-এর পরে কোন সংখ্যা আসে?", "৫ → ?", listOf("৪", "৬", "৭", "৮"), 1, QuizTopic.MATH))
        add(q("১০-এর আগে কোন সংখ্যা আসে?", "? → ১০", listOf("৮", "৯", "১১", "১২"), 1, QuizTopic.MATH))
        add(q("২ + ২ = কত?", "🍎🍎 + 🍎🍎", listOf("৩", "৪", "৫", "৬"), 1, QuizTopic.MATH))
        add(q("৩ + ২ = কত?", "⭐⭐⭐ + ⭐⭐", listOf("৪", "৫", "৬", "৭"), 1, QuizTopic.MATH))
        add(q("৫ − ২ = কত?", "🎈🎈🎈🎈🎈", listOf("২", "৩", "৪", "১"), 1, QuizTopic.MATH))
        add(q("৪ + ৪ = কত?", "🌼", listOf("৬", "৭", "৮", "৯"), 2, QuizTopic.MATH))
        add(q("৬ − ১ = কত?", "🐟", listOf("৪", "৫", "৬", "৭"), 1, QuizTopic.MATH))
        add(q("১ ডজনে কয়টি ডিম থাকে?", "🥚", listOf("৬টি", "১০টি", "১২টি", "১৫টি"), 2, QuizTopic.MATH))
        add(q("সবচেয়ে বড় সংখ্যা কোনটি?", "🔢", listOf("৩", "৭", "৯", "৫"), 2, QuizTopic.MATH))
        add(q("সবচেয়ে ছোট সংখ্যা কোনটি?", "🔢", listOf("৮", "২", "৬", "৪"), 1, QuizTopic.MATH))
        add(q("১০ + ০ = কত?", "🌟", listOf("০", "১", "১০", "১১"), 2, QuizTopic.MATH))
        add(q("একটি গাড়ির কয়টি চাকা থাকে?", "🚗", listOf("২টি", "৩টি", "৪টি", "৫টি"), 2, QuizTopic.MATH))
        add(q("একটি সাইকেলের কয়টি চাকা?", "🚲", listOf("১টি", "২টি", "৩টি", "৪টি"), 1, QuizTopic.MATH))

        // 6. Arabic Letters (12 questions)
        add(q("আরবি হরফ মোট কয়টি?", "ا ب ت", listOf("২৬টি", "২৮টি", "২৯টি", "৩০টি"), 2, QuizTopic.ARABIC))
        add(q("আরবি প্রথম হরফ কোনটি?", "ا", listOf("আলিফ", "বা", "মীম", "ইয়া"), 0, QuizTopic.ARABIC, isAr = true))
        add(q("আরবি শেষ হরফ কোনটি?", "ي", listOf("নূন", "ওয়াও", "লাম", "ইয়া"), 3, QuizTopic.ARABIC, isAr = true))
        add(q("‘ب’ এর নিচে কয়টি নুক্তা?", "ب", listOf("১টি", "২টি", "৩টি", "০টি"), 0, QuizTopic.ARABIC, isAr = true))
        add(q("‘ت’ এর ওপরে কয়টি নুক্তা?", "ت", listOf("১টি", "২টি", "৩টি", "৪টি"), 1, QuizTopic.ARABIC, isAr = true))
        add(q("‘ث’ এর ওপরে কয়টি নুক্তা?", "ث", listOf("১টি", "২টি", "৩টি", "০টি"), 2, QuizTopic.ARABIC, isAr = true))
        add(q("‘م’ হরফটির নাম কী?", "م", listOf("লাম", "মীম", "নূন", "কাফ"), 1, QuizTopic.ARABIC, isAr = true))
        add(q("‘س’ হরফটির নাম কী?", "س", listOf("সীন", "শীন", "ছোয়াদ", "দাল"), 0, QuizTopic.ARABIC, isAr = true))
        add(q("‘ج’ এর পেটে কয়টি নুক্তা?", "ج", listOf("১টি", "২টি", "৩টি", "০টি"), 0, QuizTopic.ARABIC, isAr = true))
        add(q("‘ن’ হরফটির নাম কী?", "ن", listOf("বা", "তা", "নূন", "ফা"), 2, QuizTopic.ARABIC, isAr = true))
        add(q("‘ك’ দিয়ে কোন আরবি শব্দ হয়?", "كِتَاب", listOf("বই", "মাছ", "চাঁদ", "ঘর"), 0, QuizTopic.ARABIC, isAr = true))
        add(q("‘قَمَر’ শব্দের অর্থ কী?", "قَمَر 🌙", listOf("সূর্য", "চাঁদ", "তারা", "মেঘ"), 1, QuizTopic.ARABIC, isAr = true))
    }

    // Total curated static questions = 108!
    val totalCuratedCount: Int get() = bank.size

    private fun q(
        prompt: String,
        visual: String,
        options: List<String>,
        correctIdx: Int,
        topic: QuizTopic,
        isAr: Boolean = false
    ) = QuizQuestion(
        promptBn = prompt,
        visualBig = visual,
        options = options,
        correctIndex = correctIdx,
        speechText = prompt,
        topic = topic,
        isArabicVisual = isAr
    )
}
