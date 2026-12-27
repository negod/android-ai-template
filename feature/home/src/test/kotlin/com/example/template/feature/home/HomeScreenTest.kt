package com.example.template.feature.home

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.example.template.designsystem.BrandTheme
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35])
class HomeScreenTest {
    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun `shows content and app name`() {
        composeRule.setContent {
            BrandTheme {
                HomeScreen(
                    appName = "Example App",
                    uiState = HomeUiState.Content("Ready"),
                    onRetry = {}
                )
            }
        }

        composeRule.onNodeWithText("Example App").assertIsDisplayed()
        composeRule.onNodeWithText("Ready").assertIsDisplayed()
    }

    @Test
    fun `offers a retry when loading fails`() {
        var retries = 0
        composeRule.setContent {
            BrandTheme {
                HomeScreen(appName = "Example App", uiState = HomeUiState.Error, onRetry = { retries++ })
            }
        }

        composeRule.onNodeWithText("Retry").performClick()

        assertEquals(1, retries)
    }
}
