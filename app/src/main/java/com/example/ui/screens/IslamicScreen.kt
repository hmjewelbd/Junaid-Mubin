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
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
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
import com.example.data.content.IslamicContent
import com.example.data.model.QuizTopic
import com.example.ui.components.BounceSurface
import com.example.ui.components.KidsTopBar
import com.example.ui.components.SpeakPillButton
import com.example.ui.theme.ArabicFontFamily
import com.example.ui.theme.BalooDa2FontFamily
import com.example.ui.theme.LocalKidsThemeExtras
import com.example.ui.theme.MintEmerald
import com.example.ui.theme.MintEmeraldDeep
import com.example.ui.theme.MintEmeraldSoft
import com.example.ui.theme.SunnyAmber
import com.example.ui.theme.SunnyAmberDeep
import com.example.ui.theme.SunnyAmberSoft

@Composable
fun IslamicHubScreen(
    initialTab: Int = 0,
    onBack: (() -> Unit)? = null,
    learnedKeys: Set<String>,
    totalStars: Int,
    isMuted: Boolean,
    onToggleMute: () -> Unit,
    onSpeakAr: (String, String) -> Unit,
    onSpeakBn: (String) -> Unit,
    onMarkLearned: (String, String, String) -> Unit,
    onStartIslamicQuiz: (QuizTopic) -> Unit
) {
    var tab by remember { mutableIntStateOf(initialTab) } // 0 = Duas, 1 = Adab
    val extras = LocalKidsThemeExtras.current

    Column(modifier = Modifier.fillMaxSize()) {
        KidsTopBar(
            titleBn = "দোয়া ও ইসলামি আদব",
            subtitleEn = "Daily Duas & Islamic Manners",
            onBack = onBack,
            stars = totalStars,
            isMuted = isMuted,
            onToggleMute = onToggleMute,
            accentColor = MintEmeraldDeep
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            FilterChip(
                selected = tab == 0,
                onClick = { tab = 0 },
                label = { Text("🤲 দোয়া সমূহ (${IslamicContent.dailyDuas.size})", fontWeight = FontWeight.Bold) },
                modifier = Modifier.height(48.dp),
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = MintEmerald,
                    selectedLabelColor = Color.White
                )
            )
            FilterChip(
                selected = tab == 1,
                onClick = { tab = 1 },
                label = { Text("🌸 আদব-কায়দা (${IslamicContent.islamicAdabList.size})", fontWeight = FontWeight.Bold) },
                modifier = Modifier.height(48.dp),
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = MintEmerald,
                    selectedLabelColor = Color.White
                )
            )
        }

        BounceSurface(
            onClick = { onStartIslamicQuiz(QuizTopic.ISLAMIC) },
            color = if (extras.isDark) Color(0xFF4A370C) else SunnyAmberSoft,
            contentColor = if (extras.isDark) Color(0xFFFCD34D) else SunnyAmberDeep,
            border = BorderStroke(1.5.dp, SunnyAmber),
            shape = RoundedCornerShape(20.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp)
                .height(48.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Text(
                    text = "🌙 দোয়া ও আদব নিয়ে মজার কুইজ খেলো!",
                    style = MaterialTheme.typography.titleSmall,
                    color = if (extras.isDark) Color(0xFFFCD34D) else SunnyAmberDeep,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        if (tab == 0) {
            LazyColumn(
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                items(IslamicContent.dailyDuas, key = { it.id }) { dua ->
                    val done = learnedKeys.contains("dua:${dua.id}")
                    val cardAccent = if (extras.isDark) MaterialTheme.colorScheme.tertiary else MintEmeraldDeep
                    Surface(
                        shape = RoundedCornerShape(28.dp),
                        shadowElevation = 4.dp,
                        border = BorderStroke(2.dp, if (done) MintEmerald else cardAccent.copy(alpha = 0.35f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(
                                    Brush.verticalGradient(
                                        listOf(
                                            MaterialTheme.colorScheme.surface,
                                            if (done) MaterialTheme.colorScheme.tertiaryContainer else MaterialTheme.colorScheme.surfaceVariant
                                        )
                                    )
                                )
                                .padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Surface(
                                    shape = CircleShape,
                                    color = MaterialTheme.colorScheme.tertiaryContainer,
                                    modifier = Modifier.size(48.dp)
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Text(text = dua.emoji, fontSize = 26.sp)
                                    }
                                }
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = dua.titleBn,
                                        fontFamily = BalooDa2FontFamily,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 20.sp,
                                        color = cardAccent
                                    )
                                    Text(
                                        text = "কখন পড়বে: ${dua.whenToReadBn}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }

                            Surface(
                                shape = RoundedCornerShape(18.dp),
                                color = MaterialTheme.colorScheme.surface,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = dua.arabic,
                                    fontFamily = ArabicFontFamily,
                                    fontSize = 28.sp,
                                    lineHeight = 44.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = cardAccent,
                                    textAlign = TextAlign.Center,
                                    modifier = Modifier.padding(14.dp)
                                )
                            }

                            Text(
                                text = "উচ্চারণ: ${dua.pronunciationBn}",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "অর্থ: ${dua.meaningBn}",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                text = dua.meaningEn,
                                style = MaterialTheme.typography.bodySmall,
                                color = cardAccent
                            )

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                SpeakPillButton(
                                    onClick = { onSpeakAr(dua.arabic, "${dua.titleBn}। ${dua.pronunciationBn}") },
                                    labelBn = "দোয়া শুনুন",
                                    containerColor = MintEmerald,
                                    modifier = Modifier.weight(1f)
                                )
                                BounceSurface(
                                    onClick = { onMarkLearned("dua", dua.id, "দোয়া: ${dua.titleBn}") },
                                    color = if (done) MintEmeraldDeep else Color(0xFFD97706),
                                    contentColor = Color.White,
                                    shape = RoundedCornerShape(50.dp),
                                    modifier = Modifier.height(48.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 16.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Icon(
                                            imageVector = if (done) Icons.Rounded.CheckCircle else Icons.Rounded.Star,
                                            contentDescription = null,
                                            modifier = Modifier.size(18.dp)
                                        )
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text(if (done) "মুখস্থ ✓" else "শিখেছি +১⭐", fontWeight = FontWeight.Bold)
                                    }
                                }
                            }
                        }
                    }
                }
                item { Spacer(modifier = Modifier.height(12.dp)) }
            }
        } else {
            LazyColumn(
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(IslamicContent.islamicAdabList, key = { it.id }) { adab ->
                    val done = learnedKeys.contains("adab:${adab.id}")
                    val cardAccent = if (extras.isDark) MaterialTheme.colorScheme.tertiary else MintEmeraldDeep
                    BounceSurface(
                        onClick = {
                            onSpeakBn("${adab.titleBn}। ${adab.ruleBn} ${adab.storyTipBn}")
                            onMarkLearned("adab", adab.id, "আদব: ${adab.titleBn}")
                        },
                        color = if (done) MaterialTheme.colorScheme.tertiaryContainer else MaterialTheme.colorScheme.surface,
                        border = BorderStroke(2.dp, if (done) MintEmerald else SunnyAmber.copy(alpha = 0.5f)),
                        shape = RoundedCornerShape(26.dp),
                        shadowElevation = 3.dp
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Surface(
                                    shape = CircleShape,
                                    color = MaterialTheme.colorScheme.secondaryContainer,
                                    modifier = Modifier.size(58.dp)
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Text(text = adab.emoji, fontSize = 30.sp)
                                    }
                                }
                                Column(modifier = Modifier.weight(1f)) {
                                    Surface(
                                        shape = RoundedCornerShape(50.dp),
                                        color = MaterialTheme.colorScheme.tertiaryContainer
                                    ) {
                                        Text(
                                            text = adab.badgeBn,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = cardAccent,
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                        )
                                    }
                                    Text(
                                        text = adab.titleBn,
                                        fontFamily = BalooDa2FontFamily,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 21.sp,
                                        color = cardAccent
                                    )
                                    Text(
                                        text = adab.titleEn,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                if (done) {
                                    Icon(
                                        imageVector = Icons.Rounded.CheckCircle,
                                        contentDescription = "শেখা হয়েছে",
                                        tint = cardAccent,
                                        modifier = Modifier.size(28.dp)
                                    )
                                }
                            }
                            Text(
                                text = adab.ruleBn,
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = MaterialTheme.colorScheme.secondaryContainer,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = "💡 সুন্দর কথা: ${adab.storyTipBn}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                                    fontWeight = FontWeight.SemiBold,
                                    modifier = Modifier.padding(10.dp)
                                )
                            }
                        }
                    }
                }
                item { Spacer(modifier = Modifier.height(12.dp)) }
            }
        }
    }
}
