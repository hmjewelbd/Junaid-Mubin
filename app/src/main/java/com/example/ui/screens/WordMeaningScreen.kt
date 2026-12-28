package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Shuffle
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.content.WordsAndSpellingContent
import com.example.data.model.QuizTopic
import com.example.ui.components.BounceSurface
import com.example.ui.components.KidsTopBar
import com.example.ui.components.SpeakPillButton
import com.example.ui.theme.BalooDa2FontFamily
import com.example.ui.theme.FredokaFontFamily
import com.example.ui.theme.LocalKidsThemeExtras
import com.example.ui.theme.MintEmerald
import com.example.ui.theme.SkyBlue
import com.example.ui.theme.SunnyAmber
import com.example.ui.theme.Tangerine
import com.example.ui.theme.TangerineSoft

@Composable
fun WordMeaningScreen(
    learnedKeys: Set<String>,
    totalStars: Int,
    isMuted: Boolean,
    onToggleMute: () -> Unit,
    onSpeakBn: (String) -> Unit,
    onSpeakEn: (String) -> Unit,
    onMarkLearned: (String, String, String) -> Unit,
    onStartQuiz: (QuizTopic) -> Unit,
    onBack: () -> Unit
) {
    val categories = remember {
        listOf("সব") + WordsAndSpellingContent.wordMeanings.map { it.category }.distinct()
    }
    var selectedCat by remember { mutableStateOf("সব") }
    val pool = remember(selectedCat) {
        if (selectedCat == "সব") WordsAndSpellingContent.wordMeanings
        else WordsAndSpellingContent.wordMeanings.filter { it.category == selectedCat }
    }
    var current by remember(selectedCat) { mutableStateOf(pool.random()) }
    var revealMeaning by remember(current.id) { mutableStateOf(true) }
    val isLearned = learnedKeys.contains("meaning:${current.id}")

    fun pickRandomNext() {
        val candidates = pool.filter { it.id != current.id }
        current = if (candidates.isNotEmpty()) candidates.random() else pool.random()
        revealMeaning = true
    }

    Column(modifier = Modifier.fillMaxSize()) {
        KidsTopBar(
            titleBn = "শব্দের অর্থ (Random)",
            subtitleEn = "Unlimited Random Words",
            onBack = onBack,
            stars = totalStars,
            isMuted = isMuted,
            onToggleMute = onToggleMute,
            accentColor = Tangerine
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            categories.forEach { cat ->
                FilterChip(
                    selected = selectedCat == cat,
                    onClick = { selectedCat = cat },
                    label = { Text(cat, fontWeight = FontWeight.Bold) },
                    modifier = Modifier.height(48.dp),
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = Tangerine,
                        selectedLabelColor = Color.White
                    )
                )
            }
        }

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            val extras = LocalKidsThemeExtras.current
            AnimatedContent(
                targetState = current,
                transitionSpec = {
                    (fadeIn(tween(260)) + scaleIn(initialScale = 0.88f)) togetherWith fadeOut(tween(180))
                },
                label = "random_word",
                modifier = Modifier.pointerInput(pool, current.id) {
                    var dragSum = 0f
                    detectHorizontalDragGestures(
                        onDragEnd = {
                            if (dragSum < -70f || dragSum > 70f) {
                                pickRandomNext()
                            }
                            dragSum = 0f
                        },
                        onHorizontalDrag = { _, dragAmount -> dragSum += dragAmount }
                    )
                }
            ) { item ->
                Surface(
                    shape = RoundedCornerShape(34.dp),
                    shadowElevation = 7.dp,
                    border = BorderStroke(3.dp, Tangerine.copy(alpha = 0.45f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                Brush.verticalGradient(
                                    listOf(
                                        MaterialTheme.colorScheme.surface,
                                        MaterialTheme.colorScheme.secondaryContainer
                                    )
                                )
                            )
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Surface(
                            shape = RoundedCornerShape(50.dp),
                            color = MaterialTheme.colorScheme.surface
                        ) {
                            Text(
                                text = item.category,
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                            )
                        }

                        Surface(
                            shape = CircleShape,
                            color = MaterialTheme.colorScheme.surface,
                            shadowElevation = 4.dp,
                            modifier = Modifier.size(110.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(text = item.emoji, fontSize = 58.sp)
                            }
                        }

                        Text(
                            text = item.wordEn,
                            fontFamily = FredokaFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 40.sp,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = "উচ্চারণ: ${item.pronunciationBn}",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        if (revealMeaning) {
                            Surface(
                                shape = RoundedCornerShape(22.dp),
                                color = MaterialTheme.colorScheme.surface,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(
                                    modifier = Modifier.padding(14.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Text(
                                        text = "অর্থ: ${item.wordBn}",
                                        fontFamily = BalooDa2FontFamily,
                                        fontWeight = FontWeight.ExtraBold,
                                        fontSize = 30.sp,
                                        color = if (extras.isDark) Color(0xFF6EE7B7) else MintEmerald
                                    )
                                    Text(
                                        text = item.exampleEn,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = if (extras.isDark) Color(0xFF7DD3FC) else SkyBlue,
                                        textAlign = TextAlign.Center
                                    )
                                    Text(
                                        text = item.exampleBn,
                                        style = MaterialTheme.typography.bodyLarge,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        textAlign = TextAlign.Center
                                    )
                                }
                            }
                        }

                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            SpeakPillButton(
                                onClick = {
                                    onSpeakEn(item.wordEn)
                                },
                                labelBn = "ইংরেজি",
                                containerColor = SkyBlue
                            )
                            SpeakPillButton(
                                onClick = {
                                    onSpeakBn("${item.wordBn}। ${item.exampleBn}")
                                },
                                labelBn = "বাংলা",
                                containerColor = Tangerine
                            )
                        }
                    }
                }
            }

            // Big Shuffle Random Button
            BounceSurface(
                onClick = {
                    val candidates = pool.filter { it.id != current.id }
                    val next = if (candidates.isNotEmpty()) candidates.random() else pool.random()
                    current = next
                    revealMeaning = true
                    onSpeakEn(next.wordEn)
                },
                color = Tangerine,
                contentColor = Color.White,
                shape = RoundedCornerShape(50.dp),
                shadowElevation = 6.dp,
                testTag = "random_word_button",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Icon(Icons.Rounded.Shuffle, contentDescription = "নতুন শব্দ", modifier = Modifier.size(26.dp))
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = "Random নতুন শব্দ দেখাও!",
                        fontFamily = BalooDa2FontFamily,
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 22.sp
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                BounceSurface(
                    onClick = { onMarkLearned("meaning", current.id, "শব্দের অর্থ: ${current.wordEn}") },
                    color = if (isLearned) MintEmerald else SunnyAmber,
                    contentColor = Color.White,
                    shape = RoundedCornerShape(22.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(54.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Icon(
                            imageVector = if (isLearned) Icons.Rounded.CheckCircle else Icons.Rounded.Star,
                            contentDescription = null,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = if (isLearned) "শেখা হয়েছে!" else "শিখেছি +১⭐",
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
                BounceSurface(
                    onClick = { onStartQuiz(QuizTopic.MEANING) },
                    color = SkyBlue,
                    contentColor = Color.White,
                    shape = RoundedCornerShape(22.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(54.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text("🎮 অর্থ কুইজ", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}
