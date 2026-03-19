package com.github.shvetsovaTatyana.vkEducation.ruStore.data

import com.github.shvetsovaTatyana.vkEducation.ruStore.domain.ApplicationEntity
import com.github.shvetsovaTatyana.vkEducation.ruStore.domain.ApplicationsRepository

class ApplicationsMockRepositoryImpl(
    val mapper: ApplicationsMapper,
    val api: ApplicationsApi
) : ApplicationsRepository {
    override suspend fun getAllApplications(): List<ApplicationEntity> {
        val dtoList = api.getApplicationsDto()
        val domain = dtoList.map { dto -> mapper.toDomain(dto) }
        return domain
    }
}