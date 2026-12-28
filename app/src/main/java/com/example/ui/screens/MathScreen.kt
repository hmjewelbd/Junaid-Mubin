package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.age.AgeRoutineEngine
import com.example.data.content.KnowledgeContent
import com.example.ui.components.BounceSurface
import com.example.ui.components.KidsTopBar
import com.example.ui.components.SpeakPillButton
import com.example.ui.theme.BalooDa2FontFamily
import com.example.ui.theme.CoralRed
import com.example.ui.theme.LocalKidsThemeExtras
import com.example.ui.theme.MintEmerald
import com.example.ui.theme.MintEmeraldDeep
import com.example.ui.theme.SkyBlue
import com.example.ui.theme.SunnyAmber
import com.example.ui.theme.SunnyAmberDeep
import com.example.ui.theme.SunnyAmberSoft
import kotlin.random.Random

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun MathWorldScreen(
    ageYears: Int,
    learnedKeys: Set<String>,
    totalStars: Int,
    isMuted: Boolean,
    onToggleMute: () -> Unit,
    onSpeakBn: (String) -> Unit,
    onSpeakEn: (String) -> Unit,
    onMarkLearned: (String, String, String) -> Unit,
    onCelebrate: (String) -> Unit,
    onBack: () -> Unit
) {
    var activeTab by remember { mutableIntStateOf(0) } // 0=Numbers, 1=Shapes/Colors, 2=Math Game

    val extras = LocalKidsThemeExtras.current
    val amberText = if (extras.isDark) Color(0xFFFCD34D) else SunnyAmberDeep
    val amberButtonBg = if (extras.isDark) Color(0xFFD97706) else SunnyAmberDeep

    Column(modifier = Modifier.fillMaxSize()) {
        KidsTopBar(
            titleBn = "গণিতের জাদু",
            subtitleEn = "Numbers, Shapes & Fun Math",
            onBack = onBack,
            stars = totalStars,
            isMuted = isMuted,
            onToggleMute = onToggleMute,
            accentColor = amberText
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            listOf("১–২০ সংখ্যা", "আকার ও রঙ", "যোগ-বিয়োগ খেলা").forEachIndexed { idx, label ->
                FilterChip(
                    selected = activeTab == idx,
                    onClick = { activeTab = idx },
                    label = { Text(label, fontWeight = FontWeight.Bold, fontSize = 13.sp) },
                    modifier = Modifier.height(48.dp),
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = amberButtonBg,
                        selectedLabelColor = Color.White
                    )
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        when (activeTab) {
            0 -> {
                var selectedNumber by remember { mutableIntStateOf(0) }
                val item = KnowledgeContent.mathNumbers[selectedNumber]
                val isLearned = learnedKeys.contains("math:num_${item.number}")

                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item {
                        Surface(
                            shape = RoundedCornerShape(30.dp),
                            shadowElevation = 5.dp,
                            border = BorderStroke(3.dp, SunnyAmber),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(Brush.verticalGradient(listOf(MaterialTheme.colorScheme.surface, MaterialTheme.colorScheme.secondaryContainer)))
                                    .padding(18.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(
                                    text = "${item.banglaDigit}  (${item.number})",
                                    fontFamily = BalooDa2FontFamily,
                                    fontWeight = FontWeight.ExtraBold,
                                    fontSize = 62.sp,
                                    color = amberText
                                )
                                Text(
                                    text = "${item.wordBn}  •  ${item.wordEn}",
                                    style = MaterialTheme.typography.headlineSmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                FlowRow(
                                    horizontalArrangement = Arrangement.spacedBy(6.dp, Alignment.CenterHorizontally),
                                    verticalArrangement = Arrangement.spacedBy(4.dp),
                                    modifier = Modifier.padding(vertical = 6.dp)
                                ) {
                                    repeat(item.number) {
                                        Text(text = item.emoji, fontSize = 26.sp)
                                    }
                                }
                                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                    SpeakPillButton(
                                        onClick = { onSpeakBn("${item.wordBn}, ইংরেজিতে ${item.wordEn}") },
                                        containerColor = amberButtonBg
                                    )
                                    BounceSurface(
                                        onClick = { onMarkLearned("math", "num_${item.number}", "সংখ্যা: ${item.banglaDigit}") },
                                        color = if (isLearned) MintEmerald else SkyBlue,
                                        contentColor = Color.White,
                                        shape = RoundedCornerShape(50.dp),
                                        modifier = Modifier.height(48.dp)
                                    ) {
                                        Box(
                                            contentAlignment = Alignment.Center,
                                            modifier = Modifier.padding(horizontal = 16.dp)
                                        ) {
                                            Text(
                                                text = if (isLearned) "শেখা হয়েছে ✓" else "শিখেছি +১⭐",
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }

                    item {
                        FlowRow(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            KnowledgeContent.mathNumbers.forEachIndexed { idx, num ->
                                val selected = idx == selectedNumber
                                BounceSurface(
                                    onClick = {
                                        selectedNumber = idx
                                        onSpeakBn(num.wordBn)
                                    },
                                    color = if (selected) amberButtonBg else MaterialTheme.colorScheme.surface,
                                    contentColor = if (selected) Color.White else amberText,
                                    border = BorderStroke(1.5.dp, SunnyAmber.copy(alpha = 0.55f)),
                                    shape = RoundedCornerShape(16.dp),
                                    modifier = Modifier.size(60.dp)
                                ) {
                                    Column(
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                        verticalArrangement = Arrangement.Center
                                    ) {
                                        Text(
                                            text = num.banglaDigit,
                                            fontFamily = BalooDa2FontFamily,
                                            fontWeight = FontWeight.ExtraBold,
                                            fontSize = 24.sp
                                        )
                                        Text(text = "${num.number}", fontSize = 11.sp)
                                    }
                                }
                            }
                        }
                    }
                    item { Spacer(modifier = Modifier.height(16.dp)) }
                }
            }

            1 -> {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(KnowledgeContent.shapesAndColors, key = { it.id }) { sc ->
                        BounceSurface(
                            onClick = {
                                onSpeakBn("${sc.nameBn}, ইংরেজিতে ${sc.nameEn}")
                                onSpeakEn(sc.nameEn)
                            },
                            color = MaterialTheme.colorScheme.surface,
                            border = BorderStroke(2.dp, sc.color.copy(alpha = 0.45f)),
                            shape = RoundedCornerShape(22.dp)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(14.dp)
                            ) {
                                Surface(
                                    shape = CircleShape,
                                    color = sc.color.copy(alpha = 0.16f),
                                    modifier = Modifier.size(58.dp)
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Text(text = sc.emoji, fontSize = 30.sp)
                                    }
                                }
                                Column(modifier = Modifier.weight(1f)) {
                                    val shapeTextColor = if (extras.isDark) {
                                        Color(
                                            red = (sc.color.red + 0.35f).coerceAtMost(1f),
                                            green = (sc.color.green + 0.35f).coerceAtMost(1f),
                                            blue = (sc.color.blue + 0.35f).coerceAtMost(1f)
                                        )
                                    } else sc.color
                                    Text(
                                        text = "${sc.nameBn} (${sc.nameEn})",
                                        fontFamily = BalooDa2FontFamily,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 22.sp,
                                        color = shapeTextColor
                                    )
                                    Text(
                                        text = sc.descriptionBn,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    }
                }
            }

            2 -> {
                MiniMathGameView(
                    ageYears = ageYears,
                    onSpeakBn = onSpeakBn,
                    onCelebrate = onCelebrate
                )
            }
        }
    }
}

@Composable
private fun MiniMathGameView(
    ageYears: Int,
    onSpeakBn: (String) -> Unit,
    onCelebrate: (String) -> Unit
) {
    var round by remember { mutableIntStateOf(0) }
    val problem = remember(round, ageYears) {
        val maxVal = if (ageYears <= 5) 5 else 9
        val isAdd = ageYears < 6 || Random.nextBoolean()
        val a = Random.nextInt(1, maxVal + 1)
        val b = Random.nextInt(1, maxVal.coerceAtMost(5) + 1)
        val x = if (isAdd) a else maxOf(a, b)
        val y = if (isAdd) b else minOf(a, b)
        val ans = if (isAdd) x + y else x - y
        val wrongs = mutableSetOf<Int>()
        while (wrongs.size < 3) {
            val cand = (ans + Random.nextInt(-3, 4)).coerceIn(0, 18)
            if (cand != ans) wrongs.add(cand)
        }
        Triple(Triple(x, y, isAdd), ans, (wrongs + ans).shuffled())
    }
    var picked by remember(round) { mutableStateOf<Int?>(null) }

    val (nums, correctAnswer, options) = problem
    val (x, y, isAdd) = nums

    val extras = LocalKidsThemeExtras.current
    val amberText = if (extras.isDark) Color(0xFFFCD34D) else SunnyAmberDeep
    val amberBtn = if (extras.isDark) Color(0xFFD97706) else SunnyAmberDeep

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Surface(
            shape = RoundedCornerShape(30.dp),
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(3.dp, SunnyAmber),
            shadowElevation = 6.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(22.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = if (isAdd) "মজার যোগ অঙ্ক! ➕" else "মজার বিয়োগ অঙ্ক! ➖",
                    style = MaterialTheme.typography.titleMedium,
                    color = amberText
                )
                Text(
                    text = "${AgeRoutineEngine.toBanglaDigits(x)} ${if (isAdd) "+" else "−"} ${AgeRoutineEngine.toBanglaDigits(y)} = ?",
                    fontFamily = BalooDa2FontFamily,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 54.sp,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = "${List(x) { "🍎" }.joinToString("")}  ${if (isAdd) "➕" else "➖"}  ${List(y) { "🍎" }.joinToString("")}",
                    fontSize = 22.sp,
                    textAlign = TextAlign.Center
                )
                SpeakPillButton(
                    onClick = { onSpeakBn("$x ${if (isAdd) "যোগ" else "বিয়োগ"} $y কত হবে?") },
                    labelBn = "প্রশ্ন শুনুন",
                    containerColor = amberBtn
                )
            }
        }

        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            options.chunked(2).forEach { rowOpts ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    rowOpts.forEach { opt ->
                        val isPicked = picked == opt
                        val isRight = opt == correctAnswer
                        val bg = when {
                            isPicked && isRight -> MintEmerald
                            isPicked && !isRight -> CoralRed
                            else -> MaterialTheme.colorScheme.surface
                        }
                        val fg = if (isPicked) Color.White else amberText
                        BounceSurface(
                            onClick = {
                                picked = opt
                                if (opt == correctAnswer) {
                                    onCelebrate("সাবাশ জুনাইদ! সঠিক উত্তর ${AgeRoutineEngine.toBanglaDigits(correctAnswer)}!")
                                    onSpeakBn("সাবাশ! একদম ঠিক হয়েছে!")
                                } else {
                                    onSpeakBn("আবার চেষ্টা করো সোনা!")
                                }
                            },
                            color = bg,
                            contentColor = fg,
                            border = BorderStroke(2.dp, SunnyAmber),
                            shape = RoundedCornerShape(22.dp),
                            modifier = Modifier
                                .weight(1f)
                                .height(72.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    text = "${AgeRoutineEngine.toBanglaDigits(opt)} ($opt)",
                                    fontFamily = BalooDa2FontFamily,
                                    fontWeight = FontWeight.ExtraBold,
                                    fontSize = 28.sp
                                )
                            }
                        }
                    }
                }
            }
        }

        if (picked == correctAnswer) {
            BounceSurface(
                onClick = { round++ },
                color = MintEmeraldDeep,
                contentColor = Color.White,
                shape = RoundedCornerShape(50.dp),
                modifier = Modifier.height(54.dp)
            ) {
                Box(
                    modifier = Modifier.padding(horizontal = 28.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "পরের অঙ্ক! →",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}
