// This file is the accent palette. Each number is named by the accent it is assigned to.
@file:Suppress("MagicNumber")

package com.example.template.designsystem

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.ui.graphics.Color

/** Colours that tell things apart, such as categories. Never let the colour alone carry the meaning. */
enum class Accent { ORANGE, NAVY, SAGE, SKY, PLUM, OCHRE }

/** Colours for one accent: [fill] with [on] as text colour, and [edge] for an outline on a page or card. */
data class AccentColors(val fill: Color, val on: Color, val edge: Color = fill)

internal val LightAccents = mapOf(
    Accent.ORANGE to AccentColors(BrandHighlight, Navy, Color(0xFFC9581C)),
    Accent.NAVY to AccentColors(Navy, White),
    Accent.SAGE to AccentColors(Color(0xFF58735A), White),
    Accent.SKY to AccentColors(Color(0xFF4A6E92), White),
    Accent.PLUM to AccentColors(Color(0xFF8A4B64), White),
    Accent.OCHRE to AccentColors(Color(0xFF856414), White)
)

internal val DarkAccents = mapOf(
    Accent.ORANGE to AccentColors(BrandHighlight, Night),
    Accent.NAVY to AccentColors(Color(0xFFAEB6CC), Night),
    Accent.SAGE to AccentColors(Color(0xFFA3C0A5), Night),
    Accent.SKY to AccentColors(Color(0xFF9BBBDA), Night),
    Accent.PLUM to AccentColors(Color(0xFFD9A3B8), Night),
    Accent.OCHRE to AccentColors(Color(0xFFE3C36B), Night)
)

@Composable
@ReadOnlyComposable
fun Accent.colors(): AccentColors = (if (isSystemInDarkTheme()) DarkAccents else LightAccents).getValue(this)
