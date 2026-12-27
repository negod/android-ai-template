package com.example.template

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.template.data.InMemoryGreetingRepository
import com.example.template.domain.GetGreeting
import com.example.template.feature.home.HomeRoute
import com.example.template.feature.home.HomeViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val appName = getString(R.string.app_name)
        val getGreeting = GetGreeting(InMemoryGreetingRepository(appName))

        setContent {
            AndroidTemplateTheme {
                val homeViewModel: HomeViewModel = viewModel(
                    factory = HomeViewModel.factory(getGreeting)
                )
                HomeRoute(
                    appName = appName,
                    viewModel = homeViewModel
                )
            }
        }
    }
}

@Composable
private fun AndroidTemplateTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = if (isSystemInDarkTheme()) darkColorScheme() else lightColorScheme(),
        content = content
    )
}
