package com.glia.app.navigation

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.glia.app.data.StorageService
import com.glia.app.view.SplashScreen
import com.glia.app.view.WelcomeView
import com.glia.app.viewmodel.WelcomeViewModel

@Composable
fun NavGraph(storageService: StorageService) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route
    ) {
        composable(Screen.Splash.route) {
            SplashScreen(
                onNextScreen = {
                    val nextRoute = if (storageService.isOnboardingComplete()) {
                        Screen.Home.route
                    } else {
                        Screen.Welcome.route
                    }
                    navController.navigate(nextRoute) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                }
            )
        }
        composable(Screen.Welcome.route) {
            val viewModel: WelcomeViewModel = hiltViewModel()
            WelcomeView(
                viewModel = viewModel,
                onNavigateToHome = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Welcome.route) { inclusive = true }
                    }
                }
            )
        }
        composable(Screen.Home.route) {
            // Placeholder for Home View
        }
    }
}
