package com.github.shvetsovaTatyana.vkEducation.ruStore.presentation

import com.github.shvetsovaTatyana.vkEducation.ruStore.domain.Application

sealed class StoreUiState {
    object Loading : StoreUiState()
    data class Error(val message: String) : StoreUiState()
    data class Success(val applicationList: List<Application>) : StoreUiState()
}