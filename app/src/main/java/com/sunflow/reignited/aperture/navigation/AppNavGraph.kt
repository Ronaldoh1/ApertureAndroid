package com.sunflow.reignited.aperture.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.sunflow.reignited.aperture.core.designsystem.components.LoadingOverlay
import com.sunflow.reignited.aperture.core.logging.AppLogger
import com.sunflow.reignited.aperture.features.auth.contract.AuthRoute
import com.sunflow.reignited.aperture.features.auth.ui.AuthScreen
import com.sunflow.reignited.aperture.features.tutorial.contract.TutorialRoute
import com.sunflow.reignited.aperture.features.tutorial.ui.TutorialScreen
import com.sunflow.reignited.aperture.session.OnboardingManager
import com.sunflow.reignited.aperture.session.SessionManager

/**
 * Root navigation graph — mirrors iOS AppRootView.
 *
 * Flow: Bootstrap → Tutorial (if first time) → Auth → RootTabScreen
 * SessionManager drives auth state transitions automatically.
 */
@Composable
fun AppNavGraph(
    sessionManager: SessionManager,
    onboardingManager: OnboardingManager,
) {
    val navController = rememberNavController()

    val isBootstrapping by sessionManager.isBootstrapping.collectAsStateWithLifecycle()
    val isOnboardingBootstrapping by onboardingManager.isBootstrapping.collectAsStateWithLifecycle()
    val isAuthenticated by sessionManager.isAuthenticated.collectAsStateWithLifecycle()
    val hasSeenTutorial by onboardingManager.hasSeenTutorial.collectAsStateWithLifecycle()

    // Determine start destination based on state
    val startDestination = when {
        isBootstrapping || isOnboardingBootstrapping -> "loading"
        !hasSeenTutorial -> AppRoute.Tutorial.route
        !isAuthenticated -> AppRoute.Auth.createRoute(false)
        else -> AppRoute.Main.route
    }

    // React to auth state changes (mirrors SessionStore → AppRootView)
    LaunchedEffect(isAuthenticated, hasSeenTutorial, isBootstrapping, isOnboardingBootstrapping) {
        if (isBootstrapping || isOnboardingBootstrapping) return@LaunchedEffect

        val current = navController.currentDestination?.route
        AppLogger.info(
            "Nav state: authenticated=$isAuthenticated, seenTutorial=$hasSeenTutorial, current=$current",
            category = "Nav"
        )

        when {
            !hasSeenTutorial && current != AppRoute.Tutorial.route -> {
                navController.navigate(AppRoute.Tutorial.route) {
                    popUpTo(0) { inclusive = true }
                }
            }
            isAuthenticated && current != AppRoute.Main.route -> {
                navController.navigate(AppRoute.Main.route) {
                    popUpTo(0) { inclusive = true }
                }
            }
            !isAuthenticated && current == AppRoute.Main.route -> {
                navController.navigate(AppRoute.Auth.createRoute(false)) {
                    popUpTo(0) { inclusive = true }
                }
            }
        }
    }

    NavHost(
        navController = navController,
        startDestination = startDestination,
    ) {
        // Loading / Bootstrap
        composable("loading") {
            LoadingOverlay(message = "Opening the aperture…")
        }

        // Tutorial
        composable(AppRoute.Tutorial.route) {
            TutorialScreen(
                onRoute = { route ->
                    AppLogger.info("Tutorial route: $route", category = "Nav")
                    when (route) {
                        is TutorialRoute.AuthStartSignUp -> {
                            navController.navigate(AppRoute.Auth.createRoute(startInSignUp = true)) {
                                popUpTo(AppRoute.Tutorial.route) { inclusive = true }
                            }
                        }
                        is TutorialRoute.AuthStartSignIn -> {
                            navController.navigate(AppRoute.Auth.createRoute(startInSignUp = false)) {
                                popUpTo(AppRoute.Tutorial.route) { inclusive = true }
                            }
                        }
                        is TutorialRoute.Landing -> {
                            navController.navigate(AppRoute.Main.route) {
                                popUpTo(0) { inclusive = true }
                            }
                        }
                    }
                }
            )
        }

        // Auth
        composable(
            route = AppRoute.Auth.route,
            arguments = listOf(
                navArgument("startInSignUp") {
                    type = NavType.BoolType
                    defaultValue = false
                }
            )
        ) {
            AuthScreen(
                onRoute = { route ->
                    AppLogger.info("Auth route: $route", category = "Nav")
                    when (route) {
                        is AuthRoute.Landing -> {
                            // SessionManager auto-detects auth state change
                        }
                        is AuthRoute.Tutorial -> {
                            onboardingManager.resetForDebug()
                            navController.navigate(AppRoute.Tutorial.route) {
                                popUpTo(0) { inclusive = true }
                            }
                        }
                    }
                }
            )
        }

        // Main — RootTabScreen with 5-tab bottom nav
        composable(AppRoute.Main.route) {
            RootTabScreen()
        }
    }
}
