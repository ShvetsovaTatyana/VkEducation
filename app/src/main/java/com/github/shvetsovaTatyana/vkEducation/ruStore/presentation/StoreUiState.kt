package com.github.shvetsovaTatyana.vkEducation.ruStore.presentation

import com.github.shvetsovaTatyana.vkEducation.ruStore.domain.ApplicationEntity

sealed class StoreUiState {
    object Loading : StoreUiState()
    data class Error(val message: String) : StoreUiState()
    data class Success(val applicationList: List<ApplicationEntity>) : StoreUiState()
}