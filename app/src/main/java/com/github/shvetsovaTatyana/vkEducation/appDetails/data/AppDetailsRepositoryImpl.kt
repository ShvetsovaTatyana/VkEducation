package com.github.shvetsovaTatyana.vkEducation.appDetails.data

import com.github.shvetsovaTatyana.vkEducation.appDetails.data.local.AppDetailsDao
import com.github.shvetsovaTatyana.vkEducation.appDetails.domain.AppDetails
import com.github.shvetsovaTatyana.vkEducation.appDetails.domain.AppDetailsRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onStart
import javax.inject.Inject

class AppDetailsRepositoryImpl @Inject constructor(
    val mapper: AppDetailsMapper,
    val api: AppDetailsApi,
    val dao: AppDetailsDao
) : AppDetailsRepository {
    override fun getAppDetails(id: String): Flow<AppDetails> {
        return dao.getAppDetailsById(id).onStart {
            val appDetails = dao.getAppDetailsById(id).firstOrNull()
            if (appDetails == null) {

                val dto = api.getAppDetails(id = id)
                val entity = mapper.toEntity(dto)
                dao.insertAppDetails(entity)
            }
        }.filterNotNull()
            .map { entity -> mapper.toDomain(entity) }.flowOn(Dispatchers.IO)
    }

    override suspend fun toggleWishlist(id: String) {
        val appDetails = dao.getAppDetailsById(id).firstOrNull()
        appDetails?.let {
            if (it.isInWishlist) {
                dao.updateWishlistStatus(id, false)
            } else
                dao.updateWishlistStatus(id, true)
        }
    }
}