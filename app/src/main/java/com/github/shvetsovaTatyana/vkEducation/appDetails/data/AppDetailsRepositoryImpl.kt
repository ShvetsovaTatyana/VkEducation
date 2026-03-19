package com.github.shvetsovaTatyana.vkEducation.appDetails.data

import com.github.shvetsovaTatyana.vkEducation.appDetails.domain.AppDetails
import com.github.shvetsovaTatyana.vkEducation.appDetails.domain.AppRepository

class AppDetailsRepositoryImpl(
    val mapper: AppDetailsMapper,
    val api: AppDetailsApi
) : AppRepository {
    override suspend fun get(): AppDetails {
        val dto = api.getAppDetails()
        val domain = mapper.toDomain(dto)
        return domain
    }
}