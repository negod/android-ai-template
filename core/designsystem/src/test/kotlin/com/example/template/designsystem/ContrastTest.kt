package com.example.template.designsystem

import androidx.compose.material3.ColorScheme
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import org.junit.Assert.assertTrue
import org.junit.Test

/** WCAG AA: 4.5 for text and 3 for outlines that carry meaning. */
class ContrastTest {
    @Test
    fun `text is readable on every colour role`() {
        listOf(LightColors, DarkColors).flatMap(::textPairs).forEach { (name, text, fill) ->
            assertContrast(name, text, fill, TEXT)
        }
    }

    @Test
    fun `text is readable on every accent and outlines stand out`() {
        listOf(LightAccents to LightColors, DarkAccents to DarkColors).forEach { (accents, colors) ->
            accents.forEach { (accent, tint) ->
                assertContrast("$accent text", tint.on, tint.fill, TEXT)
                assertContrast("$accent edge on page", tint.edge, colors.background, OUTLINE)
                assertContrast("$accent edge on card", tint.edge, colors.surfaceContainer, OUTLINE)
            }
        }
    }

    private fun textPairs(colors: ColorScheme) = listOf(
        Triple("highlight", OnBrandHighlight, BrandHighlight),
        Triple("primary", colors.onPrimary, colors.primary),
        Triple("primaryContainer", colors.onPrimaryContainer, colors.primaryContainer),
        Triple("tertiary", colors.onTertiary, colors.tertiary),
        Triple("tertiary on page", colors.tertiary, colors.background),
        Triple("page", colors.onBackground, colors.background),
        Triple("card", colors.onSurface, colors.surfaceContainer),
        Triple("muted on page", colors.onSurfaceVariant, colors.background),
        Triple("muted on card", colors.onSurfaceVariant, colors.surfaceContainer),
        Triple("error on page", colors.error, colors.background)
    )

    private fun assertContrast(name: String, a: Color, b: Color, minimum: Float) {
        val (dark, light) = listOf(a.luminance(), b.luminance()).sorted()
        val ratio = (light + GLARE) / (dark + GLARE)
        assertTrue("$name has contrast $ratio, needs $minimum", ratio >= minimum)
    }

    private companion object {
        const val TEXT = 4.5f
        const val OUTLINE = 3f
        const val GLARE = 0.05f
    }
}
