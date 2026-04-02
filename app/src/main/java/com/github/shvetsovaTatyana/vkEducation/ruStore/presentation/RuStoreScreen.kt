package com.github.shvetsovaTatyana.vkEducation.ruStore.presentation

import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.github.shvetsovaTatyana.vkEducation.DETAIL_ROUTE

@Composable
fun RuStoreScreen(navController: NavController) {
    val viewModel: StoreViewModel = hiltViewModel()
    val uiState by viewModel.uiState.collectAsState()

    val snackBarHostState = remember { SnackbarHostState() }

    LaunchedEffect(Unit) {
        viewModel.snackBarChannel.collect { message ->
            snackBarHostState.showSnackbar(
                message = message,
                duration = SnackbarDuration.Short
            )
        }
    }
    when (uiState) {
        is StoreUiState.Error -> {}
        StoreUiState.Loading -> {}
        is StoreUiState.Success -> {
            RuStoreContent(
                content = uiState as StoreUiState.Success,
                onLogoClicked = { viewModel.onLogoClicked() },
                onItemClick = { appId -> navController.navigate("detail/$appId") }
            )
        }
    }
}
