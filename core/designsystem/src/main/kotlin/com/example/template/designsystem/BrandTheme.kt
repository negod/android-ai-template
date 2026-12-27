// This file is the colour palette and type scale. Each number is named by the colour or text role it is assigned to.
@file:Suppress("MagicNumber")

package com.example.template.designsystem

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.ExperimentalTextApi
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontVariation
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp

internal val White = Color(0xFFFFFFFF)
internal val Navy = Color(0xFF3C4151)
private val Cream = Color(0xFFF8F4EF)
internal val Night = Color(0xFF23262F)
private val NightCard = Color(0xFF2E323E)
private val NightLine = Color(0xFF4A4F5E)

/** The orange of backedeconsulting.se. Text on it is [OnBrandHighlight], because white has too little contrast. */
val BrandHighlight = Color(0xFFFE904D)
val OnBrandHighlight = Navy

internal val LightColors = lightColorScheme(
    primary = Navy,
    onPrimary = White,
    primaryContainer = Color(0xFFFFE3D1),
    onPrimaryContainer = Navy,
    secondary = Navy,
    onSecondary = White,
    secondaryContainer = Color(0xFFFFE3D1),
    onSecondaryContainer = Navy,
    tertiary = Color(0xFFAF4C12),
    onTertiary = White,
    tertiaryContainer = Color(0xFFFFE3D1),
    onTertiaryContainer = Navy,
    background = Cream,
    onBackground = Navy,
    surface = Cream,
    onSurface = Navy,
    surfaceVariant = White,
    onSurfaceVariant = Color(0xFF6B6B6B),
    surfaceContainerLowest = White,
    surfaceContainerLow = Cream,
    surfaceContainer = White,
    surfaceContainerHigh = Cream,
    surfaceContainerHighest = White,
    outline = Color(0xFF8A8178),
    outlineVariant = Color(0xFFE5DDD4),
    error = Color(0xFFB3261E)
)

internal val DarkColors = darkColorScheme(
    primary = BrandHighlight,
    onPrimary = Night,
    primaryContainer = NightLine,
    onPrimaryContainer = Cream,
    secondary = BrandHighlight,
    onSecondary = Night,
    secondaryContainer = NightLine,
    onSecondaryContainer = Cream,
    tertiary = BrandHighlight,
    onTertiary = Night,
    tertiaryContainer = NightLine,
    onTertiaryContainer = Cream,
    background = Night,
    onBackground = Cream,
    surface = Night,
    onSurface = Cream,
    surfaceVariant = NightCard,
    onSurfaceVariant = Color(0xFFB9B4AE),
    surfaceContainerLowest = Night,
    surfaceContainerLow = Night,
    surfaceContainer = NightCard,
    surfaceContainerHigh = NightCard,
    surfaceContainerHighest = NightCard,
    outline = Color(0xFFA8A29B),
    outlineVariant = NightLine,
    error = Color(0xFFFFB3A8)
)

@OptIn(ExperimentalTextApi::class)
private fun family(resource: Int, vararg weights: FontWeight) = FontFamily(
    weights.map { Font(resource, it, variationSettings = FontVariation.Settings(FontVariation.weight(it.weight))) }
)

private val Playfair = family(R.font.playfair_display, FontWeight.Bold)
private val Inter = family(R.font.inter, FontWeight.Normal, FontWeight.Medium, FontWeight.SemiBold, FontWeight.Bold)

private fun serif(size: Int, line: Int) = TextStyle(
    fontFamily = Playfair,
    fontWeight = FontWeight.Bold,
    fontSize = size.sp,
    lineHeight = line.sp,
    letterSpacing = (-0.02).em,
    fontFeatureSettings = "lnum"
)

private fun sans(size: Int, line: Int, weight: FontWeight = FontWeight.Normal) =
    TextStyle(fontFamily = Inter, fontWeight = weight, fontSize = size.sp, lineHeight = line.sp)

private val BrandTypography = Typography(
    displayLarge = sans(56, 60, FontWeight.SemiBold),
    displayMedium = serif(72, 72),
    displaySmall = serif(44, 48),
    headlineLarge = serif(32, 38),
    headlineMedium = serif(26, 32),
    headlineSmall = serif(24, 30),
    titleLarge = serif(22, 27),
    titleMedium = sans(18, 23, FontWeight.SemiBold),
    titleSmall = sans(16, 21, FontWeight.SemiBold),
    bodyLarge = sans(16, 22),
    bodyMedium = sans(15, 20),
    bodySmall = sans(13, 17),
    labelLarge = sans(16, 21, FontWeight.SemiBold),
    labelMedium = sans(14, 18, FontWeight.SemiBold),
    labelSmall = sans(13, 17, FontWeight.SemiBold)
)

private val BrandShapes = Shapes(
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(8.dp),
    large = RoundedCornerShape(16.dp),
    extraLarge = RoundedCornerShape(16.dp)
)

/** Wrap every screen, preview and UI test in this theme. It follows the system setting for dark mode. */
@Composable
fun BrandTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = if (isSystemInDarkTheme()) DarkColors else LightColors,
        shapes = BrandShapes,
        typography = BrandTypography,
        content = content
    )
}
