package com.github.shvetsovaTatyana.vkEducation.appDetails.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.github.shvetsovaTatyana.vkEducation.appDetails.domain.AppDetailsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AppDetailsViewModel @Inject constructor(private val appDetailsRepository: AppDetailsRepository) :
    ViewModel() {
    private val _uiState: MutableStateFlow<AppDetailsUiState> = MutableStateFlow(
        AppDetailsUiState.Loading
    )
    val uiState: StateFlow<AppDetailsUiState> = _uiState.asStateFlow()

    fun getAppDetails(appId: String) {
        viewModelScope.launch {
            try {
                appDetailsRepository.getAppDetails(id = appId)
                    .collect { details ->
                        _uiState.value = AppDetailsUiState.Success(appDetails = details)
                    }
            } catch (e: Exception) {
                _uiState.value = AppDetailsUiState.Error(message = "Ошибка загрузки: ${e.message}")
            }
        }
    }

    fun toggleWishlist(appId: String) {
        viewModelScope.launch {
            appDetailsRepository.toggleWishlist(id = appId)
        }
    }
}