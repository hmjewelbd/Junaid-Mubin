package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.Cake
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.RadioButtonUnchecked
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.age.AgeRoutineEngine
import com.example.data.model.AgeInfo
import com.example.data.model.DailyRoutineTask
import com.example.data.model.QuizTopic
import com.example.ui.components.BounceSurface
import com.example.ui.components.JunaidPhotoAvatar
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

@Composable
fun HomeScreen(
    ageInfo: AgeInfo,
    routineTasks: List<DailyRoutineTask>,
    completedRoutineIds: Set<String>,
    totalStars: Int,
    isMuted: Boolean,
    onToggleMute: () -> Unit,
    onToggleDarkMode: () -> Unit,
    onSpeak: (String) -> Unit,
    onToggleRoutineTask: (DailyRoutineTask) -> Unit,
    onNavigate: (AppScreen) -> Unit
) {
    val extras = LocalKidsThemeExtras.current
    val spotlight = remember(ageInfo.dateKey, ageInfo.years) {
        AgeRoutineEngine.getTodaySpotlightTitle(ageInfo)
    }

    val routineProgress = if (routineTasks.isEmpty()) 0f else {
        completedRoutineIds.size.toFloat() / routineTasks.size.toFloat()
    }

    Column(modifier = Modifier.fillMaxSize()) {
        KidsTopBar(
            titleBn = "জুনাইদ মুবিন",
            subtitleEn = "Junaid Mubin • ${extras.colorTheme.labelBn}",
            stars = totalStars,
            isMuted = isMuted,
            onToggleMute = onToggleMute,
            onToggleDarkMode = onToggleDarkMode,
            accentColor = MaterialTheme.colorScheme.primary
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Hero Greeting Card with Junaid's Photo & Age
            item {
                AnimatedVisibility(
                    visible = true,
                    enter = fadeIn(tween(400)) + slideInVertically { -20 }
                ) {
                    HeroJunaidCard(
                        ageInfo = ageInfo,
                        onSpeakGreeting = { onSpeak("${ageInfo.greetingBn} আজ তোমার বয়স ${ageInfo.formattedBanglaAge}") }
                    )
                }
            }

            // Birthday / Countdown Banner
            item {
                BirthdayWishBanner(
                    ageInfo = ageInfo,
                    onSpeak = { onSpeak(ageInfo.birthdayMessageBn) }
                )
            }

            // Daily Changing Spotlight Activity
            item {
                BounceSurface(
                    onClick = {
                        onSpeak(spotlight.first)
                        onNavigate(routeToScreen(spotlight.third))
                    },
                    shape = RoundedCornerShape(26.dp),
                    shadowElevation = 6.dp,
                    testTag = "daily_spotlight_card"
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                Brush.horizontalGradient(
                                    colors = listOf(BerryPurple, Color(0xFFEC4899))
                                )
                            )
                            .padding(18.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            Surface(
                                shape = CircleShape,
                                color = Color.White.copy(alpha = 0.25f),
                                modifier = Modifier.size(60.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(text = "🎯", fontSize = 30.sp)
                                }
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "আজকের বিশেষ খেলা ✨",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = SunnyAmberSoft
                                )
                                Text(
                                    text = spotlight.first,
                                    fontFamily = BalooDa2FontFamily,
                                    fontWeight = FontWeight.ExtraBold,
                                    fontSize = 23.sp,
                                    color = Color.White
                                )
                                Text(
                                    text = spotlight.second,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color.White.copy(alpha = 0.92f)
                                )
                            }
                        }
                    }
                }
            }

            // Quick Colorful Learning Tiles (2x2 + 2x2)
            item {
                Text(
                    text = "চলো খেলাচ্ছলে শিখি! 🚀",
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }

            item {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        QuickSubjectTile(
                            titleBn = "বাংলা বর্ণমালা",
                            subEn = "অ আ ক খ",
                            emoji = "অ",
                            bg = CoralRedSoft,
                            accent = CoralRedDeep,
                            onClick = { onNavigate(AppScreen.BanglaAlphabet) },
                            modifier = Modifier.weight(1f),
                            testTag = "home_tile_bangla"
                        )
                        QuickSubjectTile(
                            titleBn = "ইংরেজি",
                            subEn = "A – Z Phonics",
                            emoji = "🅰️",
                            bg = SkyBlueSoft,
                            accent = SkyBlueDeep,
                            onClick = { onNavigate(AppScreen.EnglishAlphabet) },
                            modifier = Modifier.weight(1f),
                            testTag = "home_tile_english"
                        )
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        QuickSubjectTile(
                            titleBn = "গণিত",
                            subEn = "সংখ্যা ও অঙ্ক",
                            emoji = "🔢",
                            bg = SunnyAmberSoft,
                            accent = SunnyAmberDeep,
                            onClick = { onNavigate(AppScreen.MathWorld) },
                            modifier = Modifier.weight(1f),
                            testTag = "home_tile_math"
                        )
                        QuickSubjectTile(
                            titleBn = "আরবি হরফ",
                            subEn = "ا ب ت ث",
                            emoji = "🕌",
                            bg = MintEmeraldSoft,
                            accent = MintEmeraldDeep,
                            onClick = { onNavigate(AppScreen.ArabicAlphabet) },
                            modifier = Modifier.weight(1f),
                            testTag = "home_tile_arabic"
                        )
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        QuickSubjectTile(
                            titleBn = "বানান শেখা",
                            subEn = "Spelling Game",
                            emoji = "🧩",
                            bg = BerryPurpleSoft,
                            accent = BerryPurple,
                            onClick = { onNavigate(AppScreen.SpellingGame) },
                            modifier = Modifier.weight(1f),
                            testTag = "home_tile_spelling"
                        )
                        QuickSubjectTile(
                            titleBn = "শব্দের অর্থ",
                            subEn = "Random নতুন!",
                            emoji = "📖",
                            bg = TangerineSoft,
                            accent = Tangerine,
                            onClick = { onNavigate(AppScreen.WordMeanings) },
                            modifier = Modifier.weight(1f),
                            testTag = "home_tile_meanings"
                        )
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        QuickSubjectTile(
                            titleBn = "ছবি দেখে নাম",
                            subEn = "বাংলা + English",
                            emoji = "🖼️",
                            bg = BubblegumPinkSoft,
                            accent = BubblegumPink,
                            onClick = { onNavigate(AppScreen.PictureToName) },
                            modifier = Modifier.weight(1f),
                            testTag = "home_tile_picture"
                        )
                        QuickSubjectTile(
                            titleBn = "মজার কুইজ",
                            subEn = "খেলো ও জিতো!",
                            emoji = "🎲",
                            bg = Color(0xFFCCFBF1),
                            accent = Color(0xFF0F766E),
                            onClick = { onNavigate(AppScreen.QuizPlay(QuizTopic.MIX)) },
                            modifier = Modifier.weight(1f),
                            testTag = "home_tile_quiz"
                        )
                    }
                }
            }

            // Daily Changing Age-Based Routine Header
            item {
                Surface(
                    shape = RoundedCornerShape(24.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(2.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.45f)),
                    shadowElevation = 3.dp
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "আজকের রুটিন 📅",
                                    style = MaterialTheme.typography.headlineSmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = ageInfo.dailyTipBn,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                            Surface(
                                shape = RoundedCornerShape(50.dp),
                                color = MaterialTheme.colorScheme.tertiaryContainer
                            ) {
                                Text(
                                    text = "${AgeRoutineEngine.toBanglaDigits(completedRoutineIds.size)}/${AgeRoutineEngine.toBanglaDigits(routineTasks.size)}",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.onTertiaryContainer,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                )
                            }
                        }
                        LinearProgressIndicator(
                            progress = { routineProgress },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(10.dp)
                                .clip(RoundedCornerShape(10.dp)),
                            color = MaterialTheme.colorScheme.tertiary,
                            trackColor = MaterialTheme.colorScheme.tertiaryContainer
                        )
                    }
                }
            }

            itemsIndexed(routineTasks, key = { _, t -> t.id }) { _, task ->
                val done = completedRoutineIds.contains(task.id)
                RoutineTaskRow(
                    task = task,
                    isDone = done,
                    onToggle = { onToggleRoutineTask(task) },
                    onOpenLinked = {
                        task.linkedRoute?.let { onNavigate(routeToScreen(it)) }
                    }
                )
            }

            item { Spacer(modifier = Modifier.height(16.dp)) }
        }
    }
}

@Composable
private fun HeroJunaidCard(
    ageInfo: AgeInfo,
    onSpeakGreeting: () -> Unit
) {
    val extras = LocalKidsThemeExtras.current
    Surface(
        shape = RoundedCornerShape(30.dp),
        shadowElevation = 6.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.linearGradient(
                        colors = listOf(
                            extras.heroGradientStart,
                            extras.heroGradientMid,
                            extras.heroGradientEnd
                        )
                    )
                )
                .padding(18.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                JunaidPhotoAvatar(
                    size = 96.dp,
                    borderWidth = 4.dp,
                    showGlow = false
                )
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = ageInfo.stageTitleBn,
                        style = MaterialTheme.typography.labelMedium,
                        color = SunnyAmberSoft,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = "জুনাইদ মুবিন",
                        fontFamily = BalooDa2FontFamily,
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 28.sp,
                        lineHeight = 32.sp,
                        color = Color.White
                    )
                    Surface(
                        shape = RoundedCornerShape(50.dp),
                        color = Color.White.copy(alpha = 0.24f)
                    ) {
                        Text(
                            text = "বয়স: ${ageInfo.formattedBanglaAge}",
                            style = MaterialTheme.typography.labelMedium,
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                    Text(
                        text = ageInfo.greetingBn,
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White.copy(alpha = 0.95f),
                        maxLines = 2
                    )
                }
                IconButton(
                    onClick = onSpeakGreeting,
                    modifier = Modifier.size(48.dp)
                ) {
                    Surface(
                        shape = CircleShape,
                        color = Color.White.copy(alpha = 0.28f),
                        modifier = Modifier.size(42.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                                contentDescription = "শুভেচ্ছা শুনুন",
                                tint = Color.White,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun BirthdayWishBanner(
    ageInfo: AgeInfo,
    onSpeak: () -> Unit
) {
    val extras = LocalKidsThemeExtras.current
    val bgColor = when {
        extras.isDark && ageInfo.isBirthdayToday -> Color(0xFF4E1D2C)
        extras.isDark -> MaterialTheme.colorScheme.surfaceVariant
        ageInfo.isBirthdayToday -> Color(0xFFFFE5EC)
        else -> SunnyAmberSoft
    }
    val borderColor = if (ageInfo.isBirthdayToday) CoralRed else SunnyAmber
    val iconTint = if (ageInfo.isBirthdayToday) CoralRed else if (extras.isDark) SunnyAmber else SunnyAmberDeep

    BounceSurface(
        onClick = onSpeak,
        color = bgColor,
        border = BorderStroke(2.dp, borderColor),
        shape = RoundedCornerShape(22.dp),
        shadowElevation = 2.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Surface(
                shape = CircleShape,
                color = MaterialTheme.colorScheme.surface,
                modifier = Modifier.size(48.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Rounded.Cake,
                        contentDescription = "জন্মদিন",
                        tint = iconTint,
                        modifier = Modifier.size(28.dp)
                    )
                }
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = if (ageInfo.isBirthdayToday) "শুভ জন্মদিন, জুনাইদ মুবিন! 🎉" else "জন্মদিনের শুভেচ্ছা ও কাউন্টডাউন 🎂",
                    style = MaterialTheme.typography.titleSmall,
                    color = iconTint,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = ageInfo.birthdayMessageBn,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }
    }
}

@Composable
fun QuickSubjectTile(
    titleBn: String,
    subEn: String,
    emoji: String,
    bg: Color,
    accent: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    testTag: String? = null
) {
    val extras = LocalKidsThemeExtras.current
    val cardBg = if (extras.isDark) MaterialTheme.colorScheme.surfaceVariant else bg
    val cardAccent = if (extras.isDark) accent.copy(red = (accent.red + 0.3f).coerceAtMost(1f), green = (accent.green + 0.3f).coerceAtMost(1f), blue = (accent.blue + 0.3f).coerceAtMost(1f)) else accent

    BounceSurface(
        onClick = onClick,
        color = cardBg,
        shape = RoundedCornerShape(24.dp),
        border = BorderStroke(2.dp, cardAccent.copy(alpha = 0.32f)),
        shadowElevation = 3.dp,
        testTag = testTag,
        modifier = modifier.height(104.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Surface(
                shape = CircleShape,
                color = MaterialTheme.colorScheme.surface,
                shadowElevation = 2.dp,
                modifier = Modifier.size(54.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(
                        text = emoji,
                        fontSize = 27.sp,
                        fontWeight = FontWeight.Bold,
                        color = cardAccent
                    )
                }
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = titleBn,
                    fontFamily = BalooDa2FontFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    lineHeight = 22.sp,
                    color = cardAccent,
                    maxLines = 2
                )
                Text(
                    text = subEn,
                    style = MaterialTheme.typography.labelSmall,
                    color = cardAccent.copy(alpha = 0.85f),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Composable
fun RoutineTaskRow(
    task: DailyRoutineTask,
    isDone: Boolean,
    onToggle: () -> Unit,
    onOpenLinked: () -> Unit
) {
    val extras = LocalKidsThemeExtras.current
    val doneAccent = if (extras.isDark) Color(0xFF6EE7B7) else MintEmeraldDeep
    val pendingAccent = if (extras.isDark) Color(0xFF7DD3FC) else SkyBlueDeep
    val starBg = if (extras.isDark) Color(0xFF4A370C) else SunnyAmberSoft
    val starFg = if (extras.isDark) Color(0xFFFCD34D) else SunnyAmberDeep
    val goBg = if (extras.isDark) Color(0xFF0E3A58) else SkyBlueSoft
    val goFg = if (extras.isDark) Color(0xFFBAE6FD) else SkyBlueDeep

    BounceSurface(
        onClick = onToggle,
        color = if (isDone) MaterialTheme.colorScheme.tertiaryContainer else MaterialTheme.colorScheme.surface,
        border = BorderStroke(
            width = if (isDone) 2.dp else 1.5.dp,
            color = if (isDone) MaterialTheme.colorScheme.tertiary else extras.subtleBorder
        ),
        shape = RoundedCornerShape(20.dp),
        shadowElevation = if (isDone) 1.dp else 2.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Icon(
                imageVector = if (isDone) Icons.Rounded.CheckCircle else Icons.Rounded.RadioButtonUnchecked,
                contentDescription = if (isDone) "সম্পন্ন" else "বাকি আছে",
                tint = if (isDone) doneAccent else CoralRed.copy(alpha = 0.8f),
                modifier = Modifier.size(30.dp)
            )
            Text(text = task.emoji, fontSize = 26.sp)
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = task.timeLabelBn,
                    style = MaterialTheme.typography.labelSmall,
                    color = if (isDone) doneAccent else pendingAccent
                )
                Text(
                    text = task.titleBn,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = task.subtitleBn,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Column(
                horizontalAlignment = Alignment.End,
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Surface(
                    shape = RoundedCornerShape(50.dp),
                    color = starBg,
                    contentColor = starFg
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Star,
                            contentDescription = null,
                            tint = starFg,
                            modifier = Modifier.size(14.dp)
                        )
                        Text(
                            text = "+${AgeRoutineEngine.toBanglaDigits(task.starReward)}",
                            style = MaterialTheme.typography.labelSmall,
                            color = starFg,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
                if (task.linkedRoute != null && !isDone) {
                    Surface(
                        onClick = onOpenLinked,
                        shape = RoundedCornerShape(50.dp),
                        color = goBg,
                        contentColor = goFg
                    ) {
                        Text(
                            text = "চলো →",
                            style = MaterialTheme.typography.labelSmall,
                            color = goFg,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                        )
                    }
                }
            }
        }
    }
}

private fun routeToScreen(route: String): AppScreen = when (route) {
    "bangla" -> AppScreen.BanglaAlphabet
    "english" -> AppScreen.EnglishAlphabet
    "math" -> AppScreen.MathWorld
    "arabic" -> AppScreen.ArabicAlphabet
    "gk" -> AppScreen.GeneralKnowledge
    "picture" -> AppScreen.PictureToName
    "spelling" -> AppScreen.SpellingGame
    "meanings" -> AppScreen.WordMeanings
    "quiz" -> AppScreen.QuizPlay(QuizTopic.MIX)
    "dua" -> AppScreen.IslamicDuas
    "adab" -> AppScreen.IslamicAdab
    else -> AppScreen.MainTabs()
}
