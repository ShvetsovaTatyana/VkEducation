package com.github.shvetsovaTatyana.vkEducation.ruStore.data

import com.github.shvetsovaTatyana.vkEducation.ruStore.domain.ApplicationEntity
import com.github.shvetsovaTatyana.vkEducation.ruStore.domain.ApplicationsRepository
import javax.inject.Inject

class ApplicationsRepositoryImpl @Inject constructor(
    private val applicationsApi: ApplicationsApi,
    private val mapper: ApplicationsMapper
) : ApplicationsRepository {
    override suspend fun getAllApplications(): List<ApplicationEntity> {
        val dtoList = applicationsApi.getApplicationsDto()
        val domain = dtoList.map { dto -> mapper.toDomain(dto) }
        return domain
    }
}