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
import androidx.compose.material3.LinearProgressIndicator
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.age.AgeRoutineEngine
import com.example.data.content.QuizGenerator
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
            subtitleEn = "Play Cute Quizzes & Win Stars!",
            stars = totalStars,
            isMuted = isMuted,
            onToggleMute = onToggleMute,
            accentColor = BerryPurple
        )

        Text(
            text = "কোন বিষয়ের কুইজ খেলতে চাও, জুনাইদ? 🎯",
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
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
                BounceSurface(
                    onClick = { onSelectTopic(topic) },
                    color = bg,
                    border = BorderStroke(2.5.dp, accent.copy(alpha = 0.35f)),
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
                            color = Color.White,
                            shadowElevation = 3.dp,
                            modifier = Modifier.size(64.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(text = topic.emoji, fontSize = 32.sp, fontWeight = FontWeight.Bold, color = accent)
                            }
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = topic.labelBn,
                            fontFamily = BalooDa2FontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp,
                            color = accent,
                            textAlign = TextAlign.Center,
                            maxLines = 2
                        )
                        Text(
                            text = topic.labelEn,
                            style = MaterialTheme.typography.labelSmall,
                            color = accent.copy(alpha = 0.8f),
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
    var sessionSeed by remember { mutableIntStateOf(0) }
    val questions = remember(topic, sessionSeed, childAgeYears) {
        QuizGenerator.generateQuestions(topic, count = 6, childAgeYears = childAgeYears)
    }
    var currentIndex by remember(topic, sessionSeed) { mutableIntStateOf(0) }
    var score by remember(topic, sessionSeed) { mutableIntStateOf(0) }
    var pickedOption by remember(currentIndex, sessionSeed) { mutableStateOf<Int?>(null) }
    var finished by remember(topic, sessionSeed) { mutableStateOf(false) }

    Column(modifier = Modifier.fillMaxSize()) {
        KidsTopBar(
            titleBn = topic.labelBn,
            subtitleEn = topic.labelEn,
            onBack = onBack,
            stars = totalStars,
            isMuted = isMuted,
            onToggleMute = onToggleMute,
            accentColor = BerryPurple
        )

        if (finished) {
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
                            .background(Brush.verticalGradient(listOf(SunnyAmberSoft, Color.White)))
                            .padding(28.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = if (score >= 4) "🏆🎉" else "🌟👏",
                            fontSize = 62.sp
                        )
                        Text(
                            text = if (score == questions.size) "ওয়াও! সুপার চ্যাম্পিয়ন!" else "দারুণ খেলেছো জুনাইদ!",
                            fontFamily = BalooDa2FontFamily,
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 28.sp,
                            color = CoralRedDeep,
                            textAlign = TextAlign.Center
                        )
                        Text(
                            text = "তোমার স্কোর: ${AgeRoutineEngine.toBanglaDigits(score)} / ${AgeRoutineEngine.toBanglaDigits(questions.size)}",
                            style = MaterialTheme.typography.headlineSmall,
                            color = MintEmeraldDeep
                        )
                        Text(
                            text = "তুমি অনেক সুন্দর করে চেষ্টা করেছো! ⭐",
                            style = MaterialTheme.typography.bodyLarge,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        BounceSurface(
                            onClick = { sessionSeed++ },
                            color = CoralRed,
                            contentColor = Color.White,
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
                            color = SkyBlueSoft,
                            contentColor = SkyBlueDeep,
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
            val q = questions[currentIndex]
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
                        text = "প্রশ্ন ${AgeRoutineEngine.toBanglaDigits(currentIndex + 1)} / ${AgeRoutineEngine.toBanglaDigits(questions.size)}",
                        style = MaterialTheme.typography.titleMedium,
                        color = BerryPurple
                    )
                    Text(
                        text = "স্কোর: ${AgeRoutineEngine.toBanglaDigits(score)} ⭐",
                        style = MaterialTheme.typography.titleMedium,
                        color = SunnyAmberDeep
                    )
                }

                LinearProgressIndicator(
                    progress = { (currentIndex + 1).toFloat() / questions.size.toFloat() },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(10.dp)
                        .clip(RoundedCornerShape(10.dp)),
                    color = BerryPurple,
                    trackColor = BerryPurpleSoft
                )

                AnimatedContent(
                    targetState = q,
                    transitionSpec = {
                        (fadeIn(tween(240)) + scaleIn(initialScale = 0.92f)) togetherWith fadeOut(tween(180))
                    },
                    label = "quiz_card"
                ) { question ->
                    Surface(
                        shape = RoundedCornerShape(30.dp),
                        shadowElevation = 5.dp,
                        border = BorderStroke(3.dp, BerryPurple.copy(alpha = 0.35f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(Brush.verticalGradient(listOf(Color.White, BerryPurpleSoft)))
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
                                color = BerryPurple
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
                                containerColor = BerryPurple
                            )
                        }
                    }
                }

                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    q.options.forEachIndexed { idx, opt ->
                        val isAnswered = pickedOption != null
                        val isPicked = pickedOption == idx
                        val isCorrect = idx == q.correctIndex
                        val bg = when {
                            isAnswered && isCorrect -> MintEmerald
                            isPicked && !isCorrect -> CoralRed
                            else -> Color.White
                        }
                        val fg = when {
                            isAnswered && (isCorrect || isPicked) -> Color.White
                            else -> MaterialTheme.colorScheme.onSurface
                        }
                        BounceSurface(
                            onClick = {
                                if (!isAnswered) {
                                    pickedOption = idx
                                    if (idx == q.correctIndex) {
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
                                    else -> BerryPurple.copy(alpha = 0.35f)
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
                            if (currentIndex < questions.lastIndex) {
                                currentIndex++
                            } else {
                                finished = true
                                onQuizFinished(topic, score, questions.size)
                            }
                        },
                        color = if (pickedOption == q.correctIndex) MintEmeraldDeep else SkyBlue,
                        contentColor = Color.White,
                        shape = RoundedCornerShape(50.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp),
                        testTag = "quiz_next_button"
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = if (currentIndex < questions.lastIndex) "পরের প্রশ্ন! →" else "ফলাফল দেখো! 🏆",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }
    }
}
