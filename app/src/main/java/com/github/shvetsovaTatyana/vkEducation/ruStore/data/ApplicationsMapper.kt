package com.github.shvetsovaTatyana.vkEducation.ruStore.data

import com.github.shvetsovaTatyana.vkEducation.ruStore.domain.ApplicationEntity

class ApplicationsMapper {
    fun toDomain(applicationsDto: ApplicationsDto): ApplicationEntity =
        ApplicationEntity(
            id = applicationsDto.id,
            icon = applicationsDto.iconUrl,
            name = applicationsDto.name,
            description = applicationsDto.description,
            category = applicationsDto.category
        )
}