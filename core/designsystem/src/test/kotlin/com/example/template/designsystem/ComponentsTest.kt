package com.example.template.designsystem

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.test.DeviceConfigurationOverride
import androidx.compose.ui.test.WindowInsets
import androidx.compose.ui.test.assertHeightIsAtLeast
import androidx.compose.ui.test.assertIsNotSelected
import androidx.compose.ui.test.assertIsSelected
import androidx.compose.ui.test.assertWidthIsAtLeast
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.core.graphics.Insets
import androidx.core.view.WindowInsetsCompat
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35])
class ComponentsTest {
    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun `frame counts the keyboard height once`() {
        val keyboard = WindowInsetsCompat.Builder()
            .setInsets(WindowInsetsCompat.Type.ime(), Insets.of(0, 0, 0, KEYBOARD_HEIGHT))
            .build()
        composeRule.setContent {
            DeviceConfigurationOverride(DeviceConfigurationOverride.WindowInsets(keyboard)) {
                BrandTheme {
                    AppFrame(Modifier.testTag("frame")) { Box(Modifier.fillMaxSize().testTag("content")) }
                }
            }
        }

        val frame = composeRule.onNodeWithTag("frame").fetchSemanticsNode().boundsInRoot
        val content = composeRule.onNodeWithTag("content").fetchSemanticsNode().boundsInRoot
        assertEquals(frame.bottom - KEYBOARD_HEIGHT, content.bottom, 1f)
    }

    @Test
    fun `tab bar marks the selected tab`() {
        composeRule.setContent {
            var selected by remember { mutableIntStateOf(0) }
            BrandTheme {
                TabBar(listOf(TabItem("One", BrandIcons.list), TabItem("Two", BrandIcons.grid)), selected) {
                    selected = it
                }
            }
        }

        composeRule.onNodeWithText("One").assertIsSelected()
        composeRule.onNodeWithText("Two").performClick().assertIsSelected()
        composeRule.onNodeWithText("One").assertIsNotSelected()
    }

    @Test
    fun `back button and icon buttons are large enough to tap`() {
        var backs = 0
        composeRule.setContent {
            BrandTheme { BackHeader("Title", { backs++ }) { RoundIconButton(BrandIcons.bell, "Bell") {} } }
        }

        listOf("Back", "Bell").forEach {
            composeRule.onNodeWithContentDescription(it)
                .assertWidthIsAtLeast(Dimensions.touchTarget)
                .assertHeightIsAtLeast(Dimensions.touchTarget)
        }
        composeRule.onNodeWithContentDescription("Back").performClick()
        assertEquals(1, backs)
    }

    @Test
    fun `logo uses the same highlight as the theme`() {
        val fromResources = RuntimeEnvironment.getApplication().getColor(R.color.brand_highlight)

        assertEquals(BrandHighlight.toArgb(), Color(fromResources).toArgb())
    }

    @Test
    fun `catalog opens every page`() {
        composeRule.setContent { BrandTheme { DesignCatalog() } }

        composeRule.onNodeWithText("Highlight").assertExists()
        composeRule.onNodeWithText("Type").performClick()
        composeRule.onNodeWithText("labelSmall, 13/17").performScrollTo()
        composeRule.onNodeWithText("Parts").performClick()
        composeRule.onNodeWithText("Label").performScrollTo()
    }

    private companion object {
        const val KEYBOARD_HEIGHT = 200
    }
}
