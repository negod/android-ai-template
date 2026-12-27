package com.example.template.feature.home

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.template.designsystem.AppFrame
import com.example.template.designsystem.BrandCard
import com.example.template.designsystem.BrandLogo
import com.example.template.designsystem.Dimensions
import com.example.template.designsystem.Heading
import com.example.template.designsystem.Page
import com.example.template.designsystem.SecondaryButton

@Composable
fun HomeRoute(appName: String, viewModel: HomeViewModel, modifier: Modifier = Modifier) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    HomeScreen(
        appName = appName,
        uiState = uiState,
        onRetry = viewModel::load,
        modifier = modifier
    )
}

@Composable
fun HomeScreen(appName: String, uiState: HomeUiState, onRetry: () -> Unit, modifier: Modifier = Modifier) {
    AppFrame(modifier) {
        Page {
            BrandLogo()
            Heading(appName)
            when (uiState) {
                HomeUiState.Loading -> LinearProgressIndicator(Modifier.fillMaxWidth())
                is HomeUiState.Content -> BrandCard {
                    Text(
                        text = uiState.message,
                        modifier = Modifier.padding(Dimensions.cardPadding),
                        style = MaterialTheme.typography.bodyLarge
                    )
                }

                HomeUiState.Error -> {
                    Text(stringResource(R.string.error_generic))
                    SecondaryButton(stringResource(R.string.retry), onClick = onRetry)
                }
            }
        }
    }
}
