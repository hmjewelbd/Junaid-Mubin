package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val LightColorScheme = lightColorScheme(
    primary = CoralRed,
    onPrimary = Color.White,
    primaryContainer = CoralRedSoft,
    onPrimaryContainer = CoralRedDeep,
    secondary = SkyBlue,
    onSecondary = Color.White,
    secondaryContainer = SkyBlueSoft,
    onSecondaryContainer = SkyBlueDeep,
    tertiary = MintEmerald,
    onTertiary = Color.White,
    tertiaryContainer = MintEmeraldSoft,
    onTertiaryContainer = MintEmeraldDeep,
    background = CreamBackground,
    onBackground = InkDark,
    surface = CreamSurface,
    onSurface = InkDark,
    surfaceVariant = CreamSurfaceVariant,
    onSurfaceVariant = InkMuted,
    outline = OutlineWarm,
    error = CoralRedDeep,
    onError = Color.White
)

private val DarkColorScheme = darkColorScheme(
    primary = CoralRed,
    onPrimary = Color.White,
    primaryContainer = Color(0xFF4A1920),
    onPrimaryContainer = CoralRedSoft,
    secondary = SkyBlue,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFF0C3450),
    onSecondaryContainer = SkyBlueSoft,
    tertiary = MintEmerald,
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFF0B3B2E),
    onTertiaryContainer = MintEmeraldSoft,
    background = NightBackground,
    onBackground = NightInk,
    surface = NightSurface,
    onSurface = NightInk,
    surfaceVariant = NightSurfaceVariant,
    onSurfaceVariant = NightInkMuted,
    outline = Color(0xFF3A4460),
    error = CoralRed,
    onError = Color.White
)

val KidsShapes = Shapes(
    small = RoundedCornerShape(14.dp),
    medium = RoundedCornerShape(22.dp),
    large = RoundedCornerShape(28.dp),
    extraLarge = RoundedCornerShape(36.dp)
)

@Composable
fun JunaidMubinTheme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        shapes = KidsShapes,
        content = content
    )
}
