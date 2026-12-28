package com.example.ui.screens

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.AgeInfo
import com.example.ui.components.BounceSurface
import com.example.ui.components.FloatingSparklesBackground
import com.example.ui.components.JunaidPhotoAvatar
import com.example.ui.theme.BalooDa2FontFamily
import com.example.ui.theme.CoralRed
import com.example.ui.theme.CoralRedDeep
import com.example.ui.theme.FredokaFontFamily
import com.example.ui.theme.LocalKidsThemeExtras
import com.example.ui.theme.MintEmerald
import com.example.ui.theme.SkyBlue
import com.example.ui.theme.SunnyAmber
import com.example.ui.theme.SunnyAmberDeep
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(
    ageInfo: AgeInfo,
    onContinue: () -> Unit,
    onSpeakWelcome: (String) -> Unit
) {
    val photoScale = remember { Animatable(0.4f) }
    val textAlpha = remember { Animatable(0f) }

    val infinite = rememberInfiniteTransition(label = "float")
    val floatY by infinite.animateFloat(
        initialValue = -6f,
        targetValue = 6f,
        animationSpec = infiniteRepeatable(
            animation = tween(1600, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "floatY"
    )

    LaunchedEffect(Unit) {
        photoScale.animateTo(
            targetValue = 1f,
            animationSpec = spring(
                dampingRatio = Spring.DampingRatioMediumBouncy,
                stiffness = Spring.StiffnessLow
            )
        )
        textAlpha.animateTo(1f, animationSpec = tween(550))
        onSpeakWelcome(
            if (ageInfo.isBirthdayToday) {
                "শুভ জন্মদিন জুনাইদ মুবিন!"
            } else {
                "আসসালামু আলাইকুম, জুনাইদ মুবিন!"
            }
        )
        delay(3400L)
        onContinue()
    }

    val extras = LocalKidsThemeExtras.current
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        extras.splashTop,
                        extras.splashMid,
                        extras.splashBottom
                    )
                )
            )
            .safeDrawingPadding()
    ) {
        FloatingSparklesBackground()

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp, vertical = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            if (ageInfo.isBirthdayToday) {
                Surface(
                    shape = RoundedCornerShape(50.dp),
                    color = CoralRed,
                    shadowElevation = 6.dp,
                    modifier = Modifier.alpha(textAlpha.value)
                ) {
                    Text(
                        text = "🎂 শুভ জন্মদিন জুনাইদ! 🎉",
                        style = MaterialTheme.typography.titleMedium,
                        color = Color.White,
                        modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp)
                    )
                }
                Spacer(modifier = Modifier.height(18.dp))
            } else {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.alpha(textAlpha.value)
                ) {
                    Text(text = "⭐", fontSize = 24.sp)
                    Text(text = "🌈", fontSize = 26.sp)
                    Text(text = "✨", fontSize = 24.sp)
                }
                Spacer(modifier = Modifier.height(12.dp))
            }

            // Hero Photo of Junaid Mubin
            JunaidPhotoAvatar(
                size = 230.dp,
                borderWidth = 8.dp,
                showGlow = true,
                modifier = Modifier
                    .scale(photoScale.value)
                    .padding(top = (floatY.coerceAtLeast(0f)).dp, bottom = ((-floatY).coerceAtLeast(0f)).dp)
            )

            Spacer(modifier = Modifier.height(26.dp))

            // Prominent attractive Bengali name: "জুনাইদ মুবিন"
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.alpha(textAlpha.value)
            ) {
                Text(
                    text = "জুনাইদ মুবিন",
                    fontFamily = BalooDa2FontFamily,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 46.sp,
                    lineHeight = 54.sp,
                    textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.displayLarge.copy(
                        shadow = Shadow(
                            color = SunnyAmber.copy(alpha = 0.65f),
                            offset = Offset(0f, 5f),
                            blurRadius = 10f
                        )
                    ),
                    color = if (extras.isDark) Color(0xFFFF8F96) else CoralRedDeep
                )
                Text(
                    text = "Junaid Mubin",
                    fontFamily = FredokaFontFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 22.sp,
                    color = if (extras.isDark) Color(0xFF7DD3FC) else SkyBlue,
                    letterSpacing = 1.sp
                )

                Spacer(modifier = Modifier.height(12.dp))

                Surface(
                    shape = RoundedCornerShape(22.dp),
                    color = MaterialTheme.colorScheme.surface.copy(alpha = 0.94f),
                    border = BorderStroke(2.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.6f)),
                    shadowElevation = 3.dp
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.padding(horizontal = 22.dp, vertical = 12.dp)
                    ) {
                        Text(
                            text = "খেলায় খেলায় শেখার আনন্দের জগৎ!",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.tertiary,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "বয়স: ${ageInfo.formattedBanglaAge}",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            fontWeight = FontWeight.SemiBold,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(34.dp))

            BounceSurface(
                onClick = onContinue,
                color = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary,
                shape = RoundedCornerShape(50.dp),
                shadowElevation = 8.dp,
                testTag = "splash_start_button",
                modifier = Modifier
                    .fillMaxWidth(0.75f)
                    .height(60.dp)
                    .alpha(textAlpha.value)
            ) {
                Row(
                    modifier = Modifier.fillMaxSize(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Icon(
                        imageVector = Icons.Rounded.AutoAwesome,
                        contentDescription = null,
                        modifier = Modifier.size(22.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "শুরু করি!",
                        fontFamily = BalooDa2FontFamily,
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 24.sp
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Icon(
                        imageVector = Icons.Rounded.PlayArrow,
                        contentDescription = null,
                        modifier = Modifier.size(28.dp)
                    )
                }
            }
        }
    }
}
