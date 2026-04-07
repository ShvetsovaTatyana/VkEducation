package com.github.shvetsovaTatyana.vkEducation.appDetails.data

import com.github.shvetsovaTatyana.vkEducation.appDetails.domain.AppDetails
import com.github.shvetsovaTatyana.vkEducation.appDetails.data.local.AppDetailsEntity

class AppDetailsMapper() {
    fun toEntity(dto: AppDetailsDto): AppDetailsEntity {
        val entity = AppDetailsEntity(
            id = dto.id,
            name = dto.name,
            developer = dto.developer,
            category = dto.category,
            ageRating = dto.ageRating,
            size = dto.size,
            iconUrl = dto.iconUrl,
            screenshotUrlList = dto.screenshotUrlList.joinToString(","),
            description = dto.description,
        )
        return entity
    }

    fun toDomain(entity: AppDetailsEntity): AppDetails {
        val domain = AppDetails(
            id = entity.id,
            name = entity.name,
            developer = entity.developer,
            category = entity.category,
            ageRating = entity.ageRating,
            size = entity.size,
            iconUrl = entity.iconUrl,
            screenshotUrlList = if (entity.screenshotUrlList.isEmpty()) {
                emptyList()
            } else {
                entity.screenshotUrlList.split(",")
            },
            description = entity.description,
            isInWishlist = entity.isInWishlist
        )
        return domain
    }
}