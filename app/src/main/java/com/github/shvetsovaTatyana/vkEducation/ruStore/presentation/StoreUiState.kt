package com.github.shvetsovaTatyana.vkEducation.ruStore.presentation

import com.github.shvetsovaTatyana.vkEducation.ruStore.domain.ApplicationEntity

data class StoreUiState(
    val applications: List<ApplicationEntity> = emptyList()
)