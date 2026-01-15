package com.example.fishapp.ui.viewmodel


data class CapturaUiState(
    val isLoading: Boolean = false,
    val error: String? = null,
    val currentCapturaId: Long? = null
)
