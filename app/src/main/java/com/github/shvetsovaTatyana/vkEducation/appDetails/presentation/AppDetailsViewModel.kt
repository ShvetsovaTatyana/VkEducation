package com.github.shvetsovaTatyana.vkEducation.appDetails.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.github.shvetsovaTatyana.vkEducation.appDetails.domain.AppRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AppDetailsViewModel @Inject constructor(private val appDetailsRepository: AppRepository) :
    ViewModel() {
    private val _uiState: MutableStateFlow<AppDetailsUiState> = MutableStateFlow(
        AppDetailsUiState.Loading
    )
    val uiState: StateFlow<AppDetailsUiState> = _uiState.asStateFlow()

    init {
        getAppDetails()
    }

    private fun getAppDetails() {
        viewModelScope.launch {
            try {
                val appDetails = appDetailsRepository.getAppDetails(id = "")
                _uiState.value = AppDetailsUiState.Success(appDetails = appDetails)
            } catch (e: Exception) {
                _uiState.value = AppDetailsUiState.Error(message = "Ошибка загрузки: ${e.message}")
            }
        }
    }
}