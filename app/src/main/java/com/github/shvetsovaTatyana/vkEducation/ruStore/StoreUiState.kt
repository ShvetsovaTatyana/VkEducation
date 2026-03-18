package com.github.shvetsovaTatyana.vkEducation.ruStore

import com.github.shvetsovaTatyana.vkEducation.ruStore.domain.ApplicationEntities

data class StoreUiState(
    val applications: List<ApplicationEntities> = emptyList()
)