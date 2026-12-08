package com.example.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import com.example.data.preferences.ReadingTextColor
import com.example.data.preferences.SacredPalette
import com.example.data.preferences.VisualMode

@Immutable
data class BhaktiVisualStyle(
    val visualMode: VisualMode = VisualMode.MULTI_COLOR,
    val palette: SacredPalette = SacredPalette.KESAR_SAFFRON,
    val readingTextColor: ReadingTextColor = ReadingTextColor.DEFAULT,
    val resolvedReadingTextColor: Color = TempleInk,
    val fontScale: Float = 1.0f,
    val headerGradientStart: Color = KumkumPrimary,
    val headerGradientEnd: Color = MarigoldSecondary,
    val goldAccent: Color = GoldGlow
) {
    val isMultiColor: Boolean get() = visualMode == VisualMode.MULTI_COLOR
    val isDark: Boolean get() = visualMode == VisualMode.DARK
}

val LocalBhaktiStyle = staticCompositionLocalOf { BhaktiVisualStyle() }

private val MinimalLightColorScheme = lightColorScheme(
    primary = KumkumPrimary,
    onPrimary = KumkumOnPrimary,
    primaryContainer = KumkumContainer,
    onPrimaryContainer = KumkumOnContainer,
    secondary = MarigoldSecondary,
    onSecondary = Color.White,
    secondaryContainer = MarigoldContainer,
    onSecondaryContainer = MarigoldOnContainer,
    tertiary = PeacockTertiary,
    onTertiary = Color.White,
    tertiaryContainer = PeacockContainer,
    onTertiaryContainer = Color(0xFF00201D),
    background = SandalwoodBg,
    onBackground = TempleInk,
    surface = SandalwoodBg,
    onSurface = TempleInk,
    surfaceVariant = SandalwoodSurfaceVariant,
    onSurfaceVariant = TempleInkMuted,
    surfaceContainerLow = SandalwoodSurface,
    surfaceContainer = Color(0xFFFAF0E0),
    surfaceContainerHigh = Color(0xFFF3E4CE),
    outline = TempleOutline
)

private val SacredDarkColorScheme = darkColorScheme(
    primary = NightPrimary,
    onPrimary = NightOnPrimary,
    primaryContainer = NightPrimaryContainer,
    onPrimaryContainer = NightOnPrimaryContainer,
    secondary = NightSecondary,
    onSecondary = Color(0xFF3E2900),
    secondaryContainer = NightSecondaryContainer,
    onSecondaryContainer = Color(0xFFFFE7BE),
    tertiary = Color(0xFF5FD8CE),
    onTertiary = Color(0xFF003733),
    background = NightBg,
    onBackground = NightText,
    surface = NightSurface,
    onSurface = NightText,
    surfaceVariant = NightSurfaceVariant,
    onSurfaceVariant = NightTextMuted,
    surfaceContainerLow = Color(0xFF1F1410),
    surfaceContainer = Color(0xFF281A15),
    surfaceContainerHigh = Color(0xFF33221C),
    outline = Color(0xFF5D463B)
)

private fun multiColorSchemeFor(palette: SacredPalette): ColorScheme {
    return when (palette) {
        SacredPalette.KESAR_SAFFRON -> lightColorScheme(
            primary = KesarPrimary,
            onPrimary = Color.White,
            primaryContainer = Color(0xFFFFD6C2),
            onPrimaryContainer = Color(0xFF430E00),
            secondary = KesarSecondary,
            onSecondary = Color(0xFF3A2400),
            secondaryContainer = Color(0xFFFFECC2),
            onSecondaryContainer = Color(0xFF3A2400),
            tertiary = KesarTertiary,
            onTertiary = Color.White,
            tertiaryContainer = Color(0xFFF3D4FA),
            onTertiaryContainer = Color(0xFF340044),
            background = KesarBg,
            onBackground = TempleInk,
            surface = KesarBg,
            onSurface = TempleInk,
            surfaceVariant = Color(0xFFF9E2CD),
            onSurfaceVariant = TempleInkMuted,
            surfaceContainerLow = KesarSurface,
            surfaceContainer = Color(0xFFFFE8D2),
            surfaceContainerHigh = Color(0xFFFCDCC0),
            outline = Color(0xFFDABBA1)
        )
        SacredPalette.NEELKANTH_ROYAL -> lightColorScheme(
            primary = NeelPrimary,
            onPrimary = Color.White,
            primaryContainer = Color(0xFFD1E4FF),
            onPrimaryContainer = Color(0xFF001D36),
            secondary = NeelSecondary,
            onSecondary = Color.White,
            secondaryContainer = Color(0xFFC2F2EC),
            onSecondaryContainer = Color(0xFF00201D),
            tertiary = NeelTertiary,
            onTertiary = Color.White,
            tertiaryContainer = Color(0xFFFFDCC4),
            onTertiaryContainer = Color(0xFF3A1400),
            background = NeelBg,
            onBackground = Color(0xFF102030),
            surface = NeelBg,
            onSurface = Color(0xFF102030),
            surfaceVariant = Color(0xFFDAE8F8),
            onSurfaceVariant = Color(0xFF45596F),
            surfaceContainerLow = NeelSurface,
            surfaceContainer = Color(0xFFDCEBFF),
            surfaceContainerHigh = Color(0xFFCFE2FC),
            outline = Color(0xFF9EB5CE)
        )
        SacredPalette.DEVI_SHAKTI -> lightColorScheme(
            primary = ShaktiPrimary,
            onPrimary = Color.White,
            primaryContainer = Color(0xFFFFD8E4),
            onPrimaryContainer = Color(0xFF3E001D),
            secondary = ShaktiSecondary,
            onSecondary = Color.White,
            secondaryContainer = Color(0xFFFFDBC9),
            onSecondaryContainer = Color(0xFF3D0E00),
            tertiary = ShaktiTertiary,
            onTertiary = Color(0xFF3A2400),
            tertiaryContainer = Color(0xFFFFECBF),
            onTertiaryContainer = Color(0xFF3A2400),
            background = ShaktiBg,
            onBackground = Color(0xFF31111D),
            surface = ShaktiBg,
            onSurface = Color(0xFF31111D),
            surfaceVariant = Color(0xFFF7D7E1),
            onSurfaceVariant = Color(0xFF6B4352),
            surfaceContainerLow = ShaktiSurface,
            surfaceContainer = Color(0xFFFADCE6),
            surfaceContainerHigh = Color(0xFFF5CEDC),
            outline = Color(0xFFD7A8B9)
        )
        SacredPalette.VRINDAVAN_EMERALD -> lightColorScheme(
            primary = VrindavanPrimary,
            onPrimary = Color.White,
            primaryContainer = Color(0xFFC4F3D6),
            onPrimaryContainer = Color(0xFF00210E),
            secondary = VrindavanSecondary,
            onSecondary = Color.White,
            secondaryContainer = Color(0xFFC3F0F5),
            onSecondaryContainer = Color(0xFF002023),
            tertiary = VrindavanTertiary,
            onTertiary = Color.White,
            tertiaryContainer = Color(0xFFFFDFC4),
            onTertiaryContainer = Color(0xFF3A1900),
            background = VrindavanBg,
            onBackground = Color(0xFF12261A),
            surface = VrindavanBg,
            onSurface = Color(0xFF12261A),
            surfaceVariant = Color(0xFFD6EEDD),
            onSurfaceVariant = Color(0xFF425E4C),
            surfaceContainerLow = VrindavanSurface,
            surfaceContainer = Color(0xFFD8F2E2),
            surfaceContainerHigh = Color(0xFFC8EBD6),
            outline = Color(0xFFA0C2AC)
        )
    }
}

@Composable
fun DivyaBhaktiTheme(
    visualMode: VisualMode = VisualMode.MULTI_COLOR,
    palette: SacredPalette = SacredPalette.KESAR_SAFFRON,
    readingTextColor: ReadingTextColor = ReadingTextColor.DEFAULT,
    fontScale: Float = 1.0f,
    content: @Composable () -> Unit
) {
    val colorScheme = when (visualMode) {
        VisualMode.LIGHT -> MinimalLightColorScheme
        VisualMode.DARK -> SacredDarkColorScheme
        VisualMode.MULTI_COLOR -> multiColorSchemeFor(palette)
    }

    val (gradStart, gradEnd) = when (visualMode) {
        VisualMode.LIGHT -> Color(0xFFFFF6E8) to Color(0xFFF8E8D0)
        VisualMode.DARK -> Color(0xFF3E180B) to Color(0xFF1E110C)
        VisualMode.MULTI_COLOR -> when (palette) {
            SacredPalette.KESAR_SAFFRON -> Color(0xFFB72B0D) to Color(0xFFE68A1E)
            SacredPalette.NEELKANTH_ROYAL -> Color(0xFF0D47A1) to Color(0xFF00838F)
            SacredPalette.DEVI_SHAKTI -> Color(0xFF880E4F) to Color(0xFFD84315)
            SacredPalette.VRINDAVAN_EMERALD -> Color(0xFF145A32) to Color(0xFF00796B)
        }
    }

    val resolvedInk = when {
        readingTextColor == ReadingTextColor.DEFAULT -> colorScheme.onSurface
        visualMode == VisualMode.DARK -> Color(readingTextColor.darkHex)
        else -> Color(readingTextColor.lightHex)
    }

    val style = BhaktiVisualStyle(
        visualMode = visualMode,
        palette = palette,
        readingTextColor = readingTextColor,
        resolvedReadingTextColor = resolvedInk,
        fontScale = fontScale,
        headerGradientStart = gradStart,
        headerGradientEnd = gradEnd,
        goldAccent = GoldGlow
    )

    CompositionLocalProvider(LocalBhaktiStyle provides style) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = buildBhaktiTypography(fontScale),
            content = content
        )
    }
}
