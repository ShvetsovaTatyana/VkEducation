package com.github.shvetsovaTatyana.vkEducation.listApplications.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.github.shvetsovaTatyana.vkEducation.listApplications.domain.GetAllApplicationsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ListApplicationsViewModel @Inject constructor(
    private val getAllApplicationsUseCase: GetAllApplicationsUseCase
) :
    ViewModel() {
    private val _uiState: MutableStateFlow<ListApplicationsUiState> =
        MutableStateFlow(ListApplicationsUiState.Loading)
    val uiState: StateFlow<ListApplicationsUiState> = _uiState.asStateFlow()

    private val _snackBarChannel = Channel<String>()
    val snackBarChannel = _snackBarChannel.receiveAsFlow()

    init {
        getApplications()
    }

    fun onLogoClicked() {
        viewModelScope.launch {
            _snackBarChannel.send("Добро пожаловать в RuStore!")
        }
    }

    private fun getApplications() =
        viewModelScope.launch {
            try {
                val applicationsList = getAllApplicationsUseCase()
                _uiState.value = ListApplicationsUiState.Success(applicationList = applicationsList)
            } catch (e: Exception) {
                _uiState.value =
                    ListApplicationsUiState.Error(message = "Ошибка загрузки: ${e.message}")
            }
        }
}