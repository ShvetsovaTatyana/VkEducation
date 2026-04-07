package com.github.shvetsovaTatyana.vkEducation.listApplications.data

import com.github.shvetsovaTatyana.vkEducation.listApplications.domain.Application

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