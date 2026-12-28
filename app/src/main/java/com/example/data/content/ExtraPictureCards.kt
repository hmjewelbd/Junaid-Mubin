package com.example.data.content

import com.example.data.model.PictureCardItem

object ExtraPictureCards {

    // 106 additional vibrant Bangla + English picture flashcards (total 136 with KnowledgeContent base!)
    val items: List<PictureCardItem> = listOf(
        // More Fruits (+12)
        PictureCardItem("pic_lemon", "ফল (Fruits)", "লেবু", "Lemon", "🍋", 0xFFFFF3CC),
        PictureCardItem("pic_peach", "ফল (Fruits)", "পিচ ফল", "Peach", "🍑", 0xFFFFEDD5),
        PictureCardItem("pic_pear", "ফল (Fruits)", "নাশপাতি", "Pear", "🍐", 0xFFD1FAE5),
        PictureCardItem("pic_cherry", "ফল (Fruits)", "চেরি", "Cherry", "🍒", 0xFFFFE5E7),
        PictureCardItem("pic_coconut", "ফল (Fruits)", "নারকেল", "Coconut", "🥥", 0xFFF5F5F4),
        PictureCardItem("pic_kiwi", "ফল (Fruits)", "কিউই", "Kiwi", "🥝", 0xFFD1FAE5),
        PictureCardItem("pic_melon", "ফল (Fruits)", "বাঙ্গি", "Melon", "🍈", 0xFFECFCCB),
        PictureCardItem("pic_dates", "ফল (Fruits)", "খেজুর", "Dates", "🌴", 0xFFFFEDD5),
        PictureCardItem("pic_avocado", "ফল (Fruits)", "অ্যাভোকাডো", "Avocado", "🥑", 0xFFD1FAE5),
        PictureCardItem("pic_blueberries", "ফল (Fruits)", "ব্লুবেরি", "Blueberry", "🫐", 0xFFEDE9FE),
        PictureCardItem("pic_green_apple", "ফল (Fruits)", "সবুজ আপেল", "Green Apple", "🍏", 0xFFECFCCB),
        PictureCardItem("pic_tangerine", "ফল (Fruits)", "মাল্টা", "Tangerine", "🍊", 0xFFFFEDD5),

        // Vegetables (14)
        PictureCardItem("pic_carrot", "সবজি (Vegetables)", "গাজর", "Carrot", "🥕", 0xFFFFEDD5),
        PictureCardItem("pic_tomato", "সবজি (Vegetables)", "টমেটো", "Tomato", "🍅", 0xFFFFE5E7),
        PictureCardItem("pic_potato", "সবজি (Vegetables)", "আলু", "Potato", "🥔", 0xFFFFF3CC),
        PictureCardItem("pic_onion", "সবজি (Vegetables)", "পেঁয়াজ", "Onion", "🧅", 0xFFFCE7F3),
        PictureCardItem("pic_garlic", "সবজি (Vegetables)", "রসুন", "Garlic", "🧄", 0xFFF5F5F4),
        PictureCardItem("pic_broccoli", "সবজি (Vegetables)", "ব্রকলি", "Broccoli", "🥦", 0xFFD1FAE5),
        PictureCardItem("pic_cucumber", "সবজি (Vegetables)", "শসা", "Cucumber", "🥒", 0xFFD1FAE5),
        PictureCardItem("pic_corn", "সবজি (Vegetables)", "ভুট্টা", "Corn", "🌽", 0xFFFFF3CC),
        PictureCardItem("pic_eggplant", "সবজি (Vegetables)", "বেগুন", "Eggplant", "🍆", 0xFFEDE9FE),
        PictureCardItem("pic_chili", "সবজি (Vegetables)", "মরিচ", "Chili Pepper", "🌶️", 0xFFFFE5E7),
        PictureCardItem("pic_pumpkin", "সবজি (Vegetables)", "মিষ্টিকুমড়া", "Pumpkin", "🎃", 0xFFFFEDD5),
        PictureCardItem("pic_lettuce", "সবজি (Vegetables)", "পাতা কপি", "Leafy Greens", "🥬", 0xFFECFCCB),
        PictureCardItem("pic_mushroom", "সবজি (Vegetables)", "মাশরুম", "Mushroom", "🍄", 0xFFFFE5E7),
        PictureCardItem("pic_peas", "সবজি (Vegetables)", "মটরশুঁটি", "Peas", "🫛", 0xFFD1FAE5),

        // More Animals (+16)
        PictureCardItem("pic_dog", "প্রাণী (Animals)", "কুকুর", "Dog", "🐶", 0xFFFFF3CC),
        PictureCardItem("pic_horse", "প্রাণী (Animals)", "ঘোড়া", "Horse", "🐴", 0xFFFFEDD5),
        PictureCardItem("pic_monkey", "প্রাণী (Animals)", "বানর", "Monkey", "🐒", 0xFFFFEDD5),
        PictureCardItem("pic_bear", "প্রাণী (Animals)", "ভালুক", "Bear", "🐻", 0xFFFFEDD5),
        PictureCardItem("pic_panda", "প্রাণী (Animals)", "পান্ডা", "Panda", "🐼", 0xFFF1F5F9),
        PictureCardItem("pic_giraffe", "প্রাণী (Animals)", "জিরাফ", "Giraffe", "🦒", 0xFFFFF3CC),
        PictureCardItem("pic_zebra", "প্রাণী (Animals)", "জেব্রা", "Zebra", "🦓", 0xFFF1F5F9),
        PictureCardItem("pic_camel", "প্রাণী (Animals)", "উট", "Camel", "🐪", 0xFFFFF3CC),
        PictureCardItem("pic_goat", "প্রাণী (Animals)", "ছাগল", "Goat", "🐐", 0xFFD1FAE5),
        PictureCardItem("pic_sheep", "প্রাণী (Animals)", "ভেড়া", "Sheep", "🐑", 0xFFF1F5F9),
        PictureCardItem("pic_deer", "প্রাণী (Animals)", "হরিণ", "Deer", "🦌", 0xFFFFEDD5),
        PictureCardItem("pic_frog", "প্রাণী (Animals)", "ব্যাঙ", "Frog", "🐸", 0xFFD1FAE5),
        PictureCardItem("pic_turtle", "প্রাণী (Animals)", "কচ্ছপ", "Turtle", "🐢", 0xFFCCFBF1),
        PictureCardItem("pic_dolphin", "প্রাণী (Animals)", "ডলফিন", "Dolphin", "🐬", 0xFFE0F2FE),
        PictureCardItem("pic_whale", "প্রাণী (Animals)", "তিমি মাছ", "Whale", "🐳", 0xFFE0F2FE),
        PictureCardItem("pic_octopus", "প্রাণী (Animals)", "অক্টোপাস", "Octopus", "🐙", 0xFFFCE7F3),

        // Birds & Bugs (14)
        PictureCardItem("pic_duck", "পাখি ও পোকা (Birds)", "হাঁস", "Duck", "🦆", 0xFFD1FAE5),
        PictureCardItem("pic_eagle", "পাখি ও পোকা (Birds)", "ঈগল", "Eagle", "🦅", 0xFFFFF3CC),
        PictureCardItem("pic_owl", "পাখি ও পোকা (Birds)", "পেঁচা", "Owl", "🦉", 0xFFFFEDD5),
        PictureCardItem("pic_parrot", "পাখি ও পোকা (Birds)", "টিয়া পাখি", "Parrot", "🦜", 0xFFECFCCB),
        PictureCardItem("pic_peacock", "পাখি ও পোকা (Birds)", "ময়ূর", "Peacock", "🦚", 0xFFCCFBF1),
        PictureCardItem("pic_penguin", "পাখি ও পোকা (Birds)", "পেঙ্গুইন", "Penguin", "🐧", 0xFFE0F2FE),
        PictureCardItem("pic_swan", "পাখি ও পোকা (Birds)", "রাজহাঁস", "Swan", "🦢", 0xFFF1F5F9),
        PictureCardItem("pic_rooster", "পাখি ও পোকা (Birds)", "মোরগ", "Rooster", "🐓", 0xFFFFE5E7),
        PictureCardItem("pic_chick", "পাখি ও পোকা (Birds)", "মুরগির ছানা", "Chick", "🐥", 0xFFFFF3CC),
        PictureCardItem("pic_butterfly", "পাখি ও পোকা (Birds)", "প্রজাপতি", "Butterfly", "🦋", 0xFFE0F2FE),
        PictureCardItem("pic_bee", "পাখি ও পোকা (Birds)", "মৌমাছি", "Honeybee", "🐝", 0xFFFFF3CC),
        PictureCardItem("pic_ladybug", "পাখি ও পোকা (Birds)", "লেডিবাগ", "Ladybug", "🐞", 0xFFFFE5E7),
        PictureCardItem("pic_ant", "পাখি ও পোকা (Birds)", "পিঁপড়া", "Ant", "🐜", 0xFFFFEDD5),
        PictureCardItem("pic_snail", "পাখি ও পোকা (Birds)", "শামুক", "Snail", "🐌", 0xFFECFCCB),

        // More Vehicles (+8)
        PictureCardItem("pic_ship", "যানবাহন (Vehicles)", "জাহাজ", "Ship", "🚢", 0xFFE0F2FE),
        PictureCardItem("pic_helicopter", "যানবাহন (Vehicles)", "হেলিকপ্টার", "Helicopter", "🚁", 0xFFFFE5E7),
        PictureCardItem("pic_rocket", "যানবাহন (Vehicles)", "রকেট", "Rocket", "🚀", 0xFFEDE9FE),
        PictureCardItem("pic_truck", "যানবাহন (Vehicles)", "ট্রাক", "Truck", "🚚", 0xFFFFEDD5),
        PictureCardItem("pic_ambulance", "যানবাহন (Vehicles)", "অ্যাম্বুলেন্স", "Ambulance", "🚑", 0xFFFFE5E7),
        PictureCardItem("pic_firetruck", "যানবাহন (Vehicles)", "ফায়ার গাড়ি", "Fire Truck", "🚒", 0xFFFFE5E7),
        PictureCardItem("pic_scooter", "যানবাহন (Vehicles)", "স্কুটার", "Scooter", "🛵", 0xFFD1FAE5),
        PictureCardItem("pic_rickshaw", "যানবাহন (Vehicles)", "রিকশা/ট্যাক্সি", "Taxi", "🚕", 0xFFFFF3CC),

        // Nature & Sky (+10)
        PictureCardItem("pic_star", "প্রকৃতি (Nature)", "তারা", "Star", "⭐", 0xFFFFF3CC),
        PictureCardItem("pic_cloud", "প্রকৃতি (Nature)", "মেঘ", "Cloud", "☁️", 0xFFE0F2FE),
        PictureCardItem("pic_rain", "প্রকৃতি (Nature)", "বৃষ্টি", "Rain", "🌧️", 0xFFE0F2FE),
        PictureCardItem("pic_rainbow", "প্রকৃতি (Nature)", "রংধনু", "Rainbow", "🌈", 0xFFFCE7F3),
        PictureCardItem("pic_tree", "প্রকৃতি (Nature)", "গাছ", "Tree", "🌳", 0xFFD1FAE5),
        PictureCardItem("pic_leaf", "প্রকৃতি (Nature)", "পাতা", "Leaf", "🍃", 0xFFECFCCB),
        PictureCardItem("pic_mountain", "প্রকৃতি (Nature)", "পাহাড়", "Mountain", "⛰️", 0xFFE0F2FE),
        PictureCardItem("pic_rose", "প্রকৃতি (Nature)", "গোলাপ", "Rose", "🌹", 0xFFFFE5E7),
        PictureCardItem("pic_sunflower", "প্রকৃতি (Nature)", "সূর্যমুখী", "Sunflower", "🌻", 0xFFFFF3CC),
        PictureCardItem("pic_earth", "প্রকৃতি (Nature)", "পৃথিবী", "Earth", "🌍", 0xFFCCFBF1),

        // Food & Drinks (12)
        PictureCardItem("pic_milk", "খাবার (Food)", "দুধ", "Milk", "🥛", 0xFFE0F2FE),
        PictureCardItem("pic_honey", "খাবার (Food)", "মধু", "Honey", "🍯", 0xFFFFF3CC),
        PictureCardItem("pic_egg", "খাবার (Food)", "ডিম", "Egg", "🥚", 0xFFFFF3CC),
        PictureCardItem("pic_bread", "খাবার (Food)", "রুটি", "Bread", "🍞", 0xFFFFEDD5),
        PictureCardItem("pic_rice", "খাবার (Food)", "ভাত", "Rice", "🍚", 0xFFF1F5F9),
        PictureCardItem("pic_cake", "খাবার (Food)", "কেক", "Cake", "🎂", 0xFFFCE7F3),
        PictureCardItem("pic_icecream", "খাবার (Food)", "আইসক্রিম", "Ice Cream", "🍦", 0xFFFCE7F3),
        PictureCardItem("pic_juice", "খাবার (Food)", "জুস", "Juice", "🧃", 0xFFFFEDD5),
        PictureCardItem("pic_cheese", "খাবার (Food)", "পনির", "Cheese", "🧀", 0xFFFFF3CC),
        PictureCardItem("pic_cookie", "খাবার (Food)", "বিস্কুট", "Cookie", "🍪", 0xFFFFEDD5),
        PictureCardItem("pic_soup", "খাবার (Food)", "স্যুপ", "Soup", "🍲", 0xFFFFEDD5),
        PictureCardItem("pic_waterdrop", "খাবার (Food)", "পানি", "Water", "💧", 0xFFE0F2FE),

        // Home & School (+10)
        PictureCardItem("pic_pencil", "স্কুল ও বাড়ি (Home)", "পেন্সিল", "Pencil", "✏️", 0xFFFFF3CC),
        PictureCardItem("pic_bag", "স্কুল ও বাড়ি (Home)", "স্কুল ব্যাগ", "Backpack", "🎒", 0xFFFFE5E7),
        PictureCardItem("pic_scissors", "স্কুল ও বাড়ি (Home)", "কাঁচি", "Scissors", "✂️", 0xFFE0F2FE),
        PictureCardItem("pic_lamp", "স্কুল ও বাড়ি (Home)", "বাতি", "Lamp", "💡", 0xFFFFF3CC),
        PictureCardItem("pic_chair", "স্কুল ও বাড়ি (Home)", "চেয়ার", "Chair", "🪑", 0xFFFFEDD5),
        PictureCardItem("pic_bed", "স্কুল ও বাড়ি (Home)", "বিছানা", "Bed", "🛏️", 0xFFEDE9FE),
        PictureCardItem("pic_door", "স্কুল ও বাড়ি (Home)", "দরজা", "Door", "🚪", 0xFFFFEDD5),
        PictureCardItem("pic_key", "স্কুল ও বাড়ি (Home)", "চাবি", "Key", "🔑", 0xFFFFF3CC),
        PictureCardItem("pic_gift", "স্কুল ও বাড়ি (Home)", "উপহার", "Gift", "🎁", 0xFFFCE7F3),
        PictureCardItem("pic_soap", "স্কুল ও বাড়ি (Home)", "সাবান", "Soap", "🧼", 0xFFCCFBF1),

        // Clothes & Body (10)
        PictureCardItem("pic_shirt", "পোশাক ও শরীর (Body)", "জামা", "Shirt", "👕", 0xFFE0F2FE),
        PictureCardItem("pic_cap", "পোশাক ও শরীর (Body)", "টুপি", "Cap", "🧢", 0xFFFFE5E7),
        PictureCardItem("pic_shoe", "পোশাক ও শরীর (Body)", "জুতা", "Shoe", "👟", 0xFFD1FAE5),
        PictureCardItem("pic_glasses", "পোশাক ও শরীর (Body)", "চশমা", "Glasses", "🕶️", 0xFFEDE9FE),
        PictureCardItem("pic_watch", "পোশাক ও শরীর (Body)", "হাতঘড়ি", "Watch", "⌚", 0xFFE0F2FE),
        PictureCardItem("pic_eye", "পোশাক ও শরীর (Body)", "চোখ", "Eye", "👀", 0xFFFFF3CC),
        PictureCardItem("pic_ear", "পোশাক ও শরীর (Body)", "কান", "Ear", "👂", 0xFFFFEDD5),
        PictureCardItem("pic_nose", "পোশাক ও শরীর (Body)", "নাক", "Nose", "👃", 0xFFFFEDD5),
        PictureCardItem("pic_hand", "পোশাক ও শরীর (Body)", "হাত", "Hand", "✋", 0xFFFFF3CC),
        PictureCardItem("pic_tooth", "পোশাক ও শরীর (Body)", "দাঁত", "Tooth", "🦷", 0xFFE0F2FE),

        // Sports & Fun (8)
        PictureCardItem("pic_cricket", "খেলাধুলা (Sports)", "ক্রিকেট", "Cricket", "🏏", 0xFFD1FAE5),
        PictureCardItem("pic_kite", "খেলাধুলা (Sports)", "ঘুড়ি", "Kite", "🪁", 0xFFFCE7F3),
        PictureCardItem("pic_balloon", "খেলাধুলা (Sports)", "বেলুন", "Balloon", "🎈", 0xFFFFE5E7),
        PictureCardItem("pic_drum", "খেলাধুলা (Sports)", "ঢোল", "Drum", "🥁", 0xFFFFEDD5),
        PictureCardItem("pic_teddy", "খেলাধুলা (Sports)", "টেডি বিয়ার", "Teddy Bear", "🧸", 0xFFFFF3CC),
        PictureCardItem("pic_palette", "খেলাধুলা (Sports)", "রঙ-তুলি", "Paint Palette", "🎨", 0xFFEDE9FE),
        PictureCardItem("pic_trophy", "খেলাধুলা (Sports)", "ট্রফি", "Trophy", "🏆", 0xFFFFF3CC),
        PictureCardItem("pic_puzzle", "খেলাধুলা (Sports)", "পাজল", "Puzzle", "🧩", 0xFFCCFBF1)
    )
}
