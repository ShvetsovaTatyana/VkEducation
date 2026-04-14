package com.github.shvetsovaTatyana.vkEducation.listApplications.presentation

import com.github.shvetsovaTatyana.vkEducation.listApplications.domain.Application

sealed class ListApplicationsUiState {
    object Loading : ListApplicationsUiState()
    data class Error(val message: String) : ListApplicationsUiState()
    data class Success(val applicationList: List<Application>) : ListApplicationsUiState()
}