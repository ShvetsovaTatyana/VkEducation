package com.github.shvetsovaTatyana.vkEducation.ruStore.data

import retrofit2.http.GET

interface ApplicationsApi {
    @GET("/catalog")
    suspend fun getApplicationsDto(): List<ApplicationsDto>
}


