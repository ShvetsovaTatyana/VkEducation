package com.github.shvetsovaTatyana.vkEducation.listApplications.data

import kotlinx.serialization.Serializable

@Serializable
data class ApplicationsDto(
    val id: String,
    val iconUrl: String,
    val name: String,
    val description: String,
    val category: String,
)