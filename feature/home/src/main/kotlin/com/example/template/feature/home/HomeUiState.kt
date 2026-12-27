package com.example.template.feature.home

sealed interface HomeUiState {
    data object Loading : HomeUiState

    data class Content(val message: String) : HomeUiState

    data object Error : HomeUiState
}
