package com.github.shvetsovaTatyana.vkEducation.ruStore.data

import kotlinx.serialization.Serializable

@Serializable
data class ApplicationsDto(
    val id: String,
    val iconUrl: String,
    val name: String,
    val description: String,
    val category: String,
)