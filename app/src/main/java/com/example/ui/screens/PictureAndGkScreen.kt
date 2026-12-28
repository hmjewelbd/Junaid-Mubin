package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.content.KnowledgeContent
import com.example.data.model.QuizTopic
import com.example.ui.components.BounceSurface
import com.example.ui.components.KidsTopBar
import com.example.ui.theme.BalooDa2FontFamily
import com.example.ui.theme.BubblegumPink
import com.example.ui.theme.FredokaFontFamily
import com.example.ui.theme.LocalKidsThemeExtras
import com.example.ui.theme.MintEmerald
import com.example.ui.theme.MintEmeraldSoft
import com.example.ui.theme.TealSplash

@Composable
fun PictureToNameScreen(
    learnedKeys: Set<String>,
    totalStars: Int,
    isMuted: Boolean,
    onToggleMute: () -> Unit,
    onSpeakBn: (String) -> Unit,
    onMarkLearned: (String, String, String) -> Unit,
    onStartQuiz: (QuizTopic) -> Unit,
    onBack: () -> Unit
) {
    val categories = remember {
        listOf("সব") + KnowledgeContent.pictureCards.map { it.category }.distinct()
    }
    var selectedCat by remember { mutableStateOf("সব") }
    val filtered = remember(selectedCat) {
        if (selectedCat == "সব") KnowledgeContent.pictureCards
        else KnowledgeContent.pictureCards.filter { it.category == selectedCat }
    }

    Column(modifier = Modifier.fillMaxSize()) {
        KidsTopBar(
            titleBn = "ছবি দেখে নাম",
            subtitleEn = "বাংলা + English Flashcards",
            onBack = onBack,
            stars = totalStars,
            isMuted = isMuted,
            onToggleMute = onToggleMute,
            accentColor = BubblegumPink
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
                        selectedContainerColor = BubblegumPink,
                        selectedLabelColor = Color.White
                    )
                )
            }
        }

        BounceSurface(
            onClick = { onStartQuiz(QuizTopic.PICTURE) },
            color = BubblegumPink,
            contentColor = Color.White,
            shape = RoundedCornerShape(20.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp)
                .height(52.dp),
            testTag = "picture_quiz_cta"
        ) {
            Box(contentAlignment = Alignment.Center) {
                Text(
                    text = "🎮 ছবি দেখে নাম কুইজ খেলো!",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        val extras = LocalKidsThemeExtras.current
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.weight(1f)
        ) {
            items(filtered, key = { it.id }) { card ->
                val done = learnedKeys.contains("picture:${card.id}")
                val cardBg = if (extras.isDark) MaterialTheme.colorScheme.surfaceVariant else Color(card.colorHex)
                val nameAccent = if (extras.isDark) MaterialTheme.colorScheme.primary else BubblegumPink
                BounceSurface(
                    onClick = {
                        onSpeakBn("${card.nameBn}। ইংরেজিতে ${card.nameEn}")
                        onMarkLearned("picture", card.id, "ছবি: ${card.nameBn}")
                    },
                    color = cardBg,
                    border = BorderStroke(
                        width = if (done) 2.5.dp else 1.5.dp,
                        color = if (done) MintEmerald else nameAccent.copy(alpha = 0.25f)
                    ),
                    shape = RoundedCornerShape(26.dp),
                    shadowElevation = 3.dp
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = MaterialTheme.colorScheme.surface,
                            shadowElevation = 2.dp,
                            modifier = Modifier.size(84.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(text = card.emoji, fontSize = 46.sp)
                            }
                        }
                        Text(
                            text = card.nameBn,
                            fontFamily = BalooDa2FontFamily,
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 23.sp,
                            color = MaterialTheme.colorScheme.onSurface,
                            textAlign = TextAlign.Center
                        )
                        Text(
                            text = card.nameEn,
                            fontFamily = FredokaFontFamily,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 17.sp,
                            color = nameAccent,
                            textAlign = TextAlign.Center
                        )
                        if (done) {
                            Surface(
                                shape = RoundedCornerShape(50.dp),
                                color = if (extras.isDark) Color(0xFF0D3E2E) else MintEmeraldSoft
                            ) {
                                Text(
                                    text = "শেখা হয়েছে ✓",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (extras.isDark) Color(0xFF6EE7B7) else MintEmerald,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun GeneralKnowledgeScreen(
    learnedKeys: Set<String>,
    totalStars: Int,
    isMuted: Boolean,
    onToggleMute: () -> Unit,
    onSpeakBn: (String) -> Unit,
    onMarkLearned: (String, String, String) -> Unit,
    onBack: () -> Unit
) {
    val categories = remember {
        listOf("সব") + KnowledgeContent.generalKnowledge.map { it.category }.distinct()
    }
    var selectedCat by remember { mutableStateOf("সব") }
    val itemsList = remember(selectedCat) {
        if (selectedCat == "সব") KnowledgeContent.generalKnowledge
        else KnowledgeContent.generalKnowledge.filter { it.category == selectedCat }
    }

    Column(modifier = Modifier.fillMaxSize()) {
        KidsTopBar(
            titleBn = "সাধারণ জ্ঞান",
            subtitleEn = "General Knowledge For Kids",
            onBack = onBack,
            stars = totalStars,
            isMuted = isMuted,
            onToggleMute = onToggleMute,
            accentColor = TealSplash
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
                        selectedContainerColor = TealSplash,
                        selectedLabelColor = Color.White
                    )
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        val extras = LocalKidsThemeExtras.current
        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(itemsList, key = { it.id }) { gk ->
                val done = learnedKeys.contains("gk:${gk.id}")
                BounceSurface(
                    onClick = {
                        onSpeakBn("${gk.titleBn}। ${gk.factBn}")
                        onMarkLearned("gk", gk.id, "সাধারণ জ্ঞান: ${gk.titleBn}")
                    },
                    color = if (done) MaterialTheme.colorScheme.tertiaryContainer else MaterialTheme.colorScheme.surface,
                    border = BorderStroke(2.dp, if (done) MintEmerald else TealSplash.copy(alpha = 0.35f)),
                    shape = RoundedCornerShape(24.dp),
                    shadowElevation = 3.dp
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
                            color = if (extras.isDark) MaterialTheme.colorScheme.surfaceVariant else Color(0xFFCCFBF1),
                            modifier = Modifier.size(64.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(text = gk.emoji, fontSize = 34.sp)
                            }
                        }
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(3.dp)
                        ) {
                            Text(
                                text = gk.category,
                                style = MaterialTheme.typography.labelSmall,
                                color = if (extras.isDark) Color(0xFF5EEAD4) else TealSplash,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "${gk.titleBn} — ${gk.titleEn}",
                                fontFamily = BalooDa2FontFamily,
                                fontWeight = FontWeight.Bold,
                                fontSize = 20.sp,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = gk.factBn,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
            item { Spacer(modifier = Modifier.height(12.dp)) }
        }
    }
}
