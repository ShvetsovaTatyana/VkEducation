package com.github.shvetsovaTatyana.vkEducation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.github.shvetsovaTatyana.vkEducation.appDetails.presentation.AppDetailsScreen
import com.github.shvetsovaTatyana.vkEducation.listApplications.presentation.RuStoreScreen
import com.github.shvetsovaTatyana.vkEducation.ui.theme.VkEducationTheme
import dagger.hilt.android.AndroidEntryPoint

const val RU_STORE_ROUTE = "ruStore"
const val DETAIL_ROUTE = "detail/{appId}"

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
                    composable(
                        DETAIL_ROUTE,
                        arguments = listOf(
                            navArgument("appId") { type = NavType.StringType }
                        )) { backStackEntry ->
                        val appId = backStackEntry.arguments?.getString("appId")
                        appId?.let {
                            AppDetailsScreen(
                                navController = navController,
                                appId = it
                            )
                        }
                    }
                }
            }
        }
    }
}
