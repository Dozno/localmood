package com.lcdcode.moodcairns.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Theme Constants
const val THEME_RETRO_RPG = 0
const val THEME_VIBRANT_DARK = 1
const val THEME_EDITORIAL = 2

// Retro RPG (Monochrome & Bold)
private val RetroRPGLightColors = lightColorScheme(
    primary = Color.Black,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFE5E5E5),
    onPrimaryContainer = Color.Black,
    secondary = Color.Black,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFEDEDED),
    onSecondaryContainer = Color.Black,
    background = Color.White,
    onBackground = Color.Black,
    surface = Color.White,
    onSurface = Color.Black,
    surfaceVariant = Color(0xFFF2F2F2),
    onSurfaceVariant = Color(0xFF3A3A3A),
    outline = Color.Black,
    outlineVariant = Color(0xFFBDBDBD),
    surfaceContainerLowest = Color.White,
    surfaceContainerLow = Color(0xFFFAFAFA),
    surfaceContainer = Color(0xFFF7F7F7),
    surfaceContainerHigh = Color(0xFFEFEFEF),
    surfaceContainerHighest = Color(0xFFE7E7E7),
)

private val RetroRPGDarkColors = darkColorScheme(
    primary = Color.White,
    onPrimary = Color.Black,
    primaryContainer = Color(0xFF1A1A1A),
    onPrimaryContainer = Color.White,
    secondary = Color.White,
    onSecondary = Color.Black,
    secondaryContainer = Color(0xFF1F1F1F),
    onSecondaryContainer = Color.White,
    background = Color.Black,
    onBackground = Color.White,
    surface = Color.Black,
    onSurface = Color.White,
    surfaceVariant = Color(0xFF171717),
    onSurfaceVariant = Color(0xFFCFCFCF),
    outline = Color.White,
    outlineVariant = Color(0xFF5A5A5A),
    surfaceContainerLowest = Color.Black,
    surfaceContainerLow = Color(0xFF090909),
    surfaceContainer = Color(0xFF0E0E0E),
    surfaceContainerHigh = Color(0xFF161616),
    surfaceContainerHighest = Color(0xFF1F1F1F),
)

// Vibrant Dark Dashboard
private val VibrantDarkColors = darkColorScheme(
    primary = Color(0xFFFF4500), // Burnt Orange
    // Dark ink on burnt orange keeps small labels comfortably readable.
    onPrimary = Color(0xFF1A0800),
    primaryContainer = Color(0xFF4A1B06),
    onPrimaryContainer = Color(0xFFFFD9C7),
    secondary = Color(0xFF2563EB), // Electric Blue
    onSecondary = Color.White,
    secondaryContainer = Color(0xFF16285C),
    onSecondaryContainer = Color(0xFFDCE7FF),
    background = Color(0xFF0A0A0A),
    onBackground = Color.White,
    surface = Color(0xFF121214),
    onSurface = Color.White,
    surfaceVariant = Color(0xFF1E1E22),
    onSurfaceVariant = Color(0xFFD4D4D8),
    outline = Color(0xFF3F3F46),
    outlineVariant = Color(0xFF27272A),
    surfaceContainerLowest = Color(0xFF08080A),
    surfaceContainerLow = Color(0xFF111114),
    surfaceContainer = Color(0xFF17171A),
    surfaceContainerHigh = Color(0xFF1E1E23),
    surfaceContainerHighest = Color(0xFF28282E),
)

// Editorial Minimalist
private val EditorialLightColors = lightColorScheme(
    primary = Color(0xFF18181B),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFE4E4E7),
    onPrimaryContainer = Color(0xFF18181B),
    secondary = Color(0xFF71717A),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFE4E4E7),
    onSecondaryContainer = Color(0xFF18181B),
    background = Color(0xFFF3F4F6),
    onBackground = Color(0xFF18181B),
    surface = Color.White,
    onSurface = Color(0xFF18181B),
    surfaceVariant = Color(0xFFEDEDF0),
    onSurfaceVariant = Color(0xFF52525B),
    outline = Color(0xFFC4C4CC),
    outlineVariant = Color(0xFFE4E4E7),
    surfaceContainerLowest = Color.White,
    surfaceContainerLow = Color(0xFFF8F8FA),
    surfaceContainer = Color(0xFFF3F4F6),
    surfaceContainerHigh = Color(0xFFEDEEF1),
    surfaceContainerHighest = Color(0xFFE6E7EB),
)

private val EditorialDarkColors = darkColorScheme(
    primary = Color(0xFFF3F4F6),
    onPrimary = Color(0xFF18181B),
    primaryContainer = Color(0xFF27272A),
    onPrimaryContainer = Color(0xFFF3F4F6),
    secondary = Color(0xFFA1A1AA),
    onSecondary = Color(0xFF18181B),
    secondaryContainer = Color(0xFF27272A),
    onSecondaryContainer = Color(0xFFF3F4F6),
    background = Color(0xFF09090B),
    onBackground = Color(0xFFF3F4F6),
    surface = Color(0xFF141417),
    onSurface = Color(0xFFF3F4F6),
    surfaceVariant = Color(0xFF1F1F23),
    onSurfaceVariant = Color(0xFFA1A1AA),
    outline = Color(0xFF3F3F46),
    outlineVariant = Color(0xFF27272A),
    surfaceContainerLowest = Color(0xFF09090B),
    surfaceContainerLow = Color(0xFF0E0E10),
    surfaceContainer = Color(0xFF121214),
    surfaceContainerHigh = Color(0xFF1A1A1E),
    surfaceContainerHighest = Color(0xFF222227),
)

// Fallback backgrounds
internal const val LIGHT_BACKGROUND_ARGB = 0xFFFBF7F1.toInt()
internal const val DARK_BACKGROUND_ARGB = 0xFF16140F.toInt()

private val DefaultLightColors = lightColorScheme(
    primary = Color(0xFF6E5A41),
    onPrimary = Color.White,
    background = Color(LIGHT_BACKGROUND_ARGB),
    onBackground = Color(0xFF1D1B17),
    surface = Color(LIGHT_BACKGROUND_ARGB),
    onSurface = Color(0xFF1D1B17),
    outline = Color(0xFF7F7769),
)

private val DefaultDarkColors = darkColorScheme(
    primary = Color(0xFFDCC2A0),
    onPrimary = Color(0xFF3C2E18),
    background = Color(DARK_BACKGROUND_ARGB),
    onBackground = Color(0xFFE8E2D7),
    surface = Color(DARK_BACKGROUND_ARGB),
    onSurface = Color(0xFFE8E2D7),
    outline = Color(0xFF998F80),
)

// Retro RPG: terminal-like monospace with heavy display weights.
private val RetroRPGTypography = Typography().let { base ->
    val mono = FontFamily.Monospace
    base.copy(
        displayLarge = base.displayLarge.copy(fontFamily = mono, fontWeight = FontWeight.Black),
        displayMedium = base.displayMedium.copy(fontFamily = mono, fontWeight = FontWeight.Black),
        displaySmall = base.displaySmall.copy(fontFamily = mono, fontWeight = FontWeight.Black),
        headlineLarge = base.headlineLarge.copy(fontFamily = mono, fontWeight = FontWeight.Black),
        headlineMedium = base.headlineMedium.copy(fontFamily = mono, fontWeight = FontWeight.Black),
        headlineSmall = base.headlineSmall.copy(fontFamily = mono, fontWeight = FontWeight.Black),
        titleLarge = base.titleLarge.copy(fontFamily = mono, fontWeight = FontWeight.Bold),
        titleMedium = base.titleMedium.copy(fontFamily = mono, fontWeight = FontWeight.Bold),
        titleSmall = base.titleSmall.copy(fontFamily = mono, fontWeight = FontWeight.Bold),
        bodyLarge = base.bodyLarge.copy(fontFamily = mono),
        bodyMedium = base.bodyMedium.copy(fontFamily = mono),
        bodySmall = base.bodySmall.copy(fontFamily = mono),
        labelLarge = base.labelLarge.copy(fontFamily = mono, fontWeight = FontWeight.Bold),
        labelMedium = base.labelMedium.copy(fontFamily = mono, fontWeight = FontWeight.Bold),
        labelSmall = base.labelSmall.copy(fontFamily = mono, fontWeight = FontWeight.Bold),
    )
}

// Vibrant dashboard: confident sans with tight, bold titles.
private val VibrantDarkTypography = Typography().let { base ->
    base.copy(
        displayLarge = base.displayLarge.copy(fontWeight = FontWeight.Black, letterSpacing = (-1).sp),
        displayMedium = base.displayMedium.copy(fontWeight = FontWeight.Black, letterSpacing = (-0.5).sp),
        displaySmall = base.displaySmall.copy(fontWeight = FontWeight.Black, letterSpacing = (-0.25).sp),
        headlineLarge = base.headlineLarge.copy(fontWeight = FontWeight.Black),
        headlineMedium = base.headlineMedium.copy(fontWeight = FontWeight.ExtraBold),
        headlineSmall = base.headlineSmall.copy(fontWeight = FontWeight.Bold),
        titleLarge = base.titleLarge.copy(fontWeight = FontWeight.Bold),
        titleMedium = base.titleMedium.copy(fontWeight = FontWeight.SemiBold),
        titleSmall = base.titleSmall.copy(fontWeight = FontWeight.SemiBold),
        labelLarge = base.labelLarge.copy(fontWeight = FontWeight.Bold),
        labelMedium = base.labelMedium.copy(fontWeight = FontWeight.SemiBold),
        labelSmall = base.labelSmall.copy(fontWeight = FontWeight.SemiBold),
    )
}

// Editorial: serif display headings against a quiet sans body.
private val EditorialTypography = Typography().let { base ->
    val serif = FontFamily.Serif
    val sans = FontFamily.SansSerif
    base.copy(
        displayLarge = base.displayLarge.copy(fontFamily = serif, fontWeight = FontWeight.Medium, letterSpacing = (-0.5).sp),
        displayMedium = base.displayMedium.copy(fontFamily = serif, fontWeight = FontWeight.Medium, letterSpacing = (-0.25).sp),
        displaySmall = base.displaySmall.copy(fontFamily = serif, fontWeight = FontWeight.Medium),
        headlineLarge = base.headlineLarge.copy(fontFamily = serif, fontWeight = FontWeight.Medium),
        headlineMedium = base.headlineMedium.copy(fontFamily = serif, fontWeight = FontWeight.Medium),
        headlineSmall = base.headlineSmall.copy(fontFamily = serif, fontWeight = FontWeight.Medium),
        titleLarge = base.titleLarge.copy(fontFamily = serif, fontWeight = FontWeight.Medium),
        titleMedium = base.titleMedium.copy(fontFamily = serif, fontWeight = FontWeight.Medium),
        titleSmall = base.titleSmall.copy(fontFamily = sans, fontWeight = FontWeight.SemiBold),
        bodyLarge = base.bodyLarge.copy(fontFamily = sans),
        bodyMedium = base.bodyMedium.copy(fontFamily = sans),
        bodySmall = base.bodySmall.copy(fontFamily = sans),
        labelLarge = base.labelLarge.copy(fontFamily = sans, fontWeight = FontWeight.Medium, letterSpacing = 0.3.sp),
        labelMedium = base.labelMedium.copy(fontFamily = sans, fontWeight = FontWeight.Medium, letterSpacing = 1.2.sp),
        labelSmall = base.labelSmall.copy(fontFamily = sans, fontWeight = FontWeight.Medium, letterSpacing = 0.8.sp),
    )
}

@Composable
fun MoodCairnsTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false, // Disabled for explicit design themes
    designTheme: Int = THEME_RETRO_RPG,
    content: @Composable () -> Unit,
) {
    val colors: ColorScheme = when (designTheme) {
        THEME_RETRO_RPG -> if (darkTheme) RetroRPGDarkColors else RetroRPGLightColors
        THEME_VIBRANT_DARK -> VibrantDarkColors // Always dark
        THEME_EDITORIAL -> if (darkTheme) EditorialDarkColors else EditorialLightColors
        else -> {
            if (dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                val ctx = LocalContext.current
                if (darkTheme) dynamicDarkColorScheme(ctx) else dynamicLightColorScheme(ctx)
            } else {
                if (darkTheme) DefaultDarkColors else DefaultLightColors
            }
        }
    }

    val shapes = when (designTheme) {
        THEME_RETRO_RPG -> Shapes(
            extraSmall = RoundedCornerShape(0.dp),
            small = RoundedCornerShape(2.dp),
            medium = RoundedCornerShape(4.dp),
            large = RoundedCornerShape(6.dp),
            extraLarge = RoundedCornerShape(8.dp),
        )
        THEME_VIBRANT_DARK -> Shapes(
            extraSmall = RoundedCornerShape(10.dp),
            small = RoundedCornerShape(16.dp),
            medium = RoundedCornerShape(24.dp),
            large = RoundedCornerShape(28.dp),
            extraLarge = RoundedCornerShape(32.dp),
        )
        THEME_EDITORIAL -> Shapes(
            extraSmall = RoundedCornerShape(0.dp),
            small = RoundedCornerShape(2.dp),
            medium = RoundedCornerShape(6.dp),
            large = RoundedCornerShape(12.dp),
            extraLarge = RoundedCornerShape(24.dp),
        )
        else -> MaterialTheme.shapes
    }

    val typography = when (designTheme) {
        THEME_RETRO_RPG -> RetroRPGTypography
        THEME_VIBRANT_DARK -> VibrantDarkTypography
        THEME_EDITORIAL -> EditorialTypography
        else -> Typography()
    }

    MaterialTheme(
        colorScheme = colors,
        shapes = shapes,
        typography = typography,
        content = content,
    )
}
