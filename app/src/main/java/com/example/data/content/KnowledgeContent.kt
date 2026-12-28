package com.example.data.content

import androidx.compose.ui.graphics.Color
import com.example.data.model.GeneralKnowledgeItem
import com.example.data.model.MathNumberItem
import com.example.data.model.PictureCardItem
import com.example.data.model.ShapeOrColorItem

object KnowledgeContent {

    val mathNumbers: List<MathNumberItem> = listOf(
        MathNumberItem(1, "১", "এক", "One", "🍎"),
        MathNumberItem(2, "২", "দুই", "Two", "⭐"),
        MathNumberItem(3, "৩", "তিন", "Three", "🎈"),
        MathNumberItem(4, "৪", "চার", "Four", "🌼"),
        MathNumberItem(5, "৫", "পাঁচ", "Five", "🦋"),
        MathNumberItem(6, "৬", "ছয়", "Six", "🍊"),
        MathNumberItem(7, "৭", "সাত", "Seven", "🐟"),
        MathNumberItem(8, "৮", "আট", "Eight", "🍓"),
        MathNumberItem(9, "৯", "নয়", "Nine", "🚗"),
        MathNumberItem(10, "১০", "দশ", "Ten", "🌟"),
        MathNumberItem(11, "১১", "এগারো", "Eleven", "🍬"),
        MathNumberItem(12, "১২", "বারো", "Twelve", "🍪"),
        MathNumberItem(13, "১৩", "তেরো", "Thirteen", "🌸"),
        MathNumberItem(14, "১৪", "চৌদ্দ", "Fourteen", "🍒"),
        MathNumberItem(15, "১৫", "পনেরো", "Fifteen", "💎"),
        MathNumberItem(16, "১৬", "ষোলো", "Sixteen", "🍇"),
        MathNumberItem(17, "১৭", "সতেরো", "Seventeen", "💛"),
        MathNumberItem(18, "১৮", "আঠারো", "Eighteen", "🔵"),
        MathNumberItem(19, "১৯", "উনিশ", "Nineteen", "🍃"),
        MathNumberItem(20, "২০", "বিশ", "Twenty", "🎉")
    )

    val shapesAndColors: List<ShapeOrColorItem> = listOf(
        ShapeOrColorItem("sh_circle", "বৃত্ত", "Circle", "⭕", Color(0xFFFF4D57), "গোল চাকার মতো আকার", false),
        ShapeOrColorItem("sh_square", "বর্গ", "Square", "🟥", Color(0xFF0EA5E9), "চারটি সমান বাহু", false),
        ShapeOrColorItem("sh_triangle", "ত্রিভুজ", "Triangle", "🔺", Color(0xFFFFB703), "তিনটি কোণ ও তিনটি বাহু", false),
        ShapeOrColorItem("sh_rect", "আয়ত", "Rectangle", "▭", Color(0xFF10B981), "বই বা দরজার মতো আকার", false),
        ShapeOrColorItem("sh_star", "তারা", "Star", "⭐", Color(0xFFF59E0B), "আকাশে ঝিকিমিকি করে", false),
        ShapeOrColorItem("sh_heart", "হৃদয়", "Heart", "❤️", Color(0xFFEC4899), "ভালোবাসার চিহ্ন", false),
        ShapeOrColorItem("cl_red", "লাল", "Red", "🔴", Color(0xFFEF4444), "আপেল আর গোলাপের রঙ", true),
        ShapeOrColorItem("cl_blue", "নীল", "Blue", "🔵", Color(0xFF2563EB), "আকাশ আর সাগরের রঙ", true),
        ShapeOrColorItem("cl_green", "সবুজ", "Green", "🟢", Color(0xFF16A34A), "গাছের পাতার রঙ", true),
        ShapeOrColorItem("cl_yellow", "হলুদ", "Yellow", "🟡", Color(0xFFEAB308), "সূর্য আর কলার রঙ", true),
        ShapeOrColorItem("cl_orange", "কমলা", "Orange", "🟠", Color(0xFFF97316), "কমলালেবুর রঙ", true),
        ShapeOrColorItem("cl_purple", "বেগুনি", "Purple", "🟣", Color(0xFF9333EA), "আঙুর আর বেগুনের রঙ", true),
        ShapeOrColorItem("cl_pink", "গোলাপি", "Pink", "🩷", Color(0xFFEC4899), "মিষ্টি ফুলের রঙ", true),
        ShapeOrColorItem("cl_white", "সাদা", "White", "⚪", Color(0xFF94A3B8), "দুধ আর মেঘের রঙ", true)
    )

    val generalKnowledge: List<GeneralKnowledgeItem> = listOf(
        // Bangladesh National
        GeneralKnowledgeItem("gk_bd_1", "বাংলাদেশ", "জাতীয় ফুল", "Water Lily (শাপলা)", "🪷", "আমাদের জাতীয় ফুল হলো সাদা শাপলা।"),
        GeneralKnowledgeItem("gk_bd_2", "বাংলাদেশ", "জাতীয় ফল", "Jackfruit (কাঁঠাল)", "🍈", "আমাদের জাতীয় ফল হলো সুস্বাদু কাঁঠাল।"),
        GeneralKnowledgeItem("gk_bd_3", "বাংলাদেশ", "জাতীয় পাখি", "Magpie Robin (দোয়েল)", "🐦", "দোয়েল খুব মিষ্টি সুরে গান গায়।"),
        GeneralKnowledgeItem("gk_bd_4", "বাংলাদেশ", "জাতীয় পশু", "Royal Bengal Tiger (বাঘ)", "🐯", "সুন্দরবনে থাকে আমাদের রয়েল বেঙ্গল টাইগার।"),
        GeneralKnowledgeItem("gk_bd_5", "বাংলাদেশ", "জাতীয় মাছ", "Hilsa (ইলিশ)", "🐟", "পদ্মার ইলিশ বাংলাদেশের জাতীয় মাছ।"),
        GeneralKnowledgeItem("gk_bd_6", "বাংলাদেশ", "জাতীয় পতাকা", "Flag (পতাকা)", "🇧🇩", "সবুজের মাঝে লাল বৃত্ত আমাদের পতাকা!"),
        // Nature & Space
        GeneralKnowledgeItem("gk_nat_1", "প্রকৃতি", "সূর্য", "Sun", "☀️", "সূর্য আমাদের আলো ও তাপ দেয়। এটি পূর্ব দিকে ওঠে।"),
        GeneralKnowledgeItem("gk_nat_2", "প্রকৃতি", "চাঁদ", "Moon", "🌙", "রাতে আকাশে মিষ্টি আলো দেয় চাঁদ।"),
        GeneralKnowledgeItem("gk_nat_3", "প্রকৃতি", "রংধনু", "Rainbow", "🌈", "বৃষ্টি শেষে রোদ উঠলে ৭ রঙের রংধনু দেখা যায়।"),
        GeneralKnowledgeItem("gk_nat_4", "প্রকৃতি", "পৃথিবী", "Earth", "🌍", "আমরা সবাই সুন্দর পৃথিবীতে বাস করি।"),
        GeneralKnowledgeItem("gk_nat_5", "প্রকৃতি", "গাছ", "Tree", "🌳", "গাছ আমাদের অক্সিজেন, ছায়া আর ফল দেয়।"),
        GeneralKnowledgeItem("gk_nat_6", "প্রকৃতি", "বৃষ্টি", "Rain", "🌧️", "আকাশের মেঘ থেকে আল্লাহর রহমতে বৃষ্টি নামে।"),
        // Body parts
        GeneralKnowledgeItem("gk_bdp_1", "আমার শরীর", "চোখ", "Eyes", "👀", "আমরা চোখ দিয়ে সুন্দর পৃথিবী দেখি।"),
        GeneralKnowledgeItem("gk_bdp_2", "আমার শরীর", "কান", "Ears", "👂", "কান দিয়ে আমরা মা-বাবার কথা ও গান শুনি।"),
        GeneralKnowledgeItem("gk_bdp_3", "আমার শরীর", "নাক", "Nose", "👃", "নাক দিয়ে আমরা নিঃশ্বাস নেই ও গন্ধ শুঁকি।"),
        GeneralKnowledgeItem("gk_bdp_4", "আমার শরীর", "হাত", "Hands", "✋", "ডান হাতে খাওয়া ও কাজ করা সুন্নত!"),
        GeneralKnowledgeItem("gk_bdp_5", "আমার শরীর", "পা", "Feet", "🦶", "পা দিয়ে আমরা হাঁটি, দৌড়াই আর খেলা করি।"),
        GeneralKnowledgeItem("gk_bdp_6", "আমার শরীর", "দাঁত", "Teeth", "🦷", "প্রতিদিন সকালে ও রাতে দাঁত ব্রাশ করতে হয়।"),
        // Days of week
        GeneralKnowledgeItem("gk_day_1", "সপ্তাহের দিন", "শনিবার", "Saturday", "📅", "সপ্তাহের একটি সুন্দর দিন শনিবার।"),
        GeneralKnowledgeItem("gk_day_2", "সপ্তাহের দিন", "রবিবার", "Sunday", "📅", "রবিবার সপ্তাহের শুরুর কর্মদিবস।"),
        GeneralKnowledgeItem("gk_day_3", "সপ্তাহের দিন", "সোমবার", "Monday", "📅", "সোমবারে নবীজি (সা.) রোজা রাখতেন।"),
        GeneralKnowledgeItem("gk_day_4", "সপ্তাহের দিন", "মঙ্গলবার", "Tuesday", "📅", "মঙ্গলবার নতুন কিছু শেখার দিন।"),
        GeneralKnowledgeItem("gk_day_5", "সপ্তাহের দিন", "বুধবার", "Wednesday", "📅", "সপ্তাহের মাঝের দিন বুধবার।"),
        GeneralKnowledgeItem("gk_day_6", "সপ্তাহের দিন", "বৃহস্পতিবার", "Thursday", "📅", "বৃহস্পতিবার আনন্দে পড়াশোনা শেষ করো।"),
        GeneralKnowledgeItem("gk_day_7", "সপ্তাহের দিন", "শুক্রবার", "Friday (জুম্মা)", "🕌", "শুক্রবার মুসলমানদের জন্য সেরা ও বরকতময় দিন!")
    )

    val pictureCards: List<PictureCardItem> = listOf(
        // Fruits
        PictureCardItem("pic_mango", "ফল (Fruits)", "আম", "Mango", "🥭", 0xFFFFEDD5),
        PictureCardItem("pic_apple", "ফল (Fruits)", "আপেল", "Apple", "🍎", 0xFFFFE5E7),
        PictureCardItem("pic_banana", "ফল (Fruits)", "কলা", "Banana", "🍌", 0xFFFFF3CC),
        PictureCardItem("pic_orange", "ফল (Fruits)", "কমলা", "Orange", "🍊", 0xFFFFEDD5),
        PictureCardItem("pic_grapes", "ফল (Fruits)", "আঙুর", "Grapes", "🍇", 0xFFEDE9FE),
        PictureCardItem("pic_watermelon", "ফল (Fruits)", "তরমুজ", "Watermelon", "🍉", 0xFFD1FAE5),
        PictureCardItem("pic_strawberry", "ফল (Fruits)", "স্ট্রবেরি", "Strawberry", "🍓", 0xFFFCE7F3),
        PictureCardItem("pic_pineapple", "ফল (Fruits)", "আনারস", "Pineapple", "🍍", 0xFFFFF3CC),
        // Animals
        PictureCardItem("pic_cat", "প্রাণী (Animals)", "বিড়াল", "Cat", "🐱", 0xFFFFF3CC),
        PictureCardItem("pic_lion", "প্রাণী (Animals)", "সিংহ", "Lion", "🦁", 0xFFFFEDD5),
        PictureCardItem("pic_elephant", "প্রাণী (Animals)", "হাতি", "Elephant", "🐘", 0xFFE0F2FE),
        PictureCardItem("pic_rabbit", "প্রাণী (Animals)", "খরগোশ", "Rabbit", "🐇", 0xFFFCE7F3),
        PictureCardItem("pic_tiger", "প্রাণী (Animals)", "বাঘ", "Tiger", "🐯", 0xFFFFEDD5),
        PictureCardItem("pic_cow", "প্রাণী (Animals)", "গরু", "Cow", "🐄", 0xFFD1FAE5),
        PictureCardItem("pic_fish", "প্রাণী (Animals)", "মাছ", "Fish", "🐟", 0xFFE0F2FE),
        PictureCardItem("pic_bird", "প্রাণী (Animals)", "পাখি", "Bird", "🐦", 0xFFCCFBF1),
        // Vehicles
        PictureCardItem("pic_car", "যানবাহন (Vehicles)", "গাড়ি", "Car", "🚗", 0xFFFFE5E7),
        PictureCardItem("pic_bus", "যানবাহন (Vehicles)", "বাস", "Bus", "🚌", 0xFFFFF3CC),
        PictureCardItem("pic_plane", "যানবাহন (Vehicles)", "উড়োজাহাজ", "Airplane", "✈️", 0xFFE0F2FE),
        PictureCardItem("pic_train", "যানবাহন (Vehicles)", "রেলগাড়ি", "Train", "🚂", 0xFFEDE9FE),
        PictureCardItem("pic_boat", "যানবাহন (Vehicles)", "নৌকা", "Boat", "⛵", 0xFFCCFBF1),
        PictureCardItem("pic_cycle", "যানবাহন (Vehicles)", "সাইকেল", "Bicycle", "🚲", 0xFFD1FAE5),
        // Nature & Home
        PictureCardItem("pic_sun", "প্রকৃতি (Nature)", "সূর্য", "Sun", "☀️", 0xFFFFF3CC),
        PictureCardItem("pic_moon", "প্রকৃতি (Nature)", "চাঁদ", "Moon", "🌙", 0xFFEDE9FE),
        PictureCardItem("pic_flower", "প্রকৃতি (Nature)", "ফুল", "Flower", "🌸", 0xFFFCE7F3),
        PictureCardItem("pic_house", "স্কুল ও বাড়ি (Home)", "বাড়ি", "House", "🏠", 0xFFFFEDD5),
        PictureCardItem("pic_book", "স্কুল ও বাড়ি (Home)", "বই", "Book", "📚", 0xFFE0F2FE),
        PictureCardItem("pic_clock", "স্কুল ও বাড়ি (Home)", "ঘড়ি", "Clock", "⏰", 0xFFFFE5E7),
        PictureCardItem("pic_umbrella", "স্কুল ও বাড়ি (Home)", "ছাতা", "Umbrella", "☂️", 0xFFEDE9FE),
        PictureCardItem("pic_ball", "স্কুল ও বাড়ি (Home)", "বল", "Ball", "⚽", 0xFFD1FAE5)
    ) + ExtraPictureCards.items
}
