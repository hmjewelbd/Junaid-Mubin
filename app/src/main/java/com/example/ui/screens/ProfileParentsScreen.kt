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
import androidx.compose.material.icons.rounded.Checklist
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.MilitaryTech
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.SportsEsports
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.TrendingUp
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
import com.example.data.local.AppColorTheme
import com.example.data.model.AgeInfo
import com.example.ui.components.BounceSurface
import com.example.ui.components.JunaidPhotoAvatar
import com.example.ui.components.KidsTopBar
import com.example.ui.components.ParentalGateDialog
import com.example.ui.theme.BalooDa2FontFamily
import com.example.ui.theme.BerryPurple
import com.example.ui.theme.BubblegumPink
import com.example.ui.theme.CoralRed
import com.example.ui.theme.FredokaFontFamily
import com.example.ui.theme.LocalKidsThemeExtras
import com.example.ui.theme.MintEmerald
import com.example.ui.theme.SkyBlue
import com.example.ui.theme.SunnyAmber
import com.example.ui.theme.SunnyAmberDeep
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
    checklistDoneCount: Int,
    checklistTotalCount: Int,
    isMuted: Boolean,
    isDarkMode: Boolean,
    selectedTheme: AppColorTheme,
    onToggleDarkMode: () -> Unit,
    onSelectTheme: (AppColorTheme) -> Unit,
    onToggleMute: () -> Unit,
    onOpenParentsDashboard: () -> Unit,
    onOpenChecklist: () -> Unit,
    onOpenGames: () -> Unit,
    onSpeak: (String) -> Unit
) {
    val extras = LocalKidsThemeExtras.current
    val cs = MaterialTheme.colorScheme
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

    val badgeAccent = if (extras.isDark) Color(0xFFFCD34D) else SunnyAmberDeep
    val badgeUnlockedBg = if (extras.isDark) Color(0xFF4A370C) else Color(0xFFFFF3CC)

    Column(modifier = Modifier.fillMaxSize()) {
        KidsTopBar(
            titleBn = "জুনাইদের প্রোফাইল",
            subtitleEn = "Profile, Themes & Parents Zone",
            stars = totalStars,
            isMuted = isMuted,
            onToggleMute = onToggleMute,
            onToggleDarkMode = onToggleDarkMode,
            accentColor = cs.primary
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
                    color = cs.surface,
                    contentColor = cs.onSurface,
                    shadowElevation = 6.dp,
                    border = BorderStroke(3.dp, SunnyAmber.copy(alpha = 0.65f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                Brush.verticalGradient(
                                    listOf(cs.primaryContainer, cs.surface)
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
                            color = cs.primary
                        )
                        Text(
                            text = "Junaid Mubin",
                            fontFamily = FredokaFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp,
                            color = cs.secondary
                        )
                        Surface(
                            shape = RoundedCornerShape(50.dp),
                            color = cs.primaryContainer,
                            contentColor = cs.onPrimaryContainer,
                            border = BorderStroke(1.dp, cs.primary.copy(alpha = 0.35f))
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(
                                    Icons.Rounded.Cake,
                                    contentDescription = null,
                                    tint = cs.onPrimaryContainer,
                                    modifier = Modifier.size(18.dp)
                                )
                                Text(
                                    text = "জন্ম: ০৩ আগস্ট ২০২১",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = cs.onPrimaryContainer
                                )
                            }
                        }
                        Text(
                            text = "আজকের বয়স: ${ageInfo.formattedBanglaAge}",
                            style = MaterialTheme.typography.titleMedium,
                            color = cs.tertiary,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "পৃথিবীতে সুন্দর ${AgeRoutineEngine.toBanglaDigits(ageInfo.totalDays.toInt())} দিন! ✨",
                            style = MaterialTheme.typography.bodyMedium,
                            color = cs.onSurfaceVariant
                        )
                    }
                }
            }

            // Star Badges Showcase
            item {
                Surface(
                    shape = RoundedCornerShape(26.dp),
                    color = cs.surface,
                    contentColor = cs.onSurface,
                    border = BorderStroke(2.dp, SunnyAmber.copy(alpha = 0.5f)),
                    shadowElevation = 3.dp,
                    modifier = Modifier.fillMaxWidth()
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
                            Icon(Icons.Rounded.MilitaryTech, contentDescription = null, tint = badgeAccent)
                            Text(
                                text = "আমার জয় করা ব্যাজ",
                                style = MaterialTheme.typography.titleLarge,
                                color = cs.onSurface
                            )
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
                                        color = if (unlocked) badgeUnlockedBg else cs.surfaceVariant,
                                        border = BorderStroke(
                                            2.dp,
                                            if (unlocked) SunnyAmber else extras.subtleBorder
                                        ),
                                        modifier = Modifier.size(56.dp)
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Text(text = if (unlocked) emoji else "🔒", fontSize = 26.sp)
                                        }
                                    }
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Text(
                                        text = label,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = if (unlocked) badgeAccent else cs.onSurfaceVariant,
                                        fontWeight = if (unlocked) FontWeight.Bold else FontWeight.Medium,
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
                    color = cs.secondaryContainer,
                    contentColor = cs.onSecondaryContainer,
                    border = BorderStroke(1.5.dp, cs.secondary.copy(alpha = 0.45f)),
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
                            Text(
                                text = "বয়সভিত্তিক জন্মদিনের শুভেচ্ছা",
                                style = MaterialTheme.typography.titleMedium,
                                color = cs.onSecondaryContainer,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = ageInfo.birthdayMessageBn,
                                style = MaterialTheme.typography.bodySmall,
                                color = cs.onSecondaryContainer.copy(alpha = 0.88f)
                            )
                        }
                    }
                }
            }

            // Day/Night Mode & 5 App-Wide Color Themes Card
            item {
                Surface(
                    shape = RoundedCornerShape(26.dp),
                    color = cs.surface,
                    contentColor = cs.onSurface,
                    border = BorderStroke(2.dp, cs.primary.copy(alpha = 0.38f)),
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
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                Icon(
                                    imageVector = if (isDarkMode) Icons.Rounded.DarkMode else Icons.Rounded.LightMode,
                                    contentDescription = null,
                                    tint = cs.primary
                                )
                                Column {
                                    Text(
                                        text = if (isDarkMode) "নাইট মুড (রাতের মোড)" else "ডে মুড (দিনের মোড)",
                                        style = MaterialTheme.typography.titleMedium,
                                        color = cs.onSurface
                                    )
                                    Text(
                                        text = "চোখের আরামের জন্য ডে/নাইট বদলান",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = cs.onSurfaceVariant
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
                                tint = cs.primary
                            )
                            Text(
                                text = "পছন্দের কালার থিম বেছে নাও 🎨",
                                style = MaterialTheme.typography.titleMedium,
                                color = cs.onSurface
                            )
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            AppColorTheme.entries.forEach { theme ->
                                val isSelected = theme == selectedTheme
                                val swatchColor = Color(theme.swatchHex)
                                BounceSurface(
                                    onClick = { onSelectTheme(theme) },
                                    color = if (isSelected) swatchColor.copy(alpha = 0.24f) else cs.surfaceVariant,
                                    contentColor = cs.onSurface,
                                    border = BorderStroke(
                                        width = if (isSelected) 2.5.dp else 1.dp,
                                        color = if (isSelected) swatchColor else extras.subtleBorder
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
                                                color = swatchColor,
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
                                            color = cs.onSurface,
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
                    color = cs.surface,
                    contentColor = cs.onSurface,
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
                            Text(
                                text = "ভয়েস গাইডেন্স (সাউন্ড)",
                                style = MaterialTheme.typography.titleMedium,
                                color = cs.onSurface
                            )
                            Text(
                                text = if (isMuted) "এখন বন্ধ আছে" else "সব পড়া ও কুইজে ভয়েস চালু আছে",
                                style = MaterialTheme.typography.bodySmall,
                                color = cs.onSurfaceVariant
                            )
                        }
                        Switch(
                            checked = !isMuted,
                            onCheckedChange = { onToggleMute() }
                        )
                    }
                }
            }

            // 1. Parents Progress Tracker (protected with math gate)
            item {
                val pContainer = if (extras.isDark) Color(0xFF332056) else Color(0xFFEDE9FE)
                val pOnContainer = if (extras.isDark) Color(0xFFEDE9FE) else Color(0xFF4C1D95)
                val pCircle = if (extras.isDark) Color(0xFF7C3AED) else BerryPurple

                BounceSurface(
                    onClick = { showParentalGate = true },
                    color = pContainer,
                    contentColor = pOnContainer,
                    border = BorderStroke(2.dp, pCircle.copy(alpha = 0.55f)),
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
                            color = pCircle,
                            modifier = Modifier.size(54.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    Icons.Rounded.Lock,
                                    contentDescription = "বাবা-মায়ের জোন",
                                    tint = Color.White,
                                    modifier = Modifier.size(26.dp)
                                )
                            }
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "বাবা-মায়ের প্রোগ্রেস ট্র্যাকার",
                                fontFamily = BalooDa2FontFamily,
                                fontWeight = FontWeight.Bold,
                                fontSize = 20.sp,
                                color = pOnContainer
                            )
                            Text(
                                text = "আজকের রুটিন: ${AgeRoutineEngine.toBanglaDigits(routineCompleted)}/${AgeRoutineEngine.toBanglaDigits(routineTotal)} • বিস্তারিত দেখতে ট্যাপ করুন",
                                style = MaterialTheme.typography.bodySmall,
                                color = pOnContainer.copy(alpha = 0.85f)
                            )
                        }
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                            contentDescription = null,
                            tint = pOnContainer
                        )
                    }
                }
            }

            // 2. Directly after Progress Tracker: মুবিনের জন্য চেকলিস্ট (অভিভাবক পকেট চেকলিস্ট)
            item {
                val cContainer = cs.tertiaryContainer
                val cOnContainer = cs.onTertiaryContainer
                val cRatio = if (checklistTotalCount > 0) {
                    (checklistDoneCount.toFloat() / checklistTotalCount.toFloat()).coerceIn(0f, 1f)
                } else 0f

                BounceSurface(
                    onClick = onOpenChecklist,
                    color = cContainer,
                    contentColor = cOnContainer,
                    border = BorderStroke(2.dp, cs.tertiary.copy(alpha = 0.5f)),
                    shape = RoundedCornerShape(26.dp),
                    shadowElevation = 4.dp,
                    testTag = "open_parent_checklist_button"
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            Surface(
                                shape = CircleShape,
                                color = cs.tertiary,
                                modifier = Modifier.size(54.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        Icons.Rounded.Checklist,
                                        contentDescription = "মুবিনের জন্য চেকলিস্ট",
                                        tint = cs.onTertiary,
                                        modifier = Modifier.size(28.dp)
                                    )
                                }
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "মুবিনের জন্য চেকলিস্ট",
                                    fontFamily = BalooDa2FontFamily,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 20.sp,
                                    color = cOnContainer
                                )
                                Text(
                                    text = "অভিভাবক পকেট চেকলিস্ট • আজ সম্পন্ন: ${AgeRoutineEngine.toBanglaDigits(checklistDoneCount)}/${AgeRoutineEngine.toBanglaDigits(checklistTotalCount)}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = cOnContainer.copy(alpha = 0.85f)
                                )
                            }
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = null,
                                tint = cOnContainer
                            )
                        }
                        LinearProgressIndicator(
                            progress = { cRatio },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(8.dp)
                                .clip(RoundedCornerShape(8.dp)),
                            color = cs.tertiary,
                            trackColor = cs.surface.copy(alpha = 0.7f)
                        )
                    }
                }
            }

            // 3. Password-protected Parents Retro Games Corner at the VERY BOTTOM
            item {
                val gContainer = if (extras.isDark) Color(0xFF1F2A44) else Color(0xFFE0F2FE)
                val gOnContainer = if (extras.isDark) Color(0xFFE0F2FE) else Color(0xFF0C4A6E)
                val gBadge = if (extras.isDark) Color(0xFF0284C7) else Color(0xFF0369A1)

                BounceSurface(
                    onClick = onOpenGames,
                    color = gContainer,
                    contentColor = gOnContainer,
                    border = BorderStroke(2.dp, gBadge.copy(alpha = 0.55f)),
                    shape = RoundedCornerShape(26.dp),
                    shadowElevation = 4.dp,
                    testTag = "open_parents_games_button"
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
                            color = gBadge,
                            modifier = Modifier.size(54.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    Icons.Rounded.SportsEsports,
                                    contentDescription = "পাসওয়ার্ড সুরক্ষিত গেম কর্নার",
                                    tint = Color.White,
                                    modifier = Modifier.size(28.dp)
                                )
                            }
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(
                                    Icons.Rounded.Lock,
                                    contentDescription = null,
                                    tint = gOnContainer,
                                    modifier = Modifier.size(16.dp)
                                )
                                Text(
                                    text = "অভিভাবক গেম কর্নার",
                                    fontFamily = BalooDa2FontFamily,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 20.sp,
                                    color = gOnContainer
                                )
                            }
                            Text(
                                text = "৫টি আনলিমিটেড অফলাইন গেম (ডাইনো, স্নেক, ব্রেকার, ফ্ল্যাপি, ২০৪৮) • পাসওয়ার্ড সুরক্ষিত",
                                style = MaterialTheme.typography.bodySmall,
                                color = gOnContainer.copy(alpha = 0.85f)
                            )
                        }
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                            contentDescription = null,
                            tint = gOnContainer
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
    checklistDoneCount: Int,
    checklistTotalCount: Int,
    isMuted: Boolean,
    onToggleMute: () -> Unit,
    onToggleDarkMode: () -> Unit,
    onOpenChecklist: () -> Unit,
    onResetProgress: () -> Unit,
    onBack: () -> Unit
) {
    val extras = LocalKidsThemeExtras.current
    val cs = MaterialTheme.colorScheme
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
                    Text("হ্যাঁ, রিসেট করুন", color = Color.White)
                }
            },
            dismissButton = {
                TextButton(onClick = { confirmReset = false }) { Text("না") }
            }
        )
    }

    val subjectProgressRows = listOf(
        Triple("বাংলা বর্ণমালা", stats.learnedCountBySubject["bangla"] ?: 0, AlphabetContent.allBanglaLetters.size) to (if (extras.isDark) Color(0xFFFF8A92) else CoralRed),
        Triple("ইংরেজি বর্ণমালা", stats.learnedCountBySubject["english"] ?: 0, AlphabetContent.englishLetters.size) to (if (extras.isDark) Color(0xFF7DD3FC) else SkyBlue),
        Triple("গণিত সংখ্যা", stats.learnedCountBySubject["math"] ?: 0, KnowledgeContent.mathNumbers.size) to (if (extras.isDark) Color(0xFFFCD34D) else SunnyAmberDeep),
        Triple("আরবি হরফ", stats.learnedCountBySubject["arabic"] ?: 0, AlphabetContent.arabicLetters.size) to (if (extras.isDark) Color(0xFF6EE7B7) else MintEmerald),
        Triple("ছবি দেখে নাম", stats.learnedCountBySubject["picture"] ?: 0, KnowledgeContent.pictureCards.size) to (if (extras.isDark) Color(0xFFF472B6) else BubblegumPink),
        Triple("সাধারণ জ্ঞান", stats.learnedCountBySubject["gk"] ?: 0, KnowledgeContent.generalKnowledge.size) to (if (extras.isDark) Color(0xFF5EEAD4) else TealSplash),
        Triple("শব্দের অর্থ", stats.learnedCountBySubject["meaning"] ?: 0, WordsAndSpellingContent.wordMeanings.size) to (if (extras.isDark) Color(0xFFFB923C) else Tangerine),
        Triple("দোয়া সমূহ", stats.learnedCountBySubject["dua"] ?: 0, IslamicContent.dailyDuas.size) to (if (extras.isDark) Color(0xFF6EE7B7) else MintEmerald),
        Triple("ইসলামি আদব", stats.learnedCountBySubject["adab"] ?: 0, IslamicContent.islamicAdabList.size) to (if (extras.isDark) Color(0xFFC4B5FD) else BerryPurple)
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
            onToggleDarkMode = onToggleDarkMode,
            accentColor = cs.primary
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Summary Metric Cards
            item {
                val amberBg = if (extras.isDark) Color(0xFF4A370C) else Color(0xFFFFF3CC)
                val amberFg = if (extras.isDark) Color(0xFFFDE68A) else Color(0xFF92400E)
                val coralBg = if (extras.isDark) Color(0xFF4E1D24) else Color(0xFFFFE5E7)
                val coralFg = if (extras.isDark) Color(0xFFFFCCD0) else Color(0xFF9F1239)
                val purpleBg = if (extras.isDark) Color(0xFF332056) else Color(0xFFEDE9FE)
                val purpleFg = if (extras.isDark) Color(0xFFE9D5FF) else Color(0xFF5B21B6)
                val greenBg = if (extras.isDark) Color(0xFF0D3E2E) else Color(0xFFD1FAE5)
                val greenFg = if (extras.isDark) Color(0xFFA7F3D0) else Color(0xFF065F46)

                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        StatMetricCard("মোট তারা", "${AgeRoutineEngine.toBanglaDigits(stats.totalStars)} ⭐", amberBg, amberFg, Modifier.weight(1f))
                        StatMetricCard("নিয়মিত দিন", "${AgeRoutineEngine.toBanglaDigits(stats.streakDays)} দিন 🔥", coralBg, coralFg, Modifier.weight(1f))
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        StatMetricCard("কুইজ খেলেছে", "${AgeRoutineEngine.toBanglaDigits(stats.totalQuizzesPlayed)} বার", purpleBg, purpleFg, Modifier.weight(1f))
                        StatMetricCard("সঠিক উত্তর", "${AgeRoutineEngine.toBanglaDigits(stats.quizAccuracyPercent)}%", greenBg, greenFg, Modifier.weight(1f))
                    }
                }
            }

            // Age & Routine Summary
            item {
                Surface(
                    shape = RoundedCornerShape(24.dp),
                    color = cs.surface,
                    contentColor = cs.onSurface,
                    border = BorderStroke(1.5.dp, cs.primary.copy(alpha = 0.3f)),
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
                            Icon(Icons.Rounded.TrendingUp, contentDescription = null, tint = cs.primary)
                            Text("আজকের সারাংশ", style = MaterialTheme.typography.titleLarge, color = cs.primary)
                        }
                        Text("সন্তানের নাম: জুনাইদ মুবিন (DOB: ০৩ আগস্ট ২০২১)", style = MaterialTheme.typography.bodyMedium, color = cs.onSurface)
                        Text("বয়স: ${ageInfo.formattedBanglaAge} (${ageInfo.stageTitleBn})", style = MaterialTheme.typography.bodyMedium, color = cs.onSurfaceVariant)
                        Text(
                            "আজকের রুটিন সম্পন্ন: ${AgeRoutineEngine.toBanglaDigits(stats.routineCompletedToday)} / ${AgeRoutineEngine.toBanglaDigits(stats.routineTotalToday)}",
                            style = MaterialTheme.typography.titleSmall,
                            color = cs.tertiary
                        )
                    }
                }
            }

            // Quick link to Mubin's Parent Checklist
            item {
                BounceSurface(
                    onClick = onOpenChecklist,
                    color = cs.tertiaryContainer,
                    contentColor = cs.onTertiaryContainer,
                    border = BorderStroke(1.5.dp, cs.tertiary.copy(alpha = 0.45f)),
                    shape = RoundedCornerShape(22.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Icon(Icons.Rounded.Checklist, contentDescription = null, tint = cs.onTertiaryContainer, modifier = Modifier.size(28.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text("মুবিনের জন্য চেকলিস্ট", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = cs.onTertiaryContainer)
                            Text(
                                "আজ সম্পন্ন: ${AgeRoutineEngine.toBanglaDigits(checklistDoneCount)}/${AgeRoutineEngine.toBanglaDigits(checklistTotalCount)} • অভিভাবক পকেট চেকলিস্ট খুলুন",
                                style = MaterialTheme.typography.bodySmall,
                                color = cs.onTertiaryContainer.copy(alpha = 0.85f)
                            )
                        }
                        Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null, tint = cs.onTertiaryContainer)
                    }
                }
            }

            // Subject Progress Bars
            item {
                Surface(
                    shape = RoundedCornerShape(24.dp),
                    color = cs.surface,
                    contentColor = cs.onSurface,
                    border = BorderStroke(1.5.dp, extras.subtleBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text("বিষয়ভিত্তিক অগ্রগতি 📊", style = MaterialTheme.typography.titleLarge, color = cs.onSurface)
                        subjectProgressRows.forEach { (triple, barColor) ->
                            val (label, count, total) = triple
                            val ratio = if (total > 0) (count.toFloat() / total.toFloat()).coerceIn(0f, 1f) else 0f
                            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(label, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold, color = cs.onSurface)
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
                                    trackColor = barColor.copy(alpha = 0.18f)
                                )
                            }
                        }
                    }
                }
            }

            // Recent Quizzes
            item {
                Text("সাম্প্রতিক কুইজ ফলাফল 🎯", style = MaterialTheme.typography.titleLarge, color = cs.onBackground)
            }
            if (stats.recentQuizzes.isEmpty()) {
                item {
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = cs.surface,
                        contentColor = cs.onSurfaceVariant,
                        border = BorderStroke(1.dp, extras.subtleBorder),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "এখনো কোনো কুইজ খেলা হয়নি। কুইজ খেললে এখানে স্কোর দেখাবে।",
                            style = MaterialTheme.typography.bodyMedium,
                            color = cs.onSurfaceVariant,
                            modifier = Modifier.padding(16.dp)
                        )
                    }
                }
            } else {
                items(stats.recentQuizzes, key = { "q_${it.id}" }) { quiz ->
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = cs.surface,
                        contentColor = cs.onSurface,
                        border = BorderStroke(1.dp, extras.subtleBorder),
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
                                Text(quiz.topicLabelBn, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, color = cs.onSurface)
                                Text(dateFormatter.format(Date(quiz.playedAt)), style = MaterialTheme.typography.labelSmall, color = cs.onSurfaceVariant)
                            }
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text(
                                    text = "${AgeRoutineEngine.toBanglaDigits(quiz.score)}/${AgeRoutineEngine.toBanglaDigits(quiz.totalQuestions)}",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = cs.tertiary
                                )
                                Surface(
                                    shape = RoundedCornerShape(50.dp),
                                    color = if (extras.isDark) Color(0xFF4A370C) else Color(0xFFFFF3CC)
                                ) {
                                    val starFg = if (extras.isDark) Color(0xFFFCD34D) else Color(0xFF92400E)
                                    Row(modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp), verticalAlignment = Alignment.CenterVertically) {
                                        Icon(Icons.Rounded.Star, contentDescription = null, tint = starFg, modifier = Modifier.size(14.dp))
                                        Text("+${AgeRoutineEngine.toBanglaDigits(quiz.starsEarned)}", style = MaterialTheme.typography.labelSmall, color = starFg)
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
                    Text("সাম্প্রতিক কার্যক্রম ⭐", style = MaterialTheme.typography.titleLarge, color = cs.onBackground)
                }
                items(stats.recentEvents.take(8), key = { "ev_${it.id}" }) { ev ->
                    val starFg = if (extras.isDark) Color(0xFFFCD34D) else SunnyAmberDeep
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(14.dp))
                            .background(cs.surface)
                            .padding(horizontal = 14.dp, vertical = 10.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(ev.reasonBn, style = MaterialTheme.typography.bodyMedium, color = cs.onSurface, modifier = Modifier.weight(1f))
                        Text(
                            text = "+${AgeRoutineEngine.toBanglaDigits(ev.stars)}⭐",
                            style = MaterialTheme.typography.labelLarge,
                            color = starFg
                        )
                    }
                }
            }

            // Reset Option
            item {
                Spacer(modifier = Modifier.height(6.dp))
                val resetBg = if (extras.isDark) Color(0xFF4E1D24) else Color(0xFFFFE5E7)
                val resetFg = if (extras.isDark) Color(0xFFFFB4BC) else Color(0xFF9F1239)
                BounceSurface(
                    onClick = { confirmReset = true },
                    color = resetBg,
                    contentColor = resetFg,
                    border = BorderStroke(1.5.dp, resetFg.copy(alpha = 0.4f)),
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
        contentColor = accent,
        border = BorderStroke(1.5.dp, accent.copy(alpha = 0.3f))
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Text(label, style = MaterialTheme.typography.labelMedium, color = accent.copy(alpha = 0.88f))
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
