package com.github.shvetsovaTatyana.vkEducation.ruStore.data

import com.github.shvetsovaTatyana.vkEducation.ruStore.domain.ApplicationEntities

class ApplicationsMapper {
    fun toDomain(applicationsDto: ApplicationsDto): ApplicationEntities =
        ApplicationEntities(
            icon = applicationsDto.iconUrl.toInt(),
            name = applicationsDto.name,
            description = applicationsDto.description,
            category = applicationsDto.category
        )
}