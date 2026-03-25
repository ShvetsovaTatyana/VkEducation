package com.github.shvetsovaTatyana.vkEducation.ruStore.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Divider
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.github.shvetsovaTatyana.vkEducation.ui.theme.Gray01
import com.github.shvetsovaTatyana.vkEducation.ui.theme.RuStoreBlue
import com.github.shvetsovaTatyana.vkEducation.ui.theme.VkEducationTheme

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

    Scaffold(
        snackbarHost = { SnackbarHost(snackBarHostState) },
        modifier = Modifier.navigationBarsPadding(),
        topBar = { Header(onLogoClicked = { viewModel.onLogoClicked() }) },
        containerColor = RuStoreBlue
    ) { paddingValues ->
        LazyColumn(
            contentPadding = PaddingValues(8.dp),
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
                .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))
                .background(Color.White),
        ) {
            when (uiState) {
                is StoreUiState.Error -> {}
                StoreUiState.Loading -> {}
                is StoreUiState.Success -> {
                    val applicationsList = (uiState as StoreUiState.Success).applicationList
                    itemsIndexed(applicationsList)
                    { index, item ->
                        ApplicationItem(item, navController = navController)
                        if (index < applicationsList.lastIndex
                        ) {
                            Divider(
                                color = Gray01,
                                thickness = 1.dp,
                                modifier = Modifier.padding(horizontal = 16.dp)
                            )
                        }
                    }
                }
            }

        }
    }
}

@Preview(showBackground = true)
@Composable
fun RuStoreScreenPreview() = VkEducationTheme {
    val navController = rememberNavController()
    RuStoreScreen(navController = navController)
}