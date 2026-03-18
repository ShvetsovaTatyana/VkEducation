package com.github.shvetsovaTatyana.vkEducation.ruStore.data

import com.github.shvetsovaTatyana.vkEducation.ruStore.domain.ApplicationEntities
import com.github.shvetsovaTatyana.vkEducation.ruStore.domain.ApplicationsRepository

class ApplicationsRepositoryImpl : ApplicationsRepository {
    override suspend fun getAllApplications(): List<ApplicationEntities> {
        TODO("Бэк")
    }
}