package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.LinearProgressIndicator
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.age.AgeRoutineEngine
import com.example.data.content.CuratedQuizBank
import com.example.data.content.QuizGenerator
import com.example.data.model.QuizQuestion
import com.example.data.model.QuizTopic
import com.example.ui.components.BounceSurface
import com.example.ui.components.KidsTopBar
import com.example.ui.components.SpeakPillButton
import com.example.ui.theme.ArabicFontFamily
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

@Composable
fun QuizHubScreen(
    totalStars: Int,
    isMuted: Boolean,
    onToggleMute: () -> Unit,
    onSelectTopic: (QuizTopic) -> Unit
) {
    val extras = LocalKidsThemeExtras.current
    val palette = listOf(
        BerryPurpleSoft to BerryPurple,
        CoralRedSoft to CoralRedDeep,
        SkyBlueSoft to SkyBlueDeep,
        SunnyAmberSoft to SunnyAmberDeep,
        MintEmeraldSoft to MintEmeraldDeep,
        BubblegumPinkSoft to BubblegumPink,
        TangerineSoft to Tangerine,
        Color(0xFFCCFBF1) to Color(0xFF0F766E)
    )

    Column(modifier = Modifier.fillMaxSize()) {
        KidsTopBar(
            titleBn = "রঙিন কুইজ জোন",
            subtitleEn = "${CuratedQuizBank.totalCuratedCount}+ Curated & Unlimited Quizzes",
            stars = totalStars,
            isMuted = isMuted,
            onToggleMute = onToggleMute,
            accentColor = MaterialTheme.colorScheme.primary
        )

        Surface(
            shape = RoundedCornerShape(22.dp),
            color = MaterialTheme.colorScheme.primaryContainer,
            border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.35f)),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 4.dp)
        ) {
            Text(
                text = "🎉 ${AgeRoutineEngine.toBanglaDigits(CuratedQuizBank.totalCuratedCount)}+ ইউনিক কুইজ ও ∞ আনলিমিটেড মোড! (অফলাইনেও চলে)",
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onPrimaryContainer,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp)
            )
        }

        Text(
            text = "কোন বিষয়ের কুইজ খেলতে চাও, জুনাইদ? 🎯",
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)
        )

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.weight(1f)
        ) {
            items(QuizTopic.entries.toList()) { topic ->
                val (bg, accent) = palette[topic.ordinal % palette.size]
                val cardBg = if (extras.isDark) MaterialTheme.colorScheme.surfaceVariant else bg
                val cardAccent = if (extras.isDark) {
                    Color(
                        red = (accent.red + 0.35f).coerceAtMost(1f),
                        green = (accent.green + 0.35f).coerceAtMost(1f),
                        blue = (accent.blue + 0.35f).coerceAtMost(1f)
                    )
                } else accent
                BounceSurface(
                    onClick = { onSelectTopic(topic) },
                    color = cardBg,
                    border = BorderStroke(2.5.dp, cardAccent.copy(alpha = 0.35f)),
                    shape = RoundedCornerShape(28.dp),
                    shadowElevation = 4.dp,
                    testTag = "quiz_topic_${topic.id}",
                    modifier = Modifier.height(152.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(14.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = MaterialTheme.colorScheme.surface,
                            shadowElevation = 3.dp,
                            modifier = Modifier.size(64.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(text = topic.emoji, fontSize = 32.sp, fontWeight = FontWeight.Bold, color = cardAccent)
                            }
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = topic.labelBn,
                            fontFamily = BalooDa2FontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp,
                            color = cardAccent,
                            textAlign = TextAlign.Center,
                            maxLines = 2
                        )
                        Text(
                            text = topic.labelEn,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun QuizPlayScreen(
    topic: QuizTopic,
    childAgeYears: Int,
    totalStars: Int,
    isMuted: Boolean,
    onToggleMute: () -> Unit,
    onSpeakBn: (String) -> Unit,
    onOops: () -> Unit,
    onQuizFinished: (QuizTopic, Int, Int) -> Unit,
    onBack: () -> Unit
) {
    var endlessMode by remember { mutableStateOf(false) }
    var sessionSeed by remember { mutableIntStateOf(0) }
    val seenPrompts = remember(topic, sessionSeed, endlessMode) { mutableStateListOf<String>() }

    val fixedQuestions = remember(topic, sessionSeed, childAgeYears) {
        QuizGenerator.generateQuestions(topic, count = 10, childAgeYears = childAgeYears)
    }
    var endlessCurrent by remember(topic, sessionSeed, endlessMode) {
        mutableStateOf(
            QuizGenerator.generateSingleQuestion(topic, childAgeYears).also {
                seenPrompts.add(it.promptBn + it.visualBig)
            }
        )
    }

    var currentIndex by remember(topic, sessionSeed, endlessMode) { mutableIntStateOf(0) }
    var answeredCount by remember(topic, sessionSeed, endlessMode) { mutableIntStateOf(0) }
    var score by remember(topic, sessionSeed, endlessMode) { mutableIntStateOf(0) }
    var pickedOption by remember(currentIndex, sessionSeed, endlessMode) { mutableStateOf<Int?>(null) }
    var finished by remember(topic, sessionSeed, endlessMode) { mutableStateOf(false) }

    val activeQuestion: QuizQuestion = if (endlessMode) endlessCurrent else fixedQuestions[currentIndex]
    val accent = MaterialTheme.colorScheme.primary

    Column(modifier = Modifier.fillMaxSize()) {
        KidsTopBar(
            titleBn = topic.labelBn,
            subtitleEn = if (endlessMode) "∞ আনলিমিটেড কুইজ মোড" else "১০টি প্রশ্নের রাউন্ড",
            onBack = onBack,
            stars = totalStars,
            isMuted = isMuted,
            onToggleMute = onToggleMute,
            accentColor = accent
        )

        if (!finished) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 2.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                FilterChip(
                    selected = !endlessMode,
                    onClick = { endlessMode = false },
                    label = { Text("১০টি প্রশ্ন", fontWeight = FontWeight.Bold) },
                    modifier = Modifier.height(48.dp),
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = accent,
                        selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                    )
                )
                FilterChip(
                    selected = endlessMode,
                    onClick = { endlessMode = true },
                    label = { Text("∞ আনলিমিটেড কুইজ", fontWeight = FontWeight.Bold) },
                    modifier = Modifier
                        .height(48.dp)
                        .clip(RoundedCornerShape(12.dp)),
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = accent,
                        selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                    )
                )
            }
        }

        if (finished) {
            val totalPlayed = if (endlessMode) answeredCount.coerceAtLeast(1) else fixedQuestions.size
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Surface(
                    shape = RoundedCornerShape(34.dp),
                    shadowElevation = 8.dp,
                    border = BorderStroke(3.dp, SunnyAmber),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                Brush.verticalGradient(
                                    listOf(MaterialTheme.colorScheme.secondaryContainer, MaterialTheme.colorScheme.surface)
                                )
                            )
                            .padding(28.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(text = if (score >= totalPlayed / 2) "🏆🎉" else "🌟👏", fontSize = 62.sp)
                        Text(
                            text = if (score == totalPlayed) "ওয়াও! সুপার চ্যাম্পিয়ন!" else "দারুণ খেলেছো জুনাইদ!",
                            fontFamily = BalooDa2FontFamily,
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 28.sp,
                            color = accent,
                            textAlign = TextAlign.Center
                        )
                        Text(
                            text = "তোমার স্কোর: ${AgeRoutineEngine.toBanglaDigits(score)} / ${AgeRoutineEngine.toBanglaDigits(totalPlayed)}",
                            style = MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.tertiary
                        )
                        Text(
                            text = "তুমি অনেক সুন্দর করে চেষ্টা করেছো! ⭐",
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurface,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        BounceSurface(
                            onClick = { sessionSeed++ },
                            color = accent,
                            contentColor = MaterialTheme.colorScheme.onPrimary,
                            shape = RoundedCornerShape(50.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(56.dp),
                            testTag = "quiz_play_again_button"
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text("আবার খেলো! 🔄", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            }
                        }
                        BounceSurface(
                            onClick = onBack,
                            color = MaterialTheme.colorScheme.secondaryContainer,
                            contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
                            shape = RoundedCornerShape(50.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(52.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text("অন্য কুইজ বেছে নাও", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }
        } else {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (endlessMode) {
                            "প্রশ্ন #${AgeRoutineEngine.toBanglaDigits(currentIndex + 1)} (∞)"
                        } else {
                            "প্রশ্ন ${AgeRoutineEngine.toBanglaDigits(currentIndex + 1)} / ${AgeRoutineEngine.toBanglaDigits(fixedQuestions.size)}"
                        },
                        style = MaterialTheme.typography.titleMedium,
                        color = accent
                    )
                    Text(
                        text = "স্কোর: ${AgeRoutineEngine.toBanglaDigits(score)} ⭐",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.secondary
                    )
                }

                if (!endlessMode) {
                    LinearProgressIndicator(
                        progress = { (currentIndex + 1).toFloat() / fixedQuestions.size.toFloat() },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(10.dp)
                            .clip(RoundedCornerShape(10.dp)),
                        color = accent,
                        trackColor = MaterialTheme.colorScheme.primaryContainer
                    )
                }

                AnimatedContent(
                    targetState = activeQuestion,
                    transitionSpec = {
                        (fadeIn(tween(240)) + scaleIn(initialScale = 0.92f)) togetherWith fadeOut(tween(180))
                    },
                    label = "quiz_card"
                ) { question ->
                    Surface(
                        shape = RoundedCornerShape(30.dp),
                        shadowElevation = 5.dp,
                        border = BorderStroke(3.dp, accent.copy(alpha = 0.35f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(
                                    Brush.verticalGradient(
                                        listOf(MaterialTheme.colorScheme.surface, MaterialTheme.colorScheme.primaryContainer)
                                    )
                                )
                                .padding(20.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text(
                                text = question.visualBig,
                                fontFamily = if (question.isArabicVisual) ArabicFontFamily else BalooDa2FontFamily,
                                fontSize = if (question.visualBig.length > 10) 28.sp else 54.sp,
                                lineHeight = if (question.visualBig.length > 10) 38.sp else 66.sp,
                                fontWeight = FontWeight.ExtraBold,
                                textAlign = TextAlign.Center,
                                color = accent
                            )
                            Text(
                                text = question.promptBn,
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.onSurface,
                                textAlign = TextAlign.Center
                            )
                            SpeakPillButton(
                                onClick = { onSpeakBn(question.speechText) },
                                labelBn = "প্রশ্ন শুনুন",
                                containerColor = accent
                            )
                        }
                    }
                }

                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    activeQuestion.options.forEachIndexed { idx, opt ->
                        val isAnswered = pickedOption != null
                        val isPicked = pickedOption == idx
                        val isCorrect = idx == activeQuestion.correctIndex
                        val bg = when {
                            isAnswered && isCorrect -> MintEmerald
                            isPicked && !isCorrect -> CoralRed
                            else -> MaterialTheme.colorScheme.surface
                        }
                        val fg = when {
                            isAnswered && (isCorrect || isPicked) -> Color.White
                            else -> MaterialTheme.colorScheme.onSurface
                        }
                        BounceSurface(
                            onClick = {
                                if (!isAnswered) {
                                    pickedOption = idx
                                    answeredCount++
                                    if (idx == activeQuestion.correctIndex) {
                                        score++
                                        onSpeakBn("সাবাশ! একদম ঠিক হয়েছে!")
                                    } else {
                                        onOops()
                                        onSpeakBn("আবার হবে! পরেরটা দারুণ হবে!")
                                    }
                                }
                            },
                            color = bg,
                            contentColor = fg,
                            border = BorderStroke(
                                width = 2.dp,
                                color = when {
                                    isAnswered && isCorrect -> MintEmeraldDeep
                                    isPicked && !isCorrect -> CoralRedDeep
                                    else -> accent.copy(alpha = 0.35f)
                                }
                            ),
                            shape = RoundedCornerShape(22.dp),
                            shadowElevation = 3.dp,
                            testTag = "quiz_option_$idx",
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(64.dp)
                        ) {
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier.padding(horizontal = 16.dp)
                            ) {
                                Text(
                                    text = opt,
                                    fontFamily = BalooDa2FontFamily,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 21.sp,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }
                }

                if (pickedOption != null) {
                    BounceSurface(
                        onClick = {
                            if (endlessMode) {
                                if (seenPrompts.size > 120) seenPrompts.clear()
                                val nextQ = QuizGenerator.generateSingleQuestion(
                                    topic = topic,
                                    childAgeYears = childAgeYears,
                                    avoidPrompts = seenPrompts.toSet()
                                )
                                seenPrompts.add(nextQ.promptBn + nextQ.visualBig)
                                endlessCurrent = nextQ
                                currentIndex++
                            } else {
                                if (currentIndex < fixedQuestions.lastIndex) {
                                    currentIndex++
                                } else {
                                    finished = true
                                    onQuizFinished(topic, score, fixedQuestions.size)
                                }
                            }
                        },
                        color = if (pickedOption == activeQuestion.correctIndex) MintEmeraldDeep else accent,
                        contentColor = Color.White,
                        shape = RoundedCornerShape(50.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp),
                        testTag = "quiz_next_button"
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = when {
                                    endlessMode -> "পরের নতুন প্রশ্ন! ∞"
                                    currentIndex < fixedQuestions.lastIndex -> "পরের প্রশ্ন! →"
                                    else -> "ফলাফল দেখো! 🏆"
                                },
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }

                if (endlessMode && answeredCount > 0) {
                    BounceSurface(
                        onClick = {
                            finished = true
                            onQuizFinished(topic, score, answeredCount)
                        },
                        color = MaterialTheme.colorScheme.secondaryContainer,
                        contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
                        shape = RoundedCornerShape(50.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = "শেষ করে তারা জমা নাও ⭐ (${AgeRoutineEngine.toBanglaDigits(answeredCount)}টি খেলা হয়েছে)",
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }
    }
}
