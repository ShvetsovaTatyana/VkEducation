package com.github.shvetsovaTatyana.vkEducation.appDetails.domain

import kotlinx.coroutines.flow.Flow

interface AppDetailsRepository {
    fun getAppDetails(id: String): Flow<AppDetails>
    suspend fun toggleWishlist(id: String)
}