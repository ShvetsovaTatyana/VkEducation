package com.github.shvetsovaTatyana.vkEducation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.github.shvetsovaTatyana.vkEducation.appDetails.presentation.AppDetailsScreen
import com.github.shvetsovaTatyana.vkEducation.ruStore.presentation.RuStoreScreen
import com.github.shvetsovaTatyana.vkEducation.ui.theme.VkEducationTheme
import dagger.hilt.android.AndroidEntryPoint

const val RU_STORE_ROUTE = "ruStore"
const val DETAIL_ROUTE = "detail"

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            VkEducationTheme {
                val navController = rememberNavController()
                NavHost(navController = navController, startDestination = RU_STORE_ROUTE) {
                    composable(RU_STORE_ROUTE) { RuStoreScreen(navController) }
                    composable(DETAIL_ROUTE) { backStackEntry ->
                        AppDetailsScreen(
                            navController = navController
                        )
                    }
                }
            }
        }
    }
}
