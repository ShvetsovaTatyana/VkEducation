package com.github.shvetsovaTatyana.vkEducation.ruStore.data

import com.github.shvetsovaTatyana.vkEducation.ruStore.domain.ApplicationEntity
import com.github.shvetsovaTatyana.vkEducation.ruStore.domain.ApplicationsRepository

class ApplicationsRepositoryImpl : ApplicationsRepository {
    override suspend fun getAllApplications(): List<ApplicationEntity> {
        TODO("Бэк")
    }
}