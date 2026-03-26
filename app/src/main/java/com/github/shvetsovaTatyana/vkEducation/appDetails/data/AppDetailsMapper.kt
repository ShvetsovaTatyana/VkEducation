package com.github.shvetsovaTatyana.vkEducation.appDetails.data

import com.github.shvetsovaTatyana.vkEducation.appDetails.domain.AppDetails

class AppDetailsMapper() {
    fun toDomain(dto: AppDetailsDto): AppDetails {
        val domain = AppDetails(
            id = "",
            name = dto.name,
            developer = dto.developer,
            category = dto.category,
            ageRating = dto.ageRating,
            size = dto.size,
            iconUrl = dto.iconUrl,
            screenshotUrlList = dto.screenshotUrlList,
            description = dto.description
        )
        return domain
    }
}