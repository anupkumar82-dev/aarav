package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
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

@Immutable
data class EducatorExtendedColors(
    val languageAccent: Color,
    val languageContainer: Color,
    val vedicAccent: Color,
    val vedicContainer: Color,
    val olympiadAccent: Color,
    val olympiadContainer: Color,
    val ncertAccent: Color,
    val ncertContainer: Color,
    val success: Color,
    val successContainer: Color,
    val onSuccessContainer: Color,
    val errorContainerSoft: Color,
    val onErrorContainerSoft: Color,
    val heroOverlayStart: Color,
    val heroOverlayEnd: Color,
    val streakStart: Color,
    val streakEnd: Color
)

private val LightExtendedColors = EducatorExtendedColors(
    languageAccent = TrackLanguageAccent,
    languageContainer = TrackLanguageContainer,
    vedicAccent = TrackVedicAccent,
    vedicContainer = TrackVedicContainer,
    olympiadAccent = TrackOlympiadAccent,
    olympiadContainer = TrackOlympiadContainer,
    ncertAccent = TrackNcertAccent,
    ncertContainer = TrackNcertContainer,
    success = SemanticSuccess,
    successContainer = SemanticSuccessContainer,
    onSuccessContainer = OnSemanticSuccessContainer,
    errorContainerSoft = SemanticErrorContainer,
    onErrorContainerSoft = OnSemanticErrorContainer,
    heroOverlayStart = HeroOverlayStart,
    heroOverlayEnd = HeroOverlayEnd,
    streakStart = StreakFlameStart,
    streakEnd = StreakFlameEnd
)

private val DarkExtendedColors = EducatorExtendedColors(
    languageAccent = DarkTrackLanguageAccent,
    languageContainer = DarkTrackLanguageContainer,
    vedicAccent = DarkTrackVedicAccent,
    vedicContainer = DarkTrackVedicContainer,
    olympiadAccent = DarkTrackOlympiadAccent,
    olympiadContainer = DarkTrackOlympiadContainer,
    ncertAccent = DarkTrackNcertAccent,
    ncertContainer = DarkTrackNcertContainer,
    success = DarkSemanticSuccess,
    successContainer = DarkSemanticSuccessContainer,
    onSuccessContainer = DarkOnSemanticSuccessContainer,
    errorContainerSoft = DarkSemanticErrorContainer,
    onErrorContainerSoft = DarkOnSemanticErrorContainer,
    heroOverlayStart = DarkHeroOverlayStart,
    heroOverlayEnd = DarkHeroOverlayEnd,
    streakStart = StreakFlameStart,
    streakEnd = DarkSaffronSecondary
)

val LocalEducatorColors = staticCompositionLocalOf { LightExtendedColors }

private val LightColorScheme = lightColorScheme(
    primary = IndigoPrimary,
    onPrimary = OnIndigoPrimary,
    primaryContainer = IndigoPrimaryContainer,
    onPrimaryContainer = OnIndigoPrimaryContainer,
    secondary = SaffronSecondary,
    onSecondary = OnSaffronSecondary,
    secondaryContainer = SaffronSecondaryContainer,
    onSecondaryContainer = OnSaffronSecondaryContainer,
    tertiary = EmeraldTertiary,
    onTertiary = OnEmeraldTertiary,
    tertiaryContainer = EmeraldTertiaryContainer,
    onTertiaryContainer = OnEmeraldTertiaryContainer,
    background = WarmIvoryBackground,
    onBackground = InkOnSurface,
    surface = CreamSurface,
    onSurface = InkOnSurface,
    surfaceVariant = WarmSurfaceLow,
    onSurfaceVariant = InkOnSurfaceVariant,
    surfaceContainerLowest = CreamSurface,
    surfaceContainerLow = WarmSurfaceLow,
    surfaceContainer = WarmSurfaceContainer,
    surfaceContainerHigh = WarmSurfaceHigh,
    surfaceContainerHighest = WarmSurfaceHighest,
    outline = WarmOutline,
    outlineVariant = WarmOutlineVariant,
    error = SemanticError,
    onError = Color.White,
    errorContainer = SemanticErrorContainer,
    onErrorContainer = OnSemanticErrorContainer
)

private val DarkColorScheme = darkColorScheme(
    primary = DarkIndigoPrimary,
    onPrimary = DarkOnIndigoPrimary,
    primaryContainer = DarkIndigoPrimaryContainer,
    onPrimaryContainer = DarkOnIndigoPrimaryContainer,
    secondary = DarkSaffronSecondary,
    onSecondary = DarkOnSaffronSecondary,
    secondaryContainer = DarkSaffronSecondaryContainer,
    onSecondaryContainer = DarkOnSaffronSecondaryContainer,
    tertiary = DarkEmeraldTertiary,
    onTertiary = DarkOnEmeraldTertiary,
    tertiaryContainer = DarkEmeraldTertiaryContainer,
    onTertiaryContainer = DarkOnEmeraldTertiaryContainer,
    background = MidnightBackground,
    onBackground = DarkInkOnSurface,
    surface = MidnightSurface,
    onSurface = DarkInkOnSurface,
    surfaceVariant = MidnightSurfaceLow,
    onSurfaceVariant = DarkInkOnSurfaceVariant,
    surfaceContainerLowest = MidnightBackground,
    surfaceContainerLow = MidnightSurfaceLow,
    surfaceContainer = MidnightSurfaceContainer,
    surfaceContainerHigh = MidnightSurfaceHigh,
    surfaceContainerHighest = MidnightSurfaceHighest,
    outline = DarkOutline,
    outlineVariant = DarkOutlineVariant,
    error = DarkSemanticError,
    onError = DarkOnSemanticErrorContainer,
    errorContainer = DarkSemanticErrorContainer,
    onErrorContainer = DarkOnSemanticErrorContainer
)

val EducatorShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun GaursFastEducatorTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val extendedColors = if (darkTheme) DarkExtendedColors else LightExtendedColors

    CompositionLocalProvider(LocalEducatorColors provides extendedColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            shapes = EducatorShapes,
            content = content
        )
    }
}

object EducatorTheme {
    val colors: EducatorExtendedColors
        @Composable get() = LocalEducatorColors.current
}
