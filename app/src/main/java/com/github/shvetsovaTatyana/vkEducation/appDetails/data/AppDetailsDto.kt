package com.github.shvetsovaTatyana.vkEducation.appDetails.data

import com.github.shvetsovaTatyana.vkEducation.appDetails.domain.Category

data class AppDetailsDto(
    val name: String,
    val developer: String,
    val category: Category,
    val ageRating: Int,
    val size: Float,
    val iconUrl: String,
    val screenshotUrlList: List<String>,
    val description: String,
)