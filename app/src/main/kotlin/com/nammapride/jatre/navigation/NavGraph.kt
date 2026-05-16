package com.nammapride.jatre.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.*
import com.nammapride.jatre.auth.SessionManager
import com.nammapride.jatre.ui.components.JatreBottomNav
import com.nammapride.jatre.ui.screens.*
import com.nammapride.jatre.ui.screens.auth.LoginScreen
import com.nammapride.jatre.ui.screens.auth.RegisterScreen

private val mainRoutes = setOf("home", "schedule", "map", "alerts", "feedback")
private val subRoutes = setOf("lostfound", "cultural", "parking")

@Composable
fun JatreNavGraph(sessionManager: SessionManager) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    Scaffold(
        bottomBar = {
            if (currentRoute in mainRoutes) {
                JatreBottomNav(
                    currentRoute = currentRoute ?: "home",
                    onNav = { route ->
                        navController.navigate(route) {
                            popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                )
            }
        },
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "splash",
            modifier = Modifier.padding(innerPadding),
        ) {
            composable("splash") {
                SplashScreen(onDone = {
                    val dest = if (sessionManager.isLoggedIn()) "home" else "login"
                    navController.navigate(dest) {
                        popUpTo("splash") { inclusive = true }
                    }
                })
            }

            composable("login") {
                LoginScreen(
                    onLoginSuccess = { token, name ->
                        sessionManager.saveSession(token, name)
                        navController.navigate("home") {
                            popUpTo("login") { inclusive = true }
                        }
                    },
                    onNavigateToRegister = { navController.navigate("register") },
                )
            }

            composable("register") {
                RegisterScreen(
                    onRegisterSuccess = { token, name ->
                        sessionManager.saveSession(token, name)
                        navController.navigate("home") {
                            popUpTo("login") { inclusive = true }
                        }
                    },
                    onNavigateToLogin = { navController.popBackStack() },
                )
            }

            composable("home") {
                HomeScreen(
                    onNav = { route ->
                        navController.navigate(route) {
                            popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                    onSubScreen = { route -> navController.navigate(route) },
                )
            }

            composable("schedule") { ScheduleScreen() }
            composable("map") { MapScreen() }
            composable("alerts") { AlertsScreen() }
            composable("feedback") { FeedbackScreen(onBack = { navController.popBackStack() }) }

            composable("lostfound") { LostFoundScreen(onBack = { navController.popBackStack() }) }
            composable("cultural") { CulturalScreen(onBack = { navController.popBackStack() }) }
            composable("parking") { ParkingScreen(onBack = { navController.popBackStack() }) }
        }
    }
}
