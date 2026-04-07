package com.github.shvetsovaTatyana.vkEducation.listApplications.data

import com.github.shvetsovaTatyana.vkEducation.listApplications.domain.Application
import com.github.shvetsovaTatyana.vkEducation.listApplications.domain.ApplicationsRepository
import javax.inject.Inject

class ApplicationsRepositoryImpl @Inject constructor(
    private val applicationsApi: ApplicationsApi,
    private val mapper: ApplicationsMapper
) : ApplicationsRepository {
    override suspend fun getAllApplications(): List<Application> {
        val dtoList = applicationsApi.getApplicationsDto()
        val domain = dtoList.map { dto -> mapper.toDomain(dto) }
        return domain
    }
}