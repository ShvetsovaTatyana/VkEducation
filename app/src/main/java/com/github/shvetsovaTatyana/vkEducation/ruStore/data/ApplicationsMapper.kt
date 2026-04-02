package com.github.shvetsovaTatyana.vkEducation.ruStore.data

import com.github.shvetsovaTatyana.vkEducation.ruStore.domain.Application

class ApplicationsMapper {
    fun toDomain(applicationsDto: ApplicationsDto): Application =
        Application(
            id = applicationsDto.id,
            icon = applicationsDto.iconUrl,
            name = applicationsDto.name,
            description = applicationsDto.description,
            category = applicationsDto.category
        )
}