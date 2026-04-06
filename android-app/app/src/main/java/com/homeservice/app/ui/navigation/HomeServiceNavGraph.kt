package com.homeservice.app.ui.navigation

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.homeservice.app.data.model.UserRole
import com.homeservice.app.ui.screens.AdminScreen
import com.homeservice.app.ui.screens.CustomerScreen
import com.homeservice.app.ui.screens.LoginScreen
import com.homeservice.app.ui.screens.ProviderScreen
import com.homeservice.app.ui.viewmodel.AuthViewModel

@Composable
fun HomeServiceNavGraph() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.LOGIN
    ) {
        composable(Routes.LOGIN) {
            val vm: AuthViewModel = hiltViewModel()
            LoginScreen(
                viewModel = vm,
                onLoggedIn = { user ->
                    when (user.role) {
                        UserRole.CUSTOMER -> navController.navigate(Routes.CUSTOMER_DASHBOARD) { popUpTo(Routes.LOGIN) { inclusive = true } }
                        UserRole.PROVIDER -> navController.navigate(Routes.PROVIDER_DASHBOARD) { popUpTo(Routes.LOGIN) { inclusive = true } }
                        UserRole.ADMIN -> navController.navigate(Routes.ADMIN_DASHBOARD) { popUpTo(Routes.LOGIN) { inclusive = true } }
                    }
                }
            )
        }

        composable(Routes.CUSTOMER_DASHBOARD) { CustomerScreen() }
        composable(Routes.PROVIDER_DASHBOARD) { ProviderScreen() }
        composable(Routes.ADMIN_DASHBOARD) { AdminScreen() }
    }
}
