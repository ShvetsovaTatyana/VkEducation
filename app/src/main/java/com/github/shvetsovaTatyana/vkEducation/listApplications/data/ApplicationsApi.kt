package com.github.shvetsovaTatyana.vkEducation.listApplications.data

import retrofit2.http.GET

interface ApplicationsApi {
    @GET("/catalog")
    suspend fun getApplicationsDto(): List<ApplicationsDto>
}


