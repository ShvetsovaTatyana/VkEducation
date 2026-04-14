package com.github.shvetsovaTatyana.vkEducation.appDetails.domain

import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetAppDetailsUseCase @Inject constructor(
    private val repository: AppDetailsRepository
) {
    operator fun invoke(id: String): Flow<AppDetails> {
        return repository.getAppDetails(id)
    }
}