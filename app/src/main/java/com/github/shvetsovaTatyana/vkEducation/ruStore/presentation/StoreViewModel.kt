package com.github.shvetsovaTatyana.vkEducation.ruStore.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.github.shvetsovaTatyana.vkEducation.ruStore.data.ApplicationsApi
import com.github.shvetsovaTatyana.vkEducation.ruStore.data.ApplicationsMapper
import com.github.shvetsovaTatyana.vkEducation.ruStore.data.ApplicationsMockRepositoryImpl
import com.github.shvetsovaTatyana.vkEducation.ruStore.domain.ApplicationsRepository
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

class StoreViewModel : ViewModel() {
    private val applicationsRepository: ApplicationsRepository = ApplicationsMockRepositoryImpl(
        mapper = ApplicationsMapper(),
        api = ApplicationsApi()
    )
    private val _uiState = MutableStateFlow(StoreUiState())
    val uiState: StateFlow<StoreUiState> = _uiState.asStateFlow()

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
            val applicationsList = applicationsRepository.getAllApplications()
            _uiState.value = _uiState.value.copy(applications = applicationsList)
        }
}