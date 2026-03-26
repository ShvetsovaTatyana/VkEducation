package com.github.shvetsovaTatyana.vkEducation.appDetails.domain

interface AppRepository {
    suspend fun getAppDetails(id: String): AppDetails
}