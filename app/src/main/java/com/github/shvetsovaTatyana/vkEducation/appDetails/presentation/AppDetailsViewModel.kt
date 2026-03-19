package com.github.shvetsovaTatyana.vkEducation.appDetails.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.github.shvetsovaTatyana.vkEducation.appDetails.data.AppDetailsApi
import com.github.shvetsovaTatyana.vkEducation.appDetails.data.AppDetailsMapper
import com.github.shvetsovaTatyana.vkEducation.appDetails.data.AppDetailsRepositoryImpl
import com.github.shvetsovaTatyana.vkEducation.appDetails.domain.AppRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AppDetailsViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(AppDetailsUiState())
    val uiState: StateFlow<AppDetailsUiState> = _uiState.asStateFlow()

    private val appDetailsRepository: AppRepository = AppDetailsRepositoryImpl(
        mapper = AppDetailsMapper(),
        api = AppDetailsApi()
    )

    init {
        getAppDetails()
    }

    private fun getAppDetails() {
        viewModelScope.launch {
            val appDetails = appDetailsRepository.get()
            _uiState.value = _uiState.value.copy(app = appDetails)
        }
    }
}