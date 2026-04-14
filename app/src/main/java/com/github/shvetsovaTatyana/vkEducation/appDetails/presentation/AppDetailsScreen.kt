package com.github.shvetsovaTatyana.vkEducation.appDetails.presentation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController

@Composable
fun AppDetailsScreen(
    navController: NavController,
    appId: String
) {
    val viewModel: AppDetailsViewModel = hiltViewModel()
    val uiState by viewModel.uiState.collectAsState()


    LaunchedEffect(appId) {
        viewModel.getAppDetails(appId = appId)
    }

    when (uiState) {
        is AppDetailsUiState.Error -> {}
        AppDetailsUiState.Loading -> {}
        is AppDetailsUiState.Success -> {
            AppDetailsContent(
                navController = navController,
                content = uiState as AppDetailsUiState.Success,
                onWishlistClick = { viewModel.toggleWishlist(appId = appId) }
            )
        }
    }
}
