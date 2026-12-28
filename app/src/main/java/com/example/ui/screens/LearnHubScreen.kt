package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.age.AgeRoutineEngine
import com.example.data.content.AlphabetContent
import com.example.data.content.KnowledgeContent
import com.example.data.content.WordsAndSpellingContent
import com.example.ui.components.BounceSurface
import com.example.ui.components.KidsTopBar
import com.example.ui.navigation.AppScreen
import com.example.ui.theme.BalooDa2FontFamily
import com.example.ui.theme.BerryPurple
import com.example.ui.theme.BerryPurpleSoft
import com.example.ui.theme.BubblegumPink
import com.example.ui.theme.BubblegumPinkSoft
import com.example.ui.theme.CoralRed
import com.example.ui.theme.CoralRedDeep
import com.example.ui.theme.CoralRedSoft
import com.example.ui.theme.LocalKidsThemeExtras
import com.example.ui.theme.MintEmerald
import com.example.ui.theme.MintEmeraldDeep
import com.example.ui.theme.MintEmeraldSoft
import com.example.ui.theme.SkyBlue
import com.example.ui.theme.SkyBlueDeep
import com.example.ui.theme.SkyBlueSoft
import com.example.ui.theme.SunnyAmber
import com.example.ui.theme.SunnyAmberDeep
import com.example.ui.theme.SunnyAmberSoft
import com.example.ui.theme.Tangerine
import com.example.ui.theme.TangerineSoft

private data class LearningWorldCard(
    val titleBn: String,
    val subtitleBn: String,
    val emoji: String,
    val bg: Color,
    val accent: Color,
    val learnedCount: Int,
    val totalCount: Int,
    val target: AppScreen,
    val tag: String
)

@Composable
fun LearnHubScreen(
    learnedKeys: Set<String>,
    totalStars: Int,
    isMuted: Boolean,
    onToggleMute: () -> Unit,
    onNavigate: (AppScreen) -> Unit
) {
    val worlds = listOf(
        LearningWorldCard(
            "বাংলা বর্ণমালা",
            "স্বরবর্ণ ও ব্যঞ্জনবর্ণ (৫০টি বর্ণ) + উচ্চারণ",
            "অ",
            CoralRedSoft, CoralRedDeep,
            learnedKeys.count { it.startsWith("bangla:") },
            AlphabetContent.allBanglaLetters.size,
            AppScreen.BanglaAlphabet, "learn_bangla"
        ),
        LearningWorldCard(
            "ইংরেজি বর্ণমালা",
            "A – Z অক্ষর, শব্দ ও বাংলা অর্থ",
            "🅰️",
            SkyBlueSoft, SkyBlueDeep,
            learnedKeys.count { it.startsWith("english:") },
            AlphabetContent.englishLetters.size,
            AppScreen.EnglishAlphabet, "learn_english"
        ),
        LearningWorldCard(
            "গণিতের জাদু",
            "১–২০ গণনা, আকার, রঙ ও যোগ-বিয়োগ খেলা",
            "🔢",
            SunnyAmberSoft, SunnyAmberDeep,
            learnedKeys.count { it.startsWith("math:") },
            KnowledgeContent.mathNumbers.size,
            AppScreen.MathWorld, "learn_math"
        ),
        LearningWorldCard(
            "আরবি হরফ",
            "২৯টি হরফ ও বাংলা উচ্চারণসহ উদাহরণ",
            "🕌",
            MintEmeraldSoft, MintEmeraldDeep,
            learnedKeys.count { it.startsWith("arabic:") },
            AlphabetContent.arabicLetters.size,
            AppScreen.ArabicAlphabet, "learn_arabic"
        ),
        LearningWorldCard(
            "বানান শেখা",
            "মজার অক্ষর সাজিয়ে বাংলা ও ইংরেজি বানান",
            "🧩",
            BerryPurpleSoft, BerryPurple,
            learnedKeys.count { it.startsWith("spelling:") },
            WordsAndSpellingContent.spellingWords.size,
            AppScreen.SpellingGame, "learn_spelling"
        ),
        LearningWorldCard(
            "শব্দের অর্থ (Random)",
            "আনলিমিটেড র‍্যান্ডম নতুন বাংলা-ইংরেজি শব্দ",
            "📖",
            TangerineSoft, Tangerine,
            learnedKeys.count { it.startsWith("meaning:") },
            WordsAndSpellingContent.wordMeanings.size,
            AppScreen.WordMeanings, "learn_meanings"
        ),
        LearningWorldCard(
            "ছবি দেখে নাম",
            "বাংলা + ইংরেজি নাম ও ঝটপট ছবি কুইজ",
            "🖼️",
            BubblegumPinkSoft, BubblegumPink,
            learnedKeys.count { it.startsWith("picture:") },
            KnowledgeContent.pictureCards.size,
            AppScreen.PictureToName, "learn_picture"
        ),
        LearningWorldCard(
            "সাধারণ জ্ঞান",
            "বাংলাদেশ, প্রকৃতি, শরীর ও সপ্তাহের দিন",
            "🌍",
            Color(0xFFCCFBF1), Color(0xFF0F766E),
            learnedKeys.count { it.startsWith("gk:") },
            KnowledgeContent.generalKnowledge.size,
            AppScreen.GeneralKnowledge, "learn_gk"
        )
    )

    Column(modifier = Modifier.fillMaxSize()) {
        KidsTopBar(
            titleBn = "শেখার জগৎ",
            subtitleEn = "Learn Everything With Fun",
            stars = totalStars,
            isMuted = isMuted,
            onToggleMute = onToggleMute,
            accentColor = MaterialTheme.colorScheme.primary
        )

        val extras = LocalKidsThemeExtras.current
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(worlds, key = { it.tag }) { world ->
                val progress = if (world.totalCount > 0) {
                    (world.learnedCount.toFloat() / world.totalCount.toFloat()).coerceIn(0f, 1f)
                } else 0f
                val cardBg = if (extras.isDark) MaterialTheme.colorScheme.surfaceVariant else world.bg
                val cardAccent = if (extras.isDark) {
                    Color(
                        red = (world.accent.red + 0.35f).coerceAtMost(1f),
                        green = (world.accent.green + 0.35f).coerceAtMost(1f),
                        blue = (world.accent.blue + 0.35f).coerceAtMost(1f)
                    )
                } else world.accent
                BounceSurface(
                    onClick = { onNavigate(world.target) },
                    color = cardBg,
                    border = BorderStroke(2.dp, cardAccent.copy(alpha = 0.28f)),
                    shape = RoundedCornerShape(26.dp),
                    shadowElevation = 3.dp,
                    testTag = world.tag
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = MaterialTheme.colorScheme.surface,
                            shadowElevation = 3.dp,
                            modifier = Modifier.size(64.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    text = world.emoji,
                                    fontSize = 32.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = cardAccent
                                )
                            }
                        }
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = world.titleBn,
                                    fontFamily = BalooDa2FontFamily,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 21.sp,
                                    color = cardAccent
                                )
                                Surface(
                                    shape = RoundedCornerShape(50.dp),
                                    color = MaterialTheme.colorScheme.surface
                                ) {
                                    Text(
                                        text = "${AgeRoutineEngine.toBanglaDigits(world.learnedCount)}/${AgeRoutineEngine.toBanglaDigits(world.totalCount)}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = cardAccent,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                    )
                                }
                            }
                            Text(
                                text = world.subtitleBn,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            LinearProgressIndicator(
                                progress = { progress },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(8.dp)
                                    .clip(RoundedCornerShape(8.dp)),
                                color = cardAccent,
                                trackColor = MaterialTheme.colorScheme.surface
                            )
                        }
                    }
                }
            }
            item { Spacer(modifier = Modifier.height(12.dp)) }
        }
    }
}
