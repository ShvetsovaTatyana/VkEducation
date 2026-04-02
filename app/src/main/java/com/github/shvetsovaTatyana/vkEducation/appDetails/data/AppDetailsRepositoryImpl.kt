package com.github.shvetsovaTatyana.vkEducation.appDetails.data

import com.github.shvetsovaTatyana.vkEducation.appDetails.data.local.AppDetailsDao
import com.github.shvetsovaTatyana.vkEducation.appDetails.domain.AppDetails
import com.github.shvetsovaTatyana.vkEducation.appDetails.domain.AppRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class AppDetailsRepositoryImpl @Inject constructor(
    val mapper: AppDetailsMapper,
    val api: AppDetailsApi,
    val dao: AppDetailsDao
) : AppRepository {
    override suspend fun getAppDetails(id: String): AppDetails {
        return withContext(Dispatchers.IO) {
            val appDetailsEntity = dao.getAppDetailsById(id)
            var domain: AppDetails
            if (appDetailsEntity != null) {
                domain = mapper.toDomain(appDetailsEntity)
            } else {
                val dto = api.getAppDetails(id = id)
                val entity = mapper.toEntity(dto)
                dao.insertAppDetails(entity)
                domain = mapper.toDomain(entity)
            }
            domain
        }
    }
}