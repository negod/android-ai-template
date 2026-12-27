package com.example.template.feature.home

import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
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
            MaterialTheme {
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
}
