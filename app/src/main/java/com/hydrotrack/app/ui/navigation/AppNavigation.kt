package com.hydrotrack.app.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.hydrotrack.app.ui.screens.*

sealed class Screen(val route: String) {
    object Login   : Screen("login")
    object Home    : Screen("home")
    object Stats   : Screen("stats")
    object Profile : Screen("profile")
}

@Composable
fun AppNavigation() {
    val nav = rememberNavController()
    NavHost(navController = nav, startDestination = Screen.Login.route) {
        composable(Screen.Login.route) {
            LoginScreen {
                nav.navigate(Screen.Home.route) {
                    popUpTo(Screen.Login.route) { inclusive = true }
                }
            }
        }
        composable(Screen.Home.route) {
            HomeScreen(
                onNavigateStats   = { nav.navigate(Screen.Stats.route) },
                onNavigateProfile = { nav.navigate(Screen.Profile.route) }
            )
        }
        composable(Screen.Stats.route) {
            StatsScreen { nav.popBackStack() }
        }
        composable(Screen.Profile.route) {
            ProfileScreen(
                onBack   = { nav.popBackStack() },
                onLogout = { nav.navigate(Screen.Login.route) { popUpTo(0) { inclusive = true } } }
            )
        }
    }
}
