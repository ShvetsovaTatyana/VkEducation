package com.github.shvetsovaTatyana.vkEducation.listApplications.domain

import javax.inject.Inject

class GetAllApplicationsUseCase @Inject constructor(
    private val repository: ApplicationsRepository
) {
    suspend operator fun invoke(): List<Application> {
        return repository.getAllApplications()
    }
}