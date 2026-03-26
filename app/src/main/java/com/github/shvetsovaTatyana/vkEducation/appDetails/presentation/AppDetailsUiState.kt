package com.github.shvetsovaTatyana.vkEducation.appDetails.presentation

import com.github.shvetsovaTatyana.vkEducation.appDetails.domain.AppDetails

sealed class AppDetailsUiState {
    object Loading : AppDetailsUiState()
    data class Error(val message: String) : AppDetailsUiState()
    data class Success(val appDetails: AppDetails) : AppDetailsUiState()
}
