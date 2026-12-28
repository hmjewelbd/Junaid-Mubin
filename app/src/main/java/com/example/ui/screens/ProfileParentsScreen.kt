package com.example.ui.screens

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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Cake
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.MilitaryTech
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.TrendingUp
import com.example.data.local.AppColorTheme
import com.example.ui.theme.LocalKidsThemeExtras
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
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
import com.example.data.content.AlphabetContent
import com.example.data.content.IslamicContent
import com.example.data.content.KnowledgeContent
import com.example.data.content.WordsAndSpellingContent
import com.example.data.model.AgeInfo
import com.example.ui.components.BounceSurface
import com.example.ui.components.JunaidPhotoAvatar
import com.example.ui.components.KidsTopBar
import com.example.ui.components.ParentalGateDialog
import com.example.ui.theme.BalooDa2FontFamily
import com.example.ui.theme.BerryPurple
import com.example.ui.theme.BerryPurpleDeep
import com.example.ui.theme.BerryPurpleSoft
import com.example.ui.theme.BubblegumPink
import com.example.ui.theme.CoralRed
import com.example.ui.theme.CoralRedDeep
import com.example.ui.theme.CoralRedSoft
import com.example.ui.theme.FredokaFontFamily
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
import com.example.ui.theme.TealSplash
import com.example.ui.viewmodel.ParentsDashboardStats
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun ProfileScreen(
    ageInfo: AgeInfo,
    totalStars: Int,
    routineCompleted: Int,
    routineTotal: Int,
    isMuted: Boolean,
    isDarkMode: Boolean,
    selectedTheme: AppColorTheme,
    onToggleDarkMode: () -> Unit,
    onSelectTheme: (AppColorTheme) -> Unit,
    onToggleMute: () -> Unit,
    onOpenParentsDashboard: () -> Unit,
    onSpeak: (String) -> Unit
) {
    val extras = LocalKidsThemeExtras.current
    var showParentalGate by remember { mutableStateOf(false) }

    if (showParentalGate) {
        ParentalGateDialog(
            onSuccess = {
                showParentalGate = false
                onOpenParentsDashboard()
            },
            onDismiss = { showParentalGate = false }
        )
    }

    val badges = listOf(
        Triple("⭐", "নতুন তারা", totalStars >= 5),
        Triple("🚀", "দ্রুত শিক্ষার্থী", totalStars >= 20),
        Triple("🏆", "সুপার হিরো", totalStars >= 50),
        Triple("👑", "জুনাইদ চ্যাম্প", totalStars >= 100)
    )

    Column(modifier = Modifier.fillMaxSize()) {
        KidsTopBar(
            titleBn = "জুনাইদের প্রোফাইল",
            subtitleEn = "Profile, Themes & Parents Zone",
            stars = totalStars,
            isMuted = isMuted,
            onToggleMute = onToggleMute,
            onToggleDarkMode = onToggleDarkMode,
            accentColor = MaterialTheme.colorScheme.primary
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Child Profile Hero Card
            item {
                Surface(
                    shape = RoundedCornerShape(32.dp),
                    shadowElevation = 6.dp,
                    border = BorderStroke(3.dp, SunnyAmber.copy(alpha = 0.6f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                Brush.verticalGradient(
                                    listOf(
                                        MaterialTheme.colorScheme.primaryContainer,
                                        MaterialTheme.colorScheme.surface
                                    )
                                )
                            )
                            .padding(22.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        JunaidPhotoAvatar(size = 132.dp, borderWidth = 6.dp, showGlow = true)
                        Text(
                            text = "জুনাইদ মুবিন",
                            fontFamily = BalooDa2FontFamily,
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 32.sp,
                            color = CoralRedDeep
                        )
                        Text(
                            text = "Junaid Mubin",
                            fontFamily = FredokaFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp,
                            color = SkyBlueDeep
                        )
                        Surface(
                            shape = RoundedCornerShape(50.dp),
                            color = CoralRedSoft
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(Icons.Rounded.Cake, contentDescription = null, tint = CoralRedDeep, modifier = Modifier.size(18.dp))
                                Text(
                                    text = "জন্ম: ০৩ আগস্ট ২০২১",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = CoralRedDeep
                                )
                            }
                        }
                        Text(
                            text = "আজকের বয়স: ${ageInfo.formattedBanglaAge}",
                            style = MaterialTheme.typography.titleMedium,
                            color = MintEmeraldDeep,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "পৃথিবীতে সুন্দর ${AgeRoutineEngine.toBanglaDigits(ageInfo.totalDays.toInt())} দিন! ✨",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            // Star Badges Showcase
            item {
                Surface(
                    shape = RoundedCornerShape(26.dp),
                    color = Color.White,
                    border = BorderStroke(2.dp, SunnyAmber.copy(alpha = 0.45f)),
                    shadowElevation = 3.dp
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(Icons.Rounded.MilitaryTech, contentDescription = null, tint = SunnyAmberDeep)
                            Text("আমার জয় করা ব্যাজ", style = MaterialTheme.typography.titleLarge)
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            badges.forEach { (emoji, label, unlocked) ->
                                Column(
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Surface(
                                        shape = CircleShape,
                                        color = if (unlocked) SunnyAmberSoft else Color(0xFFF3F4F6),
                                        border = BorderStroke(2.dp, if (unlocked) SunnyAmber else Color(0xFFE5E7EB)),
                                        modifier = Modifier.size(56.dp)
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Text(text = if (unlocked) emoji else "🔒", fontSize = 26.sp)
                                        }
                                    }
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = label,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = if (unlocked) SunnyAmberDeep else Color.Gray,
                                        textAlign = TextAlign.Center
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Birthday Greeting Button
            item {
                BounceSurface(
                    onClick = { onSpeak(ageInfo.birthdayMessageBn) },
                    color = SkyBlueSoft,
                    border = BorderStroke(1.5.dp, SkyBlue.copy(alpha = 0.35f)),
                    shape = RoundedCornerShape(22.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text("🎂", fontSize = 30.sp)
                        Column(modifier = Modifier.weight(1f)) {
                            Text("বয়সভিত্তিক জন্মদিনের শুভেচ্ছা", style = MaterialTheme.typography.titleMedium, color = SkyBlueDeep)
                            Text(ageInfo.birthdayMessageBn, style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
            }

            // Day/Night Mode & 5 App-Wide Color Themes Card
            item {
                Surface(
                    shape = RoundedCornerShape(26.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(2.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.35f)),
                    shadowElevation = 3.dp,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    imageVector = if (isDarkMode) Icons.Rounded.DarkMode else Icons.Rounded.LightMode,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary
                                )
                                Column {
                                    Text(
                                        text = if (isDarkMode) "নাইট মুড (রাতের মোড)" else "ডে মুড (দিনের মোড)",
                                        style = MaterialTheme.typography.titleMedium
                                    )
                                    Text(
                                        text = "চোখের আরামের জন্য ডে/নাইট বদলান",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                            Switch(
                                checked = isDarkMode,
                                onCheckedChange = { onToggleDarkMode() }
                            )
                        }

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Palette,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = "পছন্দের কালার থিম বেছে নাও 🎨",
                                style = MaterialTheme.typography.titleMedium
                            )
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            AppColorTheme.entries.forEach { theme ->
                                val isSelected = theme == selectedTheme
                                BounceSurface(
                                    onClick = { onSelectTheme(theme) },
                                    color = if (isSelected) Color(theme.swatchHex).copy(alpha = 0.22f) else MaterialTheme.colorScheme.surfaceVariant,
                                    border = BorderStroke(
                                        width = if (isSelected) 2.5.dp else 1.dp,
                                        color = if (isSelected) Color(theme.swatchHex) else Color.Transparent
                                    ),
                                    shape = RoundedCornerShape(18.dp),
                                    shadowElevation = if (isSelected) 4.dp else 0.dp,
                                    testTag = "theme_swatch_${theme.id}",
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Column(
                                        modifier = Modifier.padding(vertical = 10.dp, horizontal = 2.dp),
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                        verticalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Surface(
                                                shape = CircleShape,
                                                color = Color(theme.swatchHex),
                                                modifier = Modifier.size(30.dp)
                                            ) {}
                                            if (isSelected) {
                                                Icon(
                                                    imageVector = Icons.Rounded.CheckCircle,
                                                    contentDescription = "নির্বাচিত",
                                                    tint = Color.White,
                                                    modifier = Modifier.size(18.dp)
                                                )
                                            }
                                        }
                                        Text(
                                            text = theme.labelBn.substringBefore(" "),
                                            style = MaterialTheme.typography.labelSmall,
                                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                            color = MaterialTheme.colorScheme.onSurface,
                                            maxLines = 1
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Voice Guidance Toggle Row
            item {
                Surface(
                    shape = RoundedCornerShape(22.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.5.dp, extras.subtleBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("ভয়েস গাইডেন্স (সাউন্ড)", style = MaterialTheme.typography.titleMedium)
                            Text(
                                text = if (isMuted) "এখন বন্ধ আছে" else "সব পড়া ও কুইজে ভয়েস চালু আছে",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Switch(
                            checked = !isMuted,
                            onCheckedChange = { onToggleMute() }
                        )
                    }
                }
            }

            // Discreet Parents Zone inside Profile (protected with simple math gate!)
            item {
                BounceSurface(
                    onClick = { showParentalGate = true },
                    color = BerryPurpleSoft,
                    border = BorderStroke(2.dp, BerryPurple.copy(alpha = 0.45f)),
                    shape = RoundedCornerShape(26.dp),
                    shadowElevation = 4.dp,
                    testTag = "open_parents_zone_button"
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = BerryPurple,
                            modifier = Modifier.size(54.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(Icons.Rounded.Lock, contentDescription = "বাবা-মায়ের জোন", tint = Color.White, modifier = Modifier.size(26.dp))
                            }
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "বাবা-মায়ের প্রোগ্রেস ট্র্যাকার",
                                fontFamily = BalooDa2FontFamily,
                                fontWeight = FontWeight.Bold,
                                fontSize = 20.sp,
                                color = BerryPurpleDeep
                            )
                            Text(
                                text = "আজকের রুটিন: ${AgeRoutineEngine.toBanglaDigits(routineCompleted)}/${AgeRoutineEngine.toBanglaDigits(routineTotal)} • বিস্তারিত দেখতে ট্যাপ করুন",
                                style = MaterialTheme.typography.bodySmall,
                                color = BerryPurpleDeep.copy(alpha = 0.85f)
                            )
                        }
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                            contentDescription = null,
                            tint = BerryPurpleDeep
                        )
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(16.dp)) }
        }
    }
}

@Composable
fun ParentsDashboardScreen(
    ageInfo: AgeInfo,
    stats: ParentsDashboardStats,
    isMuted: Boolean,
    onToggleMute: () -> Unit,
    onResetProgress: () -> Unit,
    onBack: () -> Unit
) {
    var confirmReset by remember { mutableStateOf(false) }

    if (confirmReset) {
        AlertDialog(
            onDismissRequest = { confirmReset = false },
            title = { Text("প্রোগ্রেস রিসেট করবেন?") },
            text = { Text("জুনাইদের সব তারা, শেখা বর্ণ ও কুইজের ফলাফল মুছে যাবে। আপনি কি নিশ্চিত?") },
            confirmButton = {
                Button(
                    onClick = {
                        confirmReset = false
                        onResetProgress()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = CoralRed)
                ) {
                    Text("হ্যাঁ, রিসেট করুন")
                }
            },
            dismissButton = {
                TextButton(onClick = { confirmReset = false }) { Text("না") }
            }
        )
    }

    val subjectProgressRows = listOf(
        Triple("বাংলা বর্ণমালা", stats.learnedCountBySubject["bangla"] ?: 0, AlphabetContent.allBanglaLetters.size) to CoralRed,
        Triple("ইংরেজি বর্ণমালা", stats.learnedCountBySubject["english"] ?: 0, AlphabetContent.englishLetters.size) to SkyBlue,
        Triple("গণিত সংখ্যা", stats.learnedCountBySubject["math"] ?: 0, KnowledgeContent.mathNumbers.size) to SunnyAmberDeep,
        Triple("আরবি হরফ", stats.learnedCountBySubject["arabic"] ?: 0, AlphabetContent.arabicLetters.size) to MintEmerald,
        Triple("ছবি দেখে নাম", stats.learnedCountBySubject["picture"] ?: 0, KnowledgeContent.pictureCards.size) to BubblegumPink,
        Triple("সাধারণ জ্ঞান", stats.learnedCountBySubject["gk"] ?: 0, KnowledgeContent.generalKnowledge.size) to TealSplash,
        Triple("শব্দের অর্থ", stats.learnedCountBySubject["meaning"] ?: 0, WordsAndSpellingContent.wordMeanings.size) to Tangerine,
        Triple("দোয়া সমূহ", stats.learnedCountBySubject["dua"] ?: 0, IslamicContent.dailyDuas.size) to MintEmeraldDeep,
        Triple("ইসলামি আদব", stats.learnedCountBySubject["adab"] ?: 0, IslamicContent.islamicAdabList.size) to BerryPurple
    )

    val dateFormatter = remember { SimpleDateFormat("dd MMM, hh:mm a", Locale.US) }

    Column(modifier = Modifier.fillMaxSize()) {
        KidsTopBar(
            titleBn = "বাবা-মায়ের ড্যাশবোর্ড",
            subtitleEn = "Parents Progress Tracker",
            onBack = onBack,
            stars = stats.totalStars,
            isMuted = isMuted,
            onToggleMute = onToggleMute,
            accentColor = BerryPurple
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Summary Metric Cards
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        StatMetricCard("মোট তারা", "${AgeRoutineEngine.toBanglaDigits(stats.totalStars)} ⭐", SunnyAmberSoft, SunnyAmberDeep, Modifier.weight(1f))
                        StatMetricCard("নিয়মিত দিন", "${AgeRoutineEngine.toBanglaDigits(stats.streakDays)} দিন 🔥", CoralRedSoft, CoralRedDeep, Modifier.weight(1f))
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        StatMetricCard("কুইজ খেলেছে", "${AgeRoutineEngine.toBanglaDigits(stats.totalQuizzesPlayed)} বার", BerryPurpleSoft, BerryPurpleDeep, Modifier.weight(1f))
                        StatMetricCard("সঠিক উত্তর", "${AgeRoutineEngine.toBanglaDigits(stats.quizAccuracyPercent)}%", MintEmeraldSoft, MintEmeraldDeep, Modifier.weight(1f))
                    }
                }
            }

            // Age & Routine Summary
            item {
                Surface(
                    shape = RoundedCornerShape(24.dp),
                    color = Color.White,
                    border = BorderStroke(1.5.dp, BerryPurple.copy(alpha = 0.25f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(Icons.Rounded.TrendingUp, contentDescription = null, tint = BerryPurple)
                            Text("আজকের সারাংশ", style = MaterialTheme.typography.titleLarge, color = BerryPurpleDeep)
                        }
                        Text("সন্তানের নাম: জুনাইদ মুবিন (DOB: ০৩ আগস্ট ২০২১)", style = MaterialTheme.typography.bodyMedium)
                        Text("বয়স: ${ageInfo.formattedBanglaAge} (${ageInfo.stageTitleBn})", style = MaterialTheme.typography.bodyMedium)
                        Text(
                            "আজকের রুটিন সম্পন্ন: ${AgeRoutineEngine.toBanglaDigits(stats.routineCompletedToday)} / ${AgeRoutineEngine.toBanglaDigits(stats.routineTotalToday)}",
                            style = MaterialTheme.typography.titleSmall,
                            color = MintEmeraldDeep
                        )
                    }
                }
            }

            // Subject Progress Bars
            item {
                Surface(
                    shape = RoundedCornerShape(24.dp),
                    color = Color.White,
                    border = BorderStroke(1.5.dp, Color(0xFFF1DEC4)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text("বিষয়ভিত্তিক অগ্রগতি 📊", style = MaterialTheme.typography.titleLarge)
                        subjectProgressRows.forEach { (triple, barColor) ->
                            val (label, count, total) = triple
                            val ratio = if (total > 0) (count.toFloat() / total.toFloat()).coerceIn(0f, 1f) else 0f
                            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(label, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
                                    Text(
                                        "${AgeRoutineEngine.toBanglaDigits(count)} / ${AgeRoutineEngine.toBanglaDigits(total)}",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = barColor
                                    )
                                }
                                LinearProgressIndicator(
                                    progress = { ratio },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(10.dp)
                                        .clip(RoundedCornerShape(10.dp)),
                                    color = barColor,
                                    trackColor = barColor.copy(alpha = 0.14f)
                                )
                            }
                        }
                    }
                }
            }

            // Recent Quizzes
            item {
                Text("সাম্প্রতিক কুইজ ফলাফল 🎯", style = MaterialTheme.typography.titleLarge)
            }
            if (stats.recentQuizzes.isEmpty()) {
                item {
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = Color.White,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "এখনো কোনো কুইজ খেলা হয়নি। কুইজ খেললে এখানে স্কোর দেখাবে।",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(16.dp)
                        )
                    }
                }
            } else {
                items(stats.recentQuizzes, key = { "q_${it.id}" }) { quiz ->
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = Color.White,
                        border = BorderStroke(1.dp, Color(0xFFF1DEC4)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column {
                                Text(quiz.topicLabelBn, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                Text(dateFormatter.format(Date(quiz.playedAt)), style = MaterialTheme.typography.labelSmall, color = Color.Gray)
                            }
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text(
                                    text = "${AgeRoutineEngine.toBanglaDigits(quiz.score)}/${AgeRoutineEngine.toBanglaDigits(quiz.totalQuestions)}",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MintEmeraldDeep
                                )
                                Surface(shape = RoundedCornerShape(50.dp), color = SunnyAmberSoft) {
                                    Row(modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp), verticalAlignment = Alignment.CenterVertically) {
                                        Icon(Icons.Rounded.Star, contentDescription = null, tint = SunnyAmberDeep, modifier = Modifier.size(14.dp))
                                        Text("+${AgeRoutineEngine.toBanglaDigits(quiz.starsEarned)}", style = MaterialTheme.typography.labelSmall, color = SunnyAmberDeep)
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Recent Activity Events
            if (stats.recentEvents.isNotEmpty()) {
                item {
                    Text("সাম্প্রতিক কার্যক্রম ⭐", style = MaterialTheme.typography.titleLarge)
                }
                items(stats.recentEvents.take(8), key = { "ev_${it.id}" }) { ev ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(14.dp))
                            .background(Color.White)
                            .padding(horizontal = 14.dp, vertical = 10.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(ev.reasonBn, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.weight(1f))
                        Text(
                            text = "+${AgeRoutineEngine.toBanglaDigits(ev.stars)}⭐",
                            style = MaterialTheme.typography.labelLarge,
                            color = SunnyAmberDeep
                        )
                    }
                }
            }

            // Reset Option
            item {
                Spacer(modifier = Modifier.height(6.dp))
                BounceSurface(
                    onClick = { confirmReset = true },
                    color = CoralRedSoft,
                    contentColor = CoralRedDeep,
                    border = BorderStroke(1.5.dp, CoralRed.copy(alpha = 0.4f)),
                    shape = RoundedCornerShape(20.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Icon(Icons.Rounded.DeleteOutline, contentDescription = null, modifier = Modifier.size(20.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("সব প্রোগ্রেস রিসেট করুন", fontWeight = FontWeight.Bold)
                    }
                }
                Spacer(modifier = Modifier.height(20.dp))
            }
        }
    }
}

@Composable
private fun StatMetricCard(
    label: String,
    value: String,
    bg: Color,
    accent: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(22.dp),
        color = bg,
        border = BorderStroke(1.5.dp, accent.copy(alpha = 0.25f))
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Text(label, style = MaterialTheme.typography.labelMedium, color = accent.copy(alpha = 0.85f))
            Text(
                text = value,
                fontFamily = BalooDa2FontFamily,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 24.sp,
                color = accent
            )
        }
    }
}
