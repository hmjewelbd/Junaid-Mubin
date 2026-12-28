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
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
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
import com.example.data.content.AlphabetContent
import com.example.ui.components.BounceSurface
import com.example.ui.components.KidsTopBar
import com.example.ui.components.SpeakPillButton
import com.example.ui.theme.ArabicFontFamily
import com.example.ui.theme.BalooDa2FontFamily
import com.example.ui.theme.CoralRed
import com.example.ui.theme.CoralRedDeep
import com.example.ui.theme.CoralRedSoft
import com.example.ui.theme.FredokaFontFamily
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

@Composable
fun BanglaAlphabetScreen(
    learnedKeys: Set<String>,
    totalStars: Int,
    isMuted: Boolean,
    onToggleMute: () -> Unit,
    onSpeakBn: (String) -> Unit,
    onMarkLearned: (String, String, String) -> Unit,
    onBack: () -> Unit
) {
    var showVowelsOnly by remember { mutableStateOf(true) }
    val list = if (showVowelsOnly) AlphabetContent.banglaVowels else AlphabetContent.banglaConsonants
    var selectedIdx by remember(showVowelsOnly) { mutableIntStateOf(0) }
    val current = list[selectedIdx.coerceIn(0, list.lastIndex)]
    val isLearned = learnedKeys.contains("bangla:${current.id}")

    val extras = LocalKidsThemeExtras.current
    val coralText = if (extras.isDark) Color(0xFFFF8F96) else CoralRedDeep
    val doneBg = if (extras.isDark) Color(0xFF0D3E2E) else MintEmeraldSoft
    val doneFg = if (extras.isDark) Color(0xFF6EE7B7) else MintEmeraldDeep

    Column(modifier = Modifier.fillMaxSize()) {
        KidsTopBar(
            titleBn = "বাংলা বর্ণমালা",
            subtitleEn = "স্বরবর্ণ ও ব্যঞ্জনবর্ণ",
            onBack = onBack,
            stars = totalStars,
            isMuted = isMuted,
            onToggleMute = onToggleMute,
            accentColor = coralText
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            FilterChip(
                selected = showVowelsOnly,
                onClick = { showVowelsOnly = true },
                label = { Text("স্বরবর্ণ (১১)", fontWeight = FontWeight.Bold) },
                modifier = Modifier.height(48.dp),
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = CoralRed,
                    selectedLabelColor = Color.White
                )
            )
            FilterChip(
                selected = !showVowelsOnly,
                onClick = { showVowelsOnly = false },
                label = { Text("ব্যঞ্জনবর্ণ (৩৯)", fontWeight = FontWeight.Bold) },
                modifier = Modifier.height(48.dp),
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = CoralRed,
                    selectedLabelColor = Color.White
                )
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Big Hero Letter Card (supports swipe left/right)
        AnimatedContent(
            targetState = current,
            transitionSpec = {
                (fadeIn(tween(260)) + scaleIn(initialScale = 0.9f)) togetherWith fadeOut(tween(180))
            },
            label = "bn_letter_card",
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .pointerInput(list.size, selectedIdx) {
                    var dragSum = 0f
                    detectHorizontalDragGestures(
                        onDragEnd = {
                            if (dragSum < -70f && selectedIdx < list.lastIndex) selectedIdx++
                            else if (dragSum > 70f && selectedIdx > 0) selectedIdx--
                            dragSum = 0f
                        },
                        onHorizontalDrag = { _, dragAmount -> dragSum += dragAmount }
                    )
                }
        ) { item ->
            Surface(
                shape = RoundedCornerShape(32.dp),
                shadowElevation = 6.dp,
                border = BorderStroke(3.dp, CoralRed.copy(alpha = 0.35f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Brush.verticalGradient(listOf(MaterialTheme.colorScheme.surface, MaterialTheme.colorScheme.primaryContainer)))
                        .padding(18.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = item.letter,
                            fontFamily = BalooDa2FontFamily,
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 84.sp,
                            lineHeight = 92.sp,
                            color = coralText,
                            modifier = Modifier.padding(start = 10.dp)
                        )
                        Surface(
                            shape = CircleShape,
                            color = MaterialTheme.colorScheme.surface,
                            shadowElevation = 4.dp,
                            modifier = Modifier.size(104.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(text = item.emoji, fontSize = 54.sp)
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "${item.word} (${item.wordEn})",
                        fontFamily = BalooDa2FontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 26.sp,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = item.sentence,
                        style = MaterialTheme.typography.bodyLarge,
                        color = coralText,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        SpeakPillButton(
                            onClick = { onSpeakBn("${item.pronunciationHint}। ${item.sentence}") },
                            labelBn = "শুনুন",
                            containerColor = CoralRed
                        )
                        BounceSurface(
                            onClick = { onMarkLearned("bangla", item.id, "বাংলা বর্ণ: ${item.letter}") },
                            color = if (isLearned) MintEmerald else SunnyAmber,
                            contentColor = Color.White,
                            shape = RoundedCornerShape(50.dp),
                            modifier = Modifier.height(48.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 16.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(
                                    imageVector = if (isLearned) Icons.Rounded.CheckCircle else Icons.Rounded.Star,
                                    contentDescription = null,
                                    modifier = Modifier.size(20.dp)
                                )
                                Text(
                                    text = if (isLearned) "শেখা হয়েছে!" else "শিখেছি +১⭐",
                                    style = MaterialTheme.typography.labelLarge
                                )
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        PrevNextRow(
            onPrev = { if (selectedIdx > 0) selectedIdx-- },
            onNext = { if (selectedIdx < list.lastIndex) selectedIdx++ },
            canPrev = selectedIdx > 0,
            canNext = selectedIdx < list.lastIndex,
            accent = coralText
        )

        Spacer(modifier = Modifier.height(8.dp))

        LazyVerticalGrid(
            columns = GridCells.Adaptive(minSize = 62.dp),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.weight(1f)
        ) {
            itemsIndexed(list, key = { _, it -> it.id }) { idx, item ->
                val selected = idx == selectedIdx
                val done = learnedKeys.contains("bangla:${item.id}")
                BounceSurface(
                    onClick = {
                        selectedIdx = idx
                        onSpeakBn("${item.pronunciationHint}, ${item.word}")
                    },
                    color = when {
                        selected -> CoralRed
                        done -> doneBg
                        else -> MaterialTheme.colorScheme.surface
                    },
                    contentColor = when {
                        selected -> Color.White
                        done -> doneFg
                        else -> coralText
                    },
                    border = BorderStroke(
                        width = if (selected) 2.dp else 1.5.dp,
                        color = if (done) MintEmerald else CoralRed.copy(alpha = 0.25f)
                    ),
                    shape = RoundedCornerShape(18.dp),
                    modifier = Modifier.height(58.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = item.letter,
                            fontFamily = BalooDa2FontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 26.sp
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun EnglishAlphabetScreen(
    learnedKeys: Set<String>,
    totalStars: Int,
    isMuted: Boolean,
    onToggleMute: () -> Unit,
    onSpeakEn: (String) -> Unit,
    onMarkLearned: (String, String, String) -> Unit,
    onBack: () -> Unit
) {
    val list = AlphabetContent.englishLetters
    var selectedIdx by remember { mutableIntStateOf(0) }
    val current = list[selectedIdx]
    val isLearned = learnedKeys.contains("english:${current.id}")

    val extras = LocalKidsThemeExtras.current
    val blueText = if (extras.isDark) Color(0xFF7DD3FC) else SkyBlueDeep
    val doneBg = if (extras.isDark) Color(0xFF0D3E2E) else MintEmeraldSoft
    val doneFg = if (extras.isDark) Color(0xFF6EE7B7) else MintEmeraldDeep

    Column(modifier = Modifier.fillMaxSize()) {
        KidsTopBar(
            titleBn = "ইংরেজি বর্ণমালা",
            subtitleEn = "A – Z Phonics & Meaning",
            onBack = onBack,
            stars = totalStars,
            isMuted = isMuted,
            onToggleMute = onToggleMute,
            accentColor = blueText
        )

        AnimatedContent(
            targetState = current,
            transitionSpec = {
                (fadeIn(tween(260)) + scaleIn(initialScale = 0.9f)) togetherWith fadeOut(tween(180))
            },
            label = "en_letter_card",
            modifier = Modifier
                .padding(horizontal = 16.dp, vertical = 6.dp)
                .pointerInput(list.size, selectedIdx) {
                    var dragSum = 0f
                    detectHorizontalDragGestures(
                        onDragEnd = {
                            if (dragSum < -70f && selectedIdx < list.lastIndex) selectedIdx++
                            else if (dragSum > 70f && selectedIdx > 0) selectedIdx--
                            dragSum = 0f
                        },
                        onHorizontalDrag = { _, dragAmount -> dragSum += dragAmount }
                    )
                }
        ) { item ->
            Surface(
                shape = RoundedCornerShape(32.dp),
                shadowElevation = 6.dp,
                border = BorderStroke(3.dp, SkyBlue.copy(alpha = 0.35f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Brush.verticalGradient(listOf(MaterialTheme.colorScheme.surface, MaterialTheme.colorScheme.secondaryContainer)))
                        .padding(18.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "${item.upper} ${item.lower}",
                            fontFamily = FredokaFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 68.sp,
                            color = blueText
                        )
                        Surface(
                            shape = CircleShape,
                            color = MaterialTheme.colorScheme.surface,
                            shadowElevation = 4.dp,
                            modifier = Modifier.size(104.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(text = item.emoji, fontSize = 54.sp)
                            }
                        }
                    }
                    Text(
                        text = "${item.upper} for ${item.word}",
                        fontFamily = FredokaFontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 26.sp,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "বাংলা অর্থ: ${item.meaningBn}  (${item.phoneticBn})",
                        style = MaterialTheme.typography.bodyLarge,
                        color = blueText
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        SpeakPillButton(
                            onClick = { onSpeakEn("${item.upper}, for ${item.word}") },
                            labelBn = "শুনুন",
                            containerColor = SkyBlue
                        )
                        BounceSurface(
                            onClick = { onMarkLearned("english", item.id, "ইংরেজি: ${item.upper}") },
                            color = if (isLearned) MintEmerald else SunnyAmber,
                            contentColor = Color.White,
                            shape = RoundedCornerShape(50.dp),
                            modifier = Modifier.height(48.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 16.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(
                                    imageVector = if (isLearned) Icons.Rounded.CheckCircle else Icons.Rounded.Star,
                                    contentDescription = null,
                                    modifier = Modifier.size(20.dp)
                                )
                                Text(
                                    text = if (isLearned) "শেখা হয়েছে!" else "শিখেছি +১⭐",
                                    style = MaterialTheme.typography.labelLarge
                                )
                            }
                        }
                    }
                }
            }
        }

        PrevNextRow(
            onPrev = { if (selectedIdx > 0) selectedIdx-- },
            onNext = { if (selectedIdx < list.lastIndex) selectedIdx++ },
            canPrev = selectedIdx > 0,
            canNext = selectedIdx < list.lastIndex,
            accent = blueText
        )

        Spacer(modifier = Modifier.height(8.dp))

        LazyVerticalGrid(
            columns = GridCells.Adaptive(minSize = 62.dp),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.weight(1f)
        ) {
            itemsIndexed(list, key = { _, it -> it.id }) { idx, item ->
                val selected = idx == selectedIdx
                val done = learnedKeys.contains("english:${item.id}")
                BounceSurface(
                    onClick = {
                        selectedIdx = idx
                        onSpeakEn("${item.upper}, for ${item.word}")
                    },
                    color = when {
                        selected -> SkyBlue
                        done -> doneBg
                        else -> MaterialTheme.colorScheme.surface
                    },
                    contentColor = when {
                        selected -> Color.White
                        done -> doneFg
                        else -> blueText
                    },
                    border = BorderStroke(
                        width = if (selected) 2.dp else 1.5.dp,
                        color = if (done) MintEmerald else SkyBlue.copy(alpha = 0.25f)
                    ),
                    shape = RoundedCornerShape(18.dp),
                    modifier = Modifier.height(58.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = item.upper,
                            fontFamily = FredokaFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 26.sp
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ArabicAlphabetScreen(
    learnedKeys: Set<String>,
    totalStars: Int,
    isMuted: Boolean,
    onToggleMute: () -> Unit,
    onSpeakAr: (String, String) -> Unit,
    onMarkLearned: (String, String, String) -> Unit,
    onBack: () -> Unit
) {
    val list = AlphabetContent.arabicLetters
    var selectedIdx by remember { mutableIntStateOf(0) }
    val current = list[selectedIdx]
    val isLearned = learnedKeys.contains("arabic:${current.id}")

    val extras = LocalKidsThemeExtras.current
    val greenText = if (extras.isDark) Color(0xFF6EE7B7) else MintEmeraldDeep
    val doneBg = if (extras.isDark) Color(0xFF4A370C) else SunnyAmberSoft
    val doneFg = if (extras.isDark) Color(0xFFFCD34D) else SunnyAmberDeep

    Column(modifier = Modifier.fillMaxSize()) {
        KidsTopBar(
            titleBn = "আরবি হরফ",
            subtitleEn = "২৯টি হরফ ও উচ্চারণ",
            onBack = onBack,
            stars = totalStars,
            isMuted = isMuted,
            onToggleMute = onToggleMute,
            accentColor = greenText
        )

        AnimatedContent(
            targetState = current,
            transitionSpec = {
                (fadeIn(tween(260)) + scaleIn(initialScale = 0.9f)) togetherWith fadeOut(tween(180))
            },
            label = "ar_letter_card",
            modifier = Modifier
                .padding(horizontal = 16.dp, vertical = 6.dp)
                .pointerInput(list.size, selectedIdx) {
                    var dragSum = 0f
                    detectHorizontalDragGestures(
                        onDragEnd = {
                            if (dragSum < -70f && selectedIdx < list.lastIndex) selectedIdx++
                            else if (dragSum > 70f && selectedIdx > 0) selectedIdx--
                            dragSum = 0f
                        },
                        onHorizontalDrag = { _, dragAmount -> dragSum += dragAmount }
                    )
                }
        ) { item ->
            Surface(
                shape = RoundedCornerShape(32.dp),
                shadowElevation = 6.dp,
                border = BorderStroke(3.dp, MintEmerald.copy(alpha = 0.4f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Brush.verticalGradient(listOf(MaterialTheme.colorScheme.surface, MaterialTheme.colorScheme.tertiaryContainer)))
                        .padding(18.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = item.letter,
                            fontFamily = ArabicFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 90.sp,
                            lineHeight = 104.sp,
                            color = greenText,
                            modifier = Modifier.padding(start = 16.dp)
                        )
                        Surface(
                            shape = CircleShape,
                            color = MaterialTheme.colorScheme.surface,
                            shadowElevation = 4.dp,
                            modifier = Modifier.size(104.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(text = item.emoji, fontSize = 54.sp)
                            }
                        }
                    }
                    Text(
                        text = "${item.nameBn} (${item.nameEn})",
                        fontFamily = BalooDa2FontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 26.sp,
                        color = greenText
                    )
                    Text(
                        text = "${item.exampleWord} — অর্থ: ${item.exampleMeaningBn}",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        SpeakPillButton(
                            onClick = { onSpeakAr(item.letter, item.nameBn) },
                            labelBn = "শুনুন",
                            containerColor = MintEmerald
                        )
                        BounceSurface(
                            onClick = { onMarkLearned("arabic", item.id, "আরবি হরফ: ${item.nameBn}") },
                            color = if (isLearned) MintEmeraldDeep else SunnyAmber,
                            contentColor = Color.White,
                            shape = RoundedCornerShape(50.dp),
                            modifier = Modifier.height(48.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 16.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(
                                    imageVector = if (isLearned) Icons.Rounded.CheckCircle else Icons.Rounded.Star,
                                    contentDescription = null,
                                    modifier = Modifier.size(20.dp)
                                )
                                Text(
                                    text = if (isLearned) "শেখা হয়েছে!" else "শিখেছি +১⭐",
                                    style = MaterialTheme.typography.labelLarge
                                )
                            }
                        }
                    }
                }
            }
        }

        PrevNextRow(
            onPrev = { if (selectedIdx > 0) selectedIdx-- },
            onNext = { if (selectedIdx < list.lastIndex) selectedIdx++ },
            canPrev = selectedIdx > 0,
            canNext = selectedIdx < list.lastIndex,
            accent = greenText
        )

        Spacer(modifier = Modifier.height(8.dp))

        LazyVerticalGrid(
            columns = GridCells.Adaptive(minSize = 62.dp),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.weight(1f)
        ) {
            itemsIndexed(list, key = { _, it -> it.id }) { idx, item ->
                val selected = idx == selectedIdx
                val done = learnedKeys.contains("arabic:${item.id}")
                BounceSurface(
                    onClick = {
                        selectedIdx = idx
                        onSpeakAr(item.letter, item.nameBn)
                    },
                    color = when {
                        selected -> MintEmerald
                        done -> doneBg
                        else -> MaterialTheme.colorScheme.surface
                    },
                    contentColor = when {
                        selected -> Color.White
                        done -> doneFg
                        else -> greenText
                    },
                    border = BorderStroke(
                        width = if (selected) 2.dp else 1.5.dp,
                        color = if (done) SunnyAmber else MintEmerald.copy(alpha = 0.28f)
                    ),
                    shape = RoundedCornerShape(18.dp),
                    modifier = Modifier.height(60.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = item.letter,
                            fontFamily = ArabicFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 30.sp
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun PrevNextRow(
    onPrev: () -> Unit,
    onNext: () -> Unit,
    canPrev: Boolean,
    canNext: Boolean,
    accent: Color
) {
    val cs = MaterialTheme.colorScheme
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        BounceSurface(
            onClick = { if (canPrev) onPrev() },
            color = if (canPrev) cs.surface else cs.surfaceVariant,
            contentColor = if (canPrev) accent else cs.onSurfaceVariant.copy(alpha = 0.5f),
            border = BorderStroke(1.5.dp, accent.copy(alpha = if (canPrev) 0.45f else 0.14f)),
            shape = RoundedCornerShape(50.dp),
            modifier = Modifier.height(48.dp)
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 18.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                    contentDescription = "আগেরটি",
                    tint = if (canPrev) accent else cs.onSurfaceVariant.copy(alpha = 0.5f)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "আগেরটি",
                    color = if (canPrev) accent else cs.onSurfaceVariant.copy(alpha = 0.5f),
                    fontWeight = FontWeight.Bold
                )
            }
        }
        BounceSurface(
            onClick = { if (canNext) onNext() },
            color = if (canNext) cs.surface else cs.surfaceVariant,
            contentColor = if (canNext) accent else cs.onSurfaceVariant.copy(alpha = 0.5f),
            border = BorderStroke(1.5.dp, accent.copy(alpha = if (canNext) 0.45f else 0.14f)),
            shape = RoundedCornerShape(50.dp),
            modifier = Modifier.height(48.dp)
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 18.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "পরেরটি",
                    color = if (canNext) accent else cs.onSurfaceVariant.copy(alpha = 0.5f),
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.width(6.dp))
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                    contentDescription = "পরেরটি",
                    tint = if (canNext) accent else cs.onSurfaceVariant.copy(alpha = 0.5f)
                )
            }
        }
    }
}
