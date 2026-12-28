package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.data.local.AppColorTheme

@Immutable
data class KidsThemeExtras(
    val colorTheme: AppColorTheme,
    val isDark: Boolean,
    val heroGradientStart: Color,
    val heroGradientMid: Color,
    val heroGradientEnd: Color,
    val cardSurface: Color,
    val softTint: Color,
    val splashTop: Color,
    val splashMid: Color,
    val splashBottom: Color,
    val subtleBorder: Color
)

val LocalKidsThemeExtras = staticCompositionLocalOf {
    KidsThemeExtras(
        colorTheme = AppColorTheme.CORAL,
        isDark = false,
        heroGradientStart = Color(0xFFFF4D57),
        heroGradientMid = Color(0xFFFF8C42),
        heroGradientEnd = Color(0xFFFFB703),
        cardSurface = Color.White,
        softTint = Color(0xFFFFE5E7),
        splashTop = Color(0xFFFFF4D6),
        splashMid = Color(0xFFFFFBF2),
        splashBottom = Color(0xFFE0F2FE),
        subtleBorder = Color(0xFFF1DEC4)
    )
}

private fun buildLightScheme(theme: AppColorTheme): ColorScheme = when (theme) {
    AppColorTheme.CORAL -> lightColorScheme(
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
    AppColorTheme.OCEAN -> lightColorScheme(
        primary = Color(0xFF0284C7),
        onPrimary = Color.White,
        primaryContainer = Color(0xFFDDF2FF),
        onPrimaryContainer = Color(0xFF035388),
        secondary = SunnyAmberDeep,
        onSecondary = Color.White,
        secondaryContainer = SunnyAmberSoft,
        onSecondaryContainer = Color(0xFF92400E),
        tertiary = TealSplash,
        onTertiary = Color.White,
        tertiaryContainer = TealSplashSoft,
        onTertiaryContainer = Color(0xFF0F766E),
        background = Color(0xFFF3FAFF),
        onBackground = Color(0xFF0F2940),
        surface = Color.White,
        onSurface = Color(0xFF0F2940),
        surfaceVariant = Color(0xFFE0F2FE),
        onSurfaceVariant = Color(0xFF47637E),
        outline = Color(0xFFBAE6FD),
        error = CoralRedDeep,
        onError = Color.White
    )
    AppColorTheme.EMERALD -> lightColorScheme(
        primary = Color(0xFF059669),
        onPrimary = Color.White,
        primaryContainer = Color(0xFFD1FAE5),
        onPrimaryContainer = Color(0xFF065F46),
        secondary = SunnyAmberDeep,
        onSecondary = Color.White,
        secondaryContainer = SunnyAmberSoft,
        onSecondaryContainer = Color(0xFF92400E),
        tertiary = SkyBlue,
        onTertiary = Color.White,
        tertiaryContainer = SkyBlueSoft,
        onTertiaryContainer = SkyBlueDeep,
        background = Color(0xFFF2FCF7),
        onBackground = Color(0xFF103326),
        surface = Color.White,
        onSurface = Color(0xFF103326),
        surfaceVariant = Color(0xFFDDF7EB),
        onSurfaceVariant = Color(0xFF3E6A58),
        outline = Color(0xFFA7F3D0),
        error = CoralRedDeep,
        onError = Color.White
    )
    AppColorTheme.BERRY -> lightColorScheme(
        primary = Color(0xFF7C3AED),
        onPrimary = Color.White,
        primaryContainer = Color(0xFFEDE9FE),
        onPrimaryContainer = Color(0xFF4C1D95),
        secondary = BubblegumPink,
        onSecondary = Color.White,
        secondaryContainer = BubblegumPinkSoft,
        onSecondaryContainer = Color(0xFF9D174D),
        tertiary = SkyBlue,
        onTertiary = Color.White,
        tertiaryContainer = SkyBlueSoft,
        onTertiaryContainer = SkyBlueDeep,
        background = Color(0xFFFAF5FF),
        onBackground = Color(0xFF271745),
        surface = Color.White,
        onSurface = Color(0xFF271745),
        surfaceVariant = Color(0xFFF1E9FE),
        onSurfaceVariant = Color(0xFF604E82),
        outline = Color(0xFFDDD6FE),
        error = CoralRedDeep,
        onError = Color.White
    )
    AppColorTheme.MANGO -> lightColorScheme(
        primary = Color(0xFFEA580C),
        onPrimary = Color.White,
        primaryContainer = Color(0xFFFFEDD5),
        onPrimaryContainer = Color(0xFF9A3412),
        secondary = SunnyAmber,
        onSecondary = Color(0xFF422006),
        secondaryContainer = SunnyAmberSoft,
        onSecondaryContainer = Color(0xFF92400E),
        tertiary = MintEmerald,
        onTertiary = Color.White,
        tertiaryContainer = MintEmeraldSoft,
        onTertiaryContainer = MintEmeraldDeep,
        background = Color(0xFFFFFBF0),
        onBackground = Color(0xFF3B1E08),
        surface = Color.White,
        onSurface = Color(0xFF3B1E08),
        surfaceVariant = Color(0xFFFFF0D4),
        onSurfaceVariant = Color(0xFF785233),
        outline = Color(0xFFFED7AA),
        error = CoralRedDeep,
        onError = Color.White
    )
}

private fun buildDarkScheme(theme: AppColorTheme): ColorScheme = when (theme) {
    AppColorTheme.CORAL -> darkColorScheme(
        primary = Color(0xFFFF7A82),
        onPrimary = Color(0xFF3E050B),
        primaryContainer = Color(0xFF4E1D24),
        onPrimaryContainer = Color(0xFFFFD8DB),
        secondary = Color(0xFF7DD3FC),
        onSecondary = Color(0xFF082F49),
        secondaryContainer = Color(0xFF103852),
        onSecondaryContainer = Color(0xFFD0ECFF),
        tertiary = Color(0xFF6EE7B7),
        onTertiary = Color(0xFF063726),
        tertiaryContainer = Color(0xFF0D3E2E),
        onTertiaryContainer = Color(0xFFC8FAE5),
        background = NightBackground,
        onBackground = NightInk,
        surface = NightSurface,
        onSurface = NightInk,
        surfaceVariant = NightSurfaceVariant,
        onSurfaceVariant = NightInkMuted,
        outline = Color(0xFF3B4666),
        error = Color(0xFFFF8A92),
        onError = Color(0xFF3E050B)
    )
    AppColorTheme.OCEAN -> darkColorScheme(
        primary = Color(0xFF38BDF8),
        onPrimary = Color(0xFF04263D),
        primaryContainer = Color(0xFF0D3A58),
        onPrimaryContainer = Color(0xFFD7F0FF),
        secondary = Color(0xFFFCD34D),
        onSecondary = Color(0xFF3E2900),
        secondaryContainer = Color(0xFF4A370C),
        onSecondaryContainer = Color(0xFFFFF1C1),
        tertiary = Color(0xFF5EEAD4),
        onTertiary = Color(0xFF043630),
        tertiaryContainer = Color(0xFF0C3E38),
        onTertiaryContainer = Color(0xFFCCFBF1),
        background = Color(0xFF0C1826),
        onBackground = Color(0xFFF0F8FF),
        surface = Color(0xFF142438),
        onSurface = Color(0xFFF0F8FF),
        surfaceVariant = Color(0xFF1D324D),
        onSurfaceVariant = Color(0xFFBBD2E8),
        outline = Color(0xFF2D496B),
        error = Color(0xFFFF8A92),
        onError = Color(0xFF3E050B)
    )
    AppColorTheme.EMERALD -> darkColorScheme(
        primary = Color(0xFF34D399),
        onPrimary = Color(0xFF043424),
        primaryContainer = Color(0xFF0B4230),
        onPrimaryContainer = Color(0xFFD1FAE5),
        secondary = Color(0xFFFCD34D),
        onSecondary = Color(0xFF3E2900),
        secondaryContainer = Color(0xFF49360B),
        onSecondaryContainer = Color(0xFFFFF3C4),
        tertiary = Color(0xFF7DD3FC),
        onTertiary = Color(0xFF082F49),
        tertiaryContainer = Color(0xFF0F3B57),
        onTertiaryContainer = Color(0xFFE0F2FE),
        background = Color(0xFF0D1D17),
        onBackground = Color(0xFFECFDF5),
        surface = Color(0xFF142B22),
        onSurface = Color(0xFFECFDF5),
        surfaceVariant = Color(0xFF1F3C30),
        onSurfaceVariant = Color(0xFFB6D9C9),
        outline = Color(0xFF2E5445),
        error = Color(0xFFFF8A92),
        onError = Color(0xFF3E050B)
    )
    AppColorTheme.BERRY -> darkColorScheme(
        primary = Color(0xFFA78BFA),
        onPrimary = Color(0xFF240F59),
        primaryContainer = Color(0xFF342063),
        onPrimaryContainer = Color(0xFFEDE9FE),
        secondary = Color(0xFFF472B6),
        onSecondary = Color(0xFF4A0D2A),
        secondaryContainer = Color(0xFF4E1C36),
        onSecondaryContainer = Color(0xFFFCE7F3),
        tertiary = Color(0xFF67E8F9),
        onTertiary = Color(0xFF083344),
        tertiaryContainer = Color(0xFF0E3E52),
        onTertiaryContainer = Color(0xFFCFFAFE),
        background = Color(0xFF171127),
        onBackground = Color(0xFFF5F3FF),
        surface = Color(0xFF221A38),
        onSurface = Color(0xFFF5F3FF),
        surfaceVariant = Color(0xFF2F254A),
        onSurfaceVariant = Color(0xFFCFC4EA),
        outline = Color(0xFF46376B),
        error = Color(0xFFFF8A92),
        onError = Color(0xFF3E050B)
    )
    AppColorTheme.MANGO -> darkColorScheme(
        primary = Color(0xFFFB923C),
        onPrimary = Color(0xFF431407),
        primaryContainer = Color(0xFF4F240D),
        onPrimaryContainer = Color(0xFFFFEDD5),
        secondary = Color(0xFFFDE047),
        onSecondary = Color(0xFF422006),
        secondaryContainer = Color(0xFF4E3B0A),
        onSecondaryContainer = Color(0xFFFEF9C3),
        tertiary = Color(0xFF6EE7B7),
        onTertiary = Color(0xFF063726),
        tertiaryContainer = Color(0xFF0D3E2E),
        onTertiaryContainer = Color(0xFFD1FAE5),
        background = Color(0xFF1D150E),
        onBackground = Color(0xFFFFF7ED),
        surface = Color(0xFF2B1F15),
        onSurface = Color(0xFFFFF7ED),
        surfaceVariant = Color(0xFF3B2B1E),
        onSurfaceVariant = Color(0xFFE5CBB1),
        outline = Color(0xFF563F2B),
        error = Color(0xFFFF8A92),
        onError = Color(0xFF3E050B)
    )
}

private fun buildExtras(theme: AppColorTheme, dark: Boolean): KidsThemeExtras {
    return when (theme) {
        AppColorTheme.CORAL -> KidsThemeExtras(
            colorTheme = theme,
            isDark = dark,
            heroGradientStart = if (dark) Color(0xFF9F1239) else Color(0xFFFF4D57),
            heroGradientMid = if (dark) Color(0xFFB45309) else Color(0xFFFF8C42),
            heroGradientEnd = if (dark) Color(0xFF92400E) else Color(0xFFFFB703),
            cardSurface = if (dark) NightSurface else Color.White,
            softTint = if (dark) Color(0xFF4E1D24) else CoralRedSoft,
            splashTop = if (dark) Color(0xFF261724) else Color(0xFFFFF4D6),
            splashMid = if (dark) NightBackground else Color(0xFFFFFBF2),
            splashBottom = if (dark) Color(0xFF102438) else Color(0xFFE0F2FE),
            subtleBorder = if (dark) Color(0xFF3B4666) else OutlineWarm
        )
        AppColorTheme.OCEAN -> KidsThemeExtras(
            colorTheme = theme,
            isDark = dark,
            heroGradientStart = if (dark) Color(0xFF075985) else Color(0xFF0284C7),
            heroGradientMid = if (dark) Color(0xFF0E7490) else Color(0xFF06B6D4),
            heroGradientEnd = if (dark) Color(0xFF0F766E) else Color(0xFF14B8A6),
            cardSurface = if (dark) Color(0xFF142438) else Color.White,
            softTint = if (dark) Color(0xFF0D3A58) else Color(0xFFDDF2FF),
            splashTop = if (dark) Color(0xFF0E2B44) else Color(0xFFE0F2FE),
            splashMid = if (dark) Color(0xFF0C1826) else Color(0xFFF3FAFF),
            splashBottom = if (dark) Color(0xFF0B2F30) else Color(0xFFCCFBF1),
            subtleBorder = if (dark) Color(0xFF2D496B) else Color(0xFFBAE6FD)
        )
        AppColorTheme.EMERALD -> KidsThemeExtras(
            colorTheme = theme,
            isDark = dark,
            heroGradientStart = if (dark) Color(0xFF065F46) else Color(0xFF059669),
            heroGradientMid = if (dark) Color(0xFF0F766E) else Color(0xFF10B981),
            heroGradientEnd = if (dark) Color(0xFF0369A1) else Color(0xFF0EA5E9),
            cardSurface = if (dark) Color(0xFF142B22) else Color.White,
            softTint = if (dark) Color(0xFF0B4230) else Color(0xFFD1FAE5),
            splashTop = if (dark) Color(0xFF0D2E22) else Color(0xFFD1FAE5),
            splashMid = if (dark) Color(0xFF0D1D17) else Color(0xFFF2FCF7),
            splashBottom = if (dark) Color(0xFF1E2D18) else Color(0xFFFFF3CC),
            subtleBorder = if (dark) Color(0xFF2E5445) else Color(0xFFA7F3D0)
        )
        AppColorTheme.BERRY -> KidsThemeExtras(
            colorTheme = theme,
            isDark = dark,
            heroGradientStart = if (dark) Color(0xFF4C1D95) else Color(0xFF7C3AED),
            heroGradientMid = if (dark) Color(0xFF6D28D9) else Color(0xFF8B5CF6),
            heroGradientEnd = if (dark) Color(0xFF9D174D) else Color(0xFFEC4899),
            cardSurface = if (dark) Color(0xFF221A38) else Color.White,
            softTint = if (dark) Color(0xFF342063) else Color(0xFFEDE9FE),
            splashTop = if (dark) Color(0xFF2D1B4E) else Color(0xFFEDE9FE),
            splashMid = if (dark) Color(0xFF171127) else Color(0xFFFAF5FF),
            splashBottom = if (dark) Color(0xFF3A1830) else Color(0xFFFCE7F3),
            subtleBorder = if (dark) Color(0xFF46376B) else Color(0xFFDDD6FE)
        )
        AppColorTheme.MANGO -> KidsThemeExtras(
            colorTheme = theme,
            isDark = dark,
            heroGradientStart = if (dark) Color(0xFF9A3412) else Color(0xFFEA580C),
            heroGradientMid = if (dark) Color(0xFFB45309) else Color(0xFFF59E0B),
            heroGradientEnd = if (dark) Color(0xFF854D0E) else Color(0xFFFACC15),
            cardSurface = if (dark) Color(0xFF2B1F15) else Color.White,
            softTint = if (dark) Color(0xFF4F240D) else Color(0xFFFFEDD5),
            splashTop = if (dark) Color(0xFF36220F) else Color(0xFFFFF3CC),
            splashMid = if (dark) Color(0xFF1D150E) else Color(0xFFFFFBF0),
            splashBottom = if (dark) Color(0xFF2E1E14) else Color(0xFFFFEDD5),
            subtleBorder = if (dark) Color(0xFF563F2B) else Color(0xFFFED7AA)
        )
    }
}

val KidsShapes = Shapes(
    small = RoundedCornerShape(14.dp),
    medium = RoundedCornerShape(22.dp),
    large = RoundedCornerShape(28.dp),
    extraLarge = RoundedCornerShape(36.dp)
)

@Composable
fun JunaidMubinTheme(
    darkTheme: Boolean = false,
    colorTheme: AppColorTheme = AppColorTheme.CORAL,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) buildDarkScheme(colorTheme) else buildLightScheme(colorTheme)
    val extras = buildExtras(colorTheme, darkTheme)

    CompositionLocalProvider(LocalKidsThemeExtras provides extras) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            shapes = KidsShapes,
            content = content
        )
    }
}
