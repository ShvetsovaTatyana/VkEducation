package com.github.shvetsovaTatyana.vkEducation.appDetails.data

import com.github.shvetsovaTatyana.vkEducation.appDetails.domain.AppDetails
import com.github.shvetsovaTatyana.vkEducation.appDetails.domain.AppRepository
import javax.inject.Inject

class AppDetailsRepositoryImpl @Inject constructor(
    val mapper: AppDetailsMapper,
    val api: AppDetailsApi
) : AppRepository {
    override suspend fun getAppDetails(id: String): AppDetails {
        val dto = api.getAppDetails(id = id)
        val domain = mapper.toDomain(dto)
        return domain
    }
}