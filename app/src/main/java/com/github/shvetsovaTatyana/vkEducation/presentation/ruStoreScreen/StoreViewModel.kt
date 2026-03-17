package com.github.shvetsovaTatyana.vkEducation.presentation.ruStoreScreen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.channels.ReceiveChannel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class StoreViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(StoreUiState())
    val uiState: StateFlow<StoreUiState> = _uiState.asStateFlow()

    private val _snackBarChannel = Channel<String>()
    val snackBarChannel: ReceiveChannel<String> = _snackBarChannel

    init {
        _uiState.value = _uiState.value.copy(applications = listItems)
    }

    fun onLogoClicked() {
        viewModelScope.launch {
            if (_snackBarChannel.trySend("Добро пожаловать в RuStore!").isSuccess) {
                _snackBarChannel.close()
            }
        }
    }

    override fun onCleared() {
        super.onCleared()
        _snackBarChannel.close()
    }
}