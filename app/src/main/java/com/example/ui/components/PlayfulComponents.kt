package com.example.ui.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.VolumeOff
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.age.AgeRoutineEngine
import com.example.ui.theme.BerryPurple
import com.example.ui.theme.CoralRed
import com.example.ui.theme.LocalKidsThemeExtras
import com.example.ui.theme.MintEmerald
import com.example.ui.theme.SkyBlue
import com.example.ui.theme.SunnyAmber
import com.example.ui.theme.SunnyAmberDeep
import com.example.ui.theme.SunnyAmberSoft
import kotlin.math.cos
import kotlin.math.sin
import kotlin.random.Random

@Composable
fun JunaidPhotoAvatar(
    size: Dp = 110.dp,
    borderWidth: Dp = 5.dp,
    showGlow: Boolean = true,
    modifier: Modifier = Modifier
) {
    val infiniteTransition = rememberInfiniteTransition(label = "avatar_glow")
    val pulse by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 1.05f,
        animationSpec = infiniteRepeatable(
            animation = tween(1400, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse"
    )

    val ringColors = listOf(SunnyAmber, CoralRed, SkyBlue, MintEmerald, SunnyAmber)
    Box(
        modifier = modifier
            .size(size)
            .scale(if (showGlow) pulse else 1f),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .shadow(elevation = if (showGlow) 14.dp else 6.dp, shape = CircleShape)
                .clip(CircleShape)
                .background(
                    Brush.radialGradient(
                        colors = listOf(Color(0xFFFFF7D6), Color(0xFFFFD166), Color(0xFFFF9F1C))
                    )
                )
                .border(
                    width = borderWidth,
                    brush = Brush.sweepGradient(ringColors),
                    shape = CircleShape
                ),
            contentAlignment = Alignment.BottomCenter
        ) {
            Image(
                painter = painterResource(id = R.drawable.junaid_mubin_photo),
                contentDescription = stringResource(R.string.cd_junaid_photo),
                contentScale = ContentScale.Crop,
                alignment = Alignment.TopCenter,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(top = 4.dp)
                    .clip(CircleShape)
            )
        }
    }
}

@Composable
fun BounceSurface(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    color: Color = MaterialTheme.colorScheme.surface,
    contentColor: Color = MaterialTheme.colorScheme.onSurface,
    shape: RoundedCornerShape = RoundedCornerShape(24.dp),
    border: BorderStroke? = null,
    shadowElevation: Dp = 4.dp,
    testTag: String? = null,
    content: @Composable () -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (pressed) 0.94f else 1f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMedium
        ),
        label = "bounce_scale"
    )
    val finalModifier = modifier
        .scale(scale)
        .let { if (testTag != null) it.testTag(testTag) else it }

    Surface(
        onClick = onClick,
        modifier = finalModifier,
        shape = shape,
        color = color,
        contentColor = contentColor,
        border = border,
        shadowElevation = shadowElevation,
        interactionSource = interactionSource,
        content = content
    )
}

@Composable
fun StarBadge(
    stars: Int,
    modifier: Modifier = Modifier
) {
    val extras = LocalKidsThemeExtras.current
    val bg = if (extras.isDark) Color(0xFF4A370C) else SunnyAmberSoft
    val fg = if (extras.isDark) Color(0xFFFCD34D) else SunnyAmberDeep
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(50.dp),
        color = bg,
        contentColor = fg,
        border = BorderStroke(2.dp, SunnyAmber),
        shadowElevation = 2.dp
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Icon(
                imageVector = Icons.Rounded.Star,
                contentDescription = "তারা",
                tint = fg,
                modifier = Modifier.size(20.dp)
            )
            Text(
                text = AgeRoutineEngine.toBanglaDigits(stars),
                style = MaterialTheme.typography.labelLarge,
                color = fg,
                fontWeight = FontWeight.ExtraBold
            )
        }
    }
}

@Composable
fun KidsTopBar(
    titleBn: String,
    subtitleEn: String? = null,
    onBack: (() -> Unit)? = null,
    stars: Int,
    isMuted: Boolean,
    onToggleMute: () -> Unit,
    accentColor: Color = MaterialTheme.colorScheme.primary,
    onToggleDarkMode: (() -> Unit)? = null
) {
    val extras = LocalKidsThemeExtras.current
    val effectiveAccent = if (extras.isDark) MaterialTheme.colorScheme.primary else accentColor

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.weight(1f)
        ) {
            if (onBack != null) {
                Surface(
                    onClick = onBack,
                    modifier = Modifier
                        .size(48.dp)
                        .testTag("back_button"),
                    shape = CircleShape,
                    color = MaterialTheme.colorScheme.surface,
                    shadowElevation = 3.dp,
                    border = BorderStroke(1.5.dp, effectiveAccent.copy(alpha = 0.3f))
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = stringResource(R.string.cd_back),
                            tint = effectiveAccent,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.width(8.dp))
            }
            Column {
                Text(
                    text = titleBn,
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onBackground,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1
                )
                if (subtitleEn != null) {
                    Text(
                        text = subtitleEn,
                        style = MaterialTheme.typography.labelSmall,
                        color = effectiveAccent,
                        fontWeight = FontWeight.SemiBold,
                        maxLines = 1
                    )
                }
            }
        }
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            StarBadge(stars = stars)
            if (onToggleDarkMode != null) {
                IconButton(
                    onClick = onToggleDarkMode,
                    modifier = Modifier.testTag("dark_mode_toggle_button")
                ) {
                    Surface(
                        shape = CircleShape,
                        color = if (extras.isDark) Color(0xFF334155) else SunnyAmberSoft,
                        modifier = Modifier.size(38.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = if (extras.isDark) Icons.Rounded.LightMode else Icons.Rounded.DarkMode,
                                contentDescription = if (extras.isDark) "ডে মুড চালু করুন" else "নাইট মুড চালু করুন",
                                tint = if (extras.isDark) SunnyAmber else SunnyAmberDeep,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                }
            }
            IconButton(
                onClick = onToggleMute,
                modifier = Modifier.testTag("mute_toggle_button")
            ) {
                Surface(
                    shape = CircleShape,
                    color = when {
                        isMuted && extras.isDark -> Color(0xFF4E1D24)
                        isMuted -> Color(0xFFFEE2E2)
                        extras.isDark -> Color(0xFF0D3E2E)
                        else -> Color(0xFFD1FAE5)
                    },
                    modifier = Modifier.size(38.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = if (isMuted) Icons.AutoMirrored.Rounded.VolumeOff else Icons.AutoMirrored.Rounded.VolumeUp,
                            contentDescription = if (isMuted) stringResource(R.string.cd_sound_off) else stringResource(R.string.cd_sound_on),
                            tint = if (isMuted) CoralRed else MintEmerald,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun SpeakPillButton(
    onClick: () -> Unit,
    labelBn: String = "শুনুন",
    containerColor: Color = SkyBlue,
    modifier: Modifier = Modifier,
    testTag: String = "speak_button"
) {
    BounceSurface(
        onClick = onClick,
        color = containerColor,
        contentColor = Color.White,
        shape = RoundedCornerShape(50.dp),
        shadowElevation = 4.dp,
        modifier = modifier.height(48.dp),
        testTag = testTag
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 20.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                contentDescription = stringResource(R.string.cd_speak),
                modifier = Modifier.size(22.dp)
            )
            Text(
                text = labelBn,
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

private data class ConfettiPiece(
    val x: Float,
    val speed: Float,
    val angle: Float,
    val size: Float,
    val color: Color,
    val sway: Float
)

@Composable
fun ConfettiCelebrationOverlay(
    triggerKey: Int,
    modifier: Modifier = Modifier
) {
    if (triggerKey <= 0) return
    val progress = remember(triggerKey) { Animatable(0f) }
    val pieces = remember(triggerKey) {
        val colors = listOf(CoralRed, SunnyAmber, SkyBlue, MintEmerald, BerryPurple, Color(0xFFEC4899))
        List(48) {
            ConfettiPiece(
                x = Random.nextFloat(),
                speed = 0.7f + Random.nextFloat() * 0.9f,
                angle = Random.nextFloat() * 360f,
                size = 10f + Random.nextFloat() * 14f,
                color = colors[it % colors.size],
                sway = (Random.nextFloat() - 0.5f) * 90f
            )
        }
    }

    LaunchedEffect(triggerKey) {
        progress.snapTo(0f)
        progress.animateTo(
            targetValue = 1f,
            animationSpec = tween(durationMillis = 1900, easing = LinearEasing)
        )
    }

    if (progress.value in 0.01f..0.99f) {
        Canvas(modifier = modifier.fillMaxSize()) {
            val t = progress.value
            pieces.forEach { p ->
                val cx = p.x * size.width + sin(t * 8f + p.angle) * p.sway
                val cy = -40f + t * p.speed * (size.height + 120f)
                val alpha = (1f - (t - 0.65f).coerceAtLeast(0f) / 0.35f).coerceIn(0f, 1f)
                rotate(degrees = p.angle + t * 360f, pivot = Offset(cx, cy)) {
                    drawRect(
                        color = p.color.copy(alpha = alpha),
                        topLeft = Offset(cx - p.size / 2f, cy - p.size / 3f),
                        size = Size(p.size, p.size * 0.65f)
                    )
                }
            }
        }
    }
}

@Composable
fun FloatingSparklesBackground(
    modifier: Modifier = Modifier
) {
    val infinite = rememberInfiniteTransition(label = "sparkles")
    val phase by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 6.28318f,
        animationSpec = infiniteRepeatable(
            animation = tween(5200, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "phase"
    )
    val bubbles = remember {
        listOf(
            Triple(0.12f, 0.14f, 44f) to CoralRed.copy(alpha = 0.09f),
            Triple(0.86f, 0.10f, 58f) to SunnyAmber.copy(alpha = 0.14f),
            Triple(0.90f, 0.42f, 36f) to SkyBlue.copy(alpha = 0.10f),
            Triple(0.08f, 0.56f, 52f) to MintEmerald.copy(alpha = 0.09f),
            Triple(0.80f, 0.80f, 64f) to BerryPurple.copy(alpha = 0.08f),
            Triple(0.20f, 0.86f, 40f) to SunnyAmber.copy(alpha = 0.12f)
        )
    }
    Canvas(modifier = modifier.fillMaxSize()) {
        bubbles.forEachIndexed { idx, (pos, color) ->
            val dx = cos(phase + idx * 1.1f) * 14f
            val dy = sin(phase + idx * 0.9f) * 18f
            drawCircle(
                color = color,
                radius = pos.third,
                center = Offset(size.width * pos.first + dx, size.height * pos.second + dy)
            )
        }
    }
}

@Composable
fun ParentalGateDialog(
    onSuccess: () -> Unit,
    onDismiss: () -> Unit
) {
    val a = remember { Random.nextInt(6, 12) }
    val b = remember { Random.nextInt(5, 10) }
    val expected = a + b
    var answerText by remember { mutableStateOf("") }
    var showError by remember { mutableStateOf(false) }

    val cs = MaterialTheme.colorScheme
    AlertDialog(
        onDismissRequest = onDismiss,
        icon = {
            Icon(
                imageVector = Icons.Rounded.Lock,
                contentDescription = "বাবা-মায়ের যাচাই",
                tint = cs.primary,
                modifier = Modifier.size(32.dp)
            )
        },
        title = {
            Text(
                text = "বাবা-মায়ের জন্য যাচাই",
                style = MaterialTheme.typography.headlineSmall,
                textAlign = TextAlign.Center
            )
        },
        text = {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = "প্রোগ্রেস ড্যাশবোর্ড খুলতে ছোট্ট যোগটির উত্তর দিন:",
                    style = MaterialTheme.typography.bodyMedium,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = "$a + $b = ?",
                    style = MaterialTheme.typography.displaySmall,
                    color = cs.primary,
                    fontWeight = FontWeight.ExtraBold
                )
                OutlinedTextField(
                    value = answerText,
                    onValueChange = {
                        answerText = it.filter { ch -> ch.isDigit() }
                        showError = false
                    },
                    label = { Text("উত্তর লিখুন") },
                    singleLine = true,
                    isError = showError,
                    supportingText = if (showError) {
                        { Text("সঠিক উত্তরটি আবার চেষ্টা করুন।") }
                    } else null,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("parental_gate_input")
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    if (answerText.trim().toIntOrNull() == expected) {
                        onSuccess()
                    } else {
                        showError = true
                    }
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = cs.primary,
                    contentColor = cs.onPrimary
                ),
                modifier = Modifier
                    .height(48.dp)
                    .testTag("parental_gate_confirm")
            ) {
                Text("খুলুন")
            }
        },
        dismissButton = {
            TextButton(
                onClick = onDismiss,
                modifier = Modifier.height(48.dp)
            ) {
                Text("বাতিল")
            }
        }
    )
}
