package com.example.template.feature.home

import app.cash.turbine.test
import com.example.template.domain.GetGreeting
import com.example.template.domain.Greeting
import com.example.template.domain.GreetingRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class HomeViewModelTest {
    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    @Test
    fun `loads the greeting into content state`() = runTest(mainDispatcherRule.testDispatcher) {
        val viewModel = HomeViewModel(
            GetGreeting(GreetingRepository { Greeting("Hello Android") })
        )

        viewModel.uiState.test {
            assertEquals(HomeUiState.Loading, awaitItem())
            assertEquals(HomeUiState.Content("Hello Android"), awaitItem())
        }
    }

    @Test
    fun `maps repository failures to a safe error state`() = runTest(mainDispatcherRule.testDispatcher) {
        val viewModel = HomeViewModel(
            GetGreeting(GreetingRepository { error("Sensitive service detail") })
        )

        viewModel.uiState.test {
            assertEquals(HomeUiState.Loading, awaitItem())
            assertEquals(HomeUiState.Error, awaitItem())
        }
    }
}
