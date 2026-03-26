package com.github.shvetsovaTatyana.vkEducation.appDetails.presentation


import ScreenshotsList
import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.github.shvetsovaTatyana.vkEducation.R
import com.github.shvetsovaTatyana.vkEducation.ui.theme.VkEducationTheme

@Composable
fun AppDetailsScreen(
    modifier: Modifier = Modifier,
    navController: NavController
) {
    val viewModel: AppDetailsViewModel = hiltViewModel()
    val uiState by viewModel.uiState.collectAsState()

    val context = LocalContext.current
    val underDevelopmentText = stringResource(R.string.under_developement)

    var descriptionCollapsed by remember { mutableStateOf(false) }

    Column(modifier = modifier.systemBarsPadding()) {
        Toolbar(
            onBackClick = {
                navController.popBackStack()
            },
            onShareClick = {
                Toast.makeText(context, underDevelopmentText, Toast.LENGTH_SHORT).show()
            },
        )
        Spacer(Modifier.height(8.dp))
        when (uiState) {
            is AppDetailsUiState.Error -> {}
            AppDetailsUiState.Loading -> {}
            is AppDetailsUiState.Success -> {
                val appDetails = (uiState as AppDetailsUiState.Success).appDetails
                AppDetailsHeader(
                    app = appDetails,
                    modifier = Modifier.padding(horizontal = 16.dp),
                )
                Spacer(Modifier.height(16.dp))
                InstallButton(
                    onClick = {
                        Toast.makeText(context, underDevelopmentText, Toast.LENGTH_SHORT).show()
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                )
                Spacer(Modifier.height(12.dp))
                ScreenshotsList(
                    screenshotUrlList = appDetails.screenshotUrlList,
                    contentPadding = PaddingValues(horizontal = 16.dp),
                )
                Spacer(Modifier.height(12.dp))
                AppDescription(
                    description = appDetails.description,
                    collapsed = descriptionCollapsed,
                    onReadMoreClick = {
                        descriptionCollapsed = true
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                )
                Spacer(Modifier.height(12.dp))
                HorizontalDivider(
                    modifier = Modifier.padding(horizontal = 16.dp),
                    color = MaterialTheme.colorScheme.outlineVariant,
                )
                Spacer(Modifier.height(12.dp))
                Developer(
                    name = appDetails.developer,
                    onClick = {
                        Toast.makeText(context, underDevelopmentText, Toast.LENGTH_SHORT).show()
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 16.dp),
                )
            }
        }

    }
}

@Preview
@Composable
private fun Preview() {
    VkEducationTheme {
        val navController = rememberNavController()
        AppDetailsScreen(
            modifier = Modifier.fillMaxSize(),
            navController = navController
        )
    }
}