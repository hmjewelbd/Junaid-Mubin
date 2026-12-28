package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Backspace
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.content.WordsAndSpellingContent
import com.example.ui.components.BounceSurface
import com.example.ui.components.KidsTopBar
import com.example.ui.components.SpeakPillButton
import com.example.ui.theme.BalooDa2FontFamily
import com.example.ui.theme.BerryPurple
import com.example.ui.theme.BerryPurpleDeep
import com.example.ui.theme.BerryPurpleSoft
import com.example.ui.theme.CoralRed
import com.example.ui.theme.LocalKidsThemeExtras
import com.example.ui.theme.MintEmerald
import com.example.ui.theme.MintEmeraldDeep
import com.example.ui.theme.SunnyAmber
import com.example.ui.theme.SunnyAmberDeep
import com.example.ui.theme.SunnyAmberSoft

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SpellingGameScreen(
    totalStars: Int,
    isMuted: Boolean,
    onToggleMute: () -> Unit,
    onSpeakBn: (String) -> Unit,
    onSpeakEn: (String) -> Unit,
    onSolved: (String) -> Unit,
    onOops: () -> Unit,
    onBack: () -> Unit
) {
    var banglaMode by remember { mutableStateOf(true) }
    val pool = remember(banglaMode) {
        WordsAndSpellingContent.spellingWords.filter { it.isBangla == banglaMode }.shuffled()
    }
    var wordIndex by remember(banglaMode) { mutableIntStateOf(0) }
    val current = pool[wordIndex % pool.size]

    val bankTiles = remember(current.id, wordIndex) {
        val extras = if (banglaMode) listOf("ক", "ম", "ল", "র", "ন", "প", "আ") else listOf("A", "E", "O", "M", "S", "T", "R")
        val neededExtras = extras.filter { it !in current.tiles }.shuffled().take(2)
        (current.tiles + neededExtras).shuffled().mapIndexed { idx, s -> idx to s }
    }

    val selectedIndices = remember(current.id, wordIndex) { mutableStateListOf<Int>() }
    var status by remember(current.id, wordIndex) { mutableStateOf<Boolean?>(null) } // true=solved, false=wrong

    val builtWord = selectedIndices.mapNotNull { id -> bankTiles.find { it.first == id }?.second }.joinToString("")
    val extras = LocalKidsThemeExtras.current
    val purpleText = if (extras.isDark) Color(0xFFC4B5FD) else BerryPurpleDeep
    val greenText = if (extras.isDark) Color(0xFF6EE7B7) else MintEmeraldDeep
    val amberBg = if (extras.isDark) Color(0xFF4A370C) else SunnyAmberSoft
    val amberFg = if (extras.isDark) Color(0xFFFCD34D) else SunnyAmberDeep

    Column(modifier = Modifier.fillMaxSize()) {
        KidsTopBar(
            titleBn = "বানান শেখা",
            subtitleEn = "Tap Letters To Spell!",
            onBack = onBack,
            stars = totalStars,
            isMuted = isMuted,
            onToggleMute = onToggleMute,
            accentColor = purpleText
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            FilterChip(
                selected = banglaMode,
                onClick = { banglaMode = true },
                label = { Text("বাংলা বানান", fontWeight = FontWeight.Bold) },
                modifier = Modifier.height(48.dp),
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = BerryPurple,
                    selectedLabelColor = Color.White
                )
            )
            FilterChip(
                selected = !banglaMode,
                onClick = { banglaMode = false },
                label = { Text("English Spelling", fontWeight = FontWeight.Bold) },
                modifier = Modifier.height(48.dp),
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = BerryPurple,
                    selectedLabelColor = Color.White
                )
            )
        }

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Surface(
                shape = RoundedCornerShape(30.dp),
                shadowElevation = 5.dp,
                border = BorderStroke(3.dp, BerryPurple.copy(alpha = 0.4f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Brush.verticalGradient(listOf(MaterialTheme.colorScheme.surface, MaterialTheme.colorScheme.primaryContainer)))
                        .padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Surface(
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.surface,
                        shadowElevation = 4.dp,
                        modifier = Modifier.size(102.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(text = current.emoji, fontSize = 54.sp)
                        }
                    }
                    Text(
                        text = if (banglaMode) "ইঙ্গিত: ${current.hintBn} (${current.meaningEn})" else "বাংলা অর্থ: ${current.hintBn}",
                        style = MaterialTheme.typography.titleMedium,
                        color = purpleText
                    )
                    SpeakPillButton(
                        onClick = {
                            if (banglaMode) onSpeakBn(current.word) else onSpeakEn(current.word)
                        },
                        labelBn = "শব্দটি শুনুন",
                        containerColor = BerryPurple
                    )
                }
            }

            // Answer Slots
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(10.dp, Alignment.CenterHorizontally),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                repeat(current.tiles.size) { slotIdx ->
                    val chosen = selectedIndices.getOrNull(slotIdx)?.let { id ->
                        bankTiles.find { it.first == id }?.second
                    }
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = when {
                            status == true -> MintEmerald
                            status == false -> CoralRed
                            chosen != null -> BerryPurple
                            else -> MaterialTheme.colorScheme.surface
                        },
                        border = BorderStroke(
                            width = 2.5.dp,
                            color = when {
                                status == true -> MintEmeraldDeep
                                status == false -> CoralRed
                                else -> BerryPurple
                            }
                        ),
                        modifier = Modifier.size(width = 66.dp, height = 68.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = chosen ?: "_",
                                fontFamily = BalooDa2FontFamily,
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 30.sp,
                                color = if (chosen != null) Color.White else BerryPurple.copy(alpha = 0.4f)
                            )
                        }
                    }
                }
            }

            if (status == true) {
                Text(
                    text = "মাশাআল্লাহ! সঠিক বানান: ${current.word} 🎉",
                    style = MaterialTheme.typography.titleLarge,
                    color = greenText
                )
            } else if (status == false) {
                Text(
                    text = "একটু ভুল হয়েছে, আবার চেষ্টা করো!",
                    style = MaterialTheme.typography.titleMedium,
                    color = if (extras.isDark) Color(0xFFFF8A92) else CoralRed
                )
            }

            // Letter Bank
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(10.dp, Alignment.CenterHorizontally),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                bankTiles.forEach { (id, label) ->
                    val used = selectedIndices.contains(id)
                    BounceSurface(
                        onClick = {
                            if (!used && status != true && selectedIndices.size < current.tiles.size) {
                                selectedIndices.add(id)
                                if (banglaMode) onSpeakBn(label) else onSpeakEn(label)
                                if (selectedIndices.size == current.tiles.size) {
                                    val attempt = selectedIndices.mapNotNull { idx ->
                                        bankTiles.find { it.first == idx }?.second
                                    }.joinToString("")
                                    if (attempt == current.word) {
                                        status = true
                                        onSolved(current.word)
                                        onSpeakBn("মাশাআল্লাহ! সঠিক বানান!")
                                    } else {
                                        status = false
                                        onOops()
                                        onSpeakBn("আবার চেষ্টা করো সোনা!")
                                    }
                                }
                            }
                        },
                        color = if (used) MaterialTheme.colorScheme.surfaceVariant else MaterialTheme.colorScheme.surface,
                        contentColor = if (used) MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f) else purpleText,
                        border = BorderStroke(2.dp, if (used) Color.Transparent else purpleText.copy(alpha = 0.7f)),
                        shape = RoundedCornerShape(18.dp),
                        shadowElevation = if (used) 0.dp else 3.dp,
                        modifier = Modifier.size(width = 68.dp, height = 64.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = label,
                                fontFamily = BalooDa2FontFamily,
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 28.sp
                            )
                        }
                    }
                }
            }

            // Action Controls
            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                BounceSurface(
                    onClick = {
                        if (selectedIndices.isNotEmpty() && status != true) {
                            selectedIndices.removeAt(selectedIndices.lastIndex)
                            status = null
                        }
                    },
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.5.dp, BerryPurple.copy(alpha = 0.4f)),
                    shape = RoundedCornerShape(50.dp),
                    modifier = Modifier.height(48.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Rounded.Backspace, contentDescription = "মুছুন", tint = purpleText)
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("মুছুন", fontWeight = FontWeight.Bold, color = purpleText)
                    }
                }

                BounceSurface(
                    onClick = {
                        if (status != true) {
                            val nextNeeded = current.tiles.getOrNull(selectedIndices.size)
                            val candidate = bankTiles.firstOrNull { it.second == nextNeeded && !selectedIndices.contains(it.first) }
                            if (candidate != null) {
                                selectedIndices.add(candidate.first)
                                status = null
                                if (selectedIndices.size == current.tiles.size) {
                                    val attempt = selectedIndices.mapNotNull { idx ->
                                        bankTiles.find { it.first == idx }?.second
                                    }.joinToString("")
                                    if (attempt == current.word) {
                                        status = true
                                        onSolved(current.word)
                                        onSpeakBn("মাশাআল্লাহ! সঠিক বানান!")
                                    }
                                }
                            }
                        }
                    },
                    color = amberBg,
                    contentColor = amberFg,
                    border = BorderStroke(1.5.dp, SunnyAmber),
                    shape = RoundedCornerShape(50.dp),
                    modifier = Modifier.height(48.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Rounded.Lightbulb, contentDescription = "হিন্ট", tint = amberFg)
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("হিন্ট", fontWeight = FontWeight.Bold, color = amberFg)
                    }
                }

                BounceSurface(
                    onClick = { wordIndex++ },
                    color = if (status == true) MintEmerald else BerryPurple,
                    contentColor = Color.White,
                    shape = RoundedCornerShape(50.dp),
                    modifier = Modifier.height(48.dp),
                    testTag = "spelling_next_button"
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 18.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Rounded.Refresh, contentDescription = "পরেরটি")
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("পরের শব্দ", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}
