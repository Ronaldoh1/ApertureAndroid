package com.sunflow.reignited.aperture.navigation

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.sunflow.reignited.aperture.core.designsystem.components.LoadingOverlay
import com.sunflow.reignited.aperture.core.legal.LegalGateManager
import com.sunflow.reignited.aperture.core.legal.LegalGateScreen
import com.sunflow.reignited.aperture.core.logging.AppLogger
import com.sunflow.reignited.aperture.core.onboarding.ApertureIntroductionView
import com.sunflow.reignited.aperture.features.auth.contract.AuthRoute
import com.sunflow.reignited.aperture.features.auth.ui.AuthScreen
import com.sunflow.reignited.aperture.features.launch.LaunchAnimationScreen
import com.sunflow.reignited.aperture.features.tutorial.contract.TutorialRoute
import com.sunflow.reignited.aperture.features.tutorial.ui.TutorialScreen
import com.sunflow.reignited.aperture.session.OnboardingManager
import com.sunflow.reignited.aperture.session.SessionManager

/**
 * Root navigation graph — mirrors iOS AppRootView.
 *
 * Flow (matching iOS exactly):
 *   1. LaunchAnimation (overlay, ~2s, fades out)
 *   2. LegalGate (if consent not complete)
 *   3. Introduction (if first launch, 5-page pager)
 *   4. Bootstrap loading ("Opening the aperture…")
 *   5. Auth screen (if not authenticated) OR Main (if authenticated)
 */
@Composable
fun AppNavGraph(
    sessionManager: SessionManager,
    onboardingManager: OnboardingManager,
    tabNavigator: TabNavigator,
    legalGateManager: LegalGateManager? = null,
) {
    // Core state
    val isBootstrapping by sessionManager.isBootstrapping.collectAsStateWithLifecycle()
    val isOnboardingBootstrapping by onboardingManager.isBootstrapping.collectAsStateWithLifecycle()
    val isAuthenticated by sessionManager.isAuthenticated.collectAsStateWithLifecycle()
    val hasSeenTutorial by onboardingManager.hasSeenTutorial.collectAsStateWithLifecycle()

    // Pre-nav overlay states (matching iOS AppRootView ZStack)
    var showLaunchAnimation by remember { mutableStateOf(true) }
    var showLegalGate by remember { mutableStateOf(false) }
    var showIntroduction by remember { mutableStateOf(false) }

    // Check legal gate state
    val legalGateVisible = legalGateManager?.let {
        val show by it.showLegalGate.collectAsStateWithLifecycle()
        show
    } ?: false

    // After launch animation completes, check legal gate
    LaunchedEffect(showLaunchAnimation, legalGateVisible) {
        if (!showLaunchAnimation) {
            showLegalGate = legalGateVisible
        }
    }

    // After legal gate completes, check introduction
    LaunchedEffect(showLegalGate, hasSeenTutorial) {
        if (!showLaunchAnimation && !showLegalGate && !hasSeenTutorial) {
            showIntroduction = true
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {

        // Layer 0: Main navigation content (only when overlays are done)
        if (!showLaunchAnimation && !showLegalGate && !showIntroduction) {
            MainNavContent(
                sessionManager = sessionManager,
                onboardingManager = onboardingManager,
                tabNavigator = tabNavigator,
                isBootstrapping = isBootstrapping || isOnboardingBootstrapping,
                isAuthenticated = isAuthenticated,
                hasSeenTutorial = hasSeenTutorial,
            )
        }

        // Layer 1: Introduction overlay (z=999 in iOS)
        AnimatedVisibility(
            visible = showIntroduction,
            enter = fadeIn(tween(300)),
            exit = fadeOut(tween(300))
        ) {
            ApertureIntroductionView(
                onComplete = {
                    onboardingManager.markSeen()
                    showIntroduction = false
                }
            )
        }

        // Layer 2: Legal gate (z=1000 in iOS)
        AnimatedVisibility(
            visible = showLegalGate && !showLaunchAnimation,
            enter = fadeIn(tween(300)),
            exit = fadeOut(tween(300))
        ) {
            if (legalGateManager != null) {
                LegalGateScreen(
                    legalGateManager = legalGateManager,
                    onComplete = {
                        showLegalGate = false
                    }
                )
            }
        }

        // Layer 3: Launch animation (z=2000 in iOS, shows first)
        AnimatedVisibility(
            visible = showLaunchAnimation,
            enter = fadeIn(),
            exit = fadeOut(tween(400))
        ) {
            LaunchAnimationScreen(
                onComplete = {
                    showLaunchAnimation = false
                }
            )
        }
    }
}

/**
 * Inner nav content — the actual NavHost for auth/main flow.
 * Only renders after launch animation, legal gate, and introduction are done.
 */
@Composable
private fun MainNavContent(
    sessionManager: SessionManager,
    onboardingManager: OnboardingManager,
    tabNavigator: TabNavigator,
    isBootstrapping: Boolean,
    isAuthenticated: Boolean,
    hasSeenTutorial: Boolean,
) {
    val navController = rememberNavController()

    val startDestination = when {
        isBootstrapping -> "loading"
        !isAuthenticated -> AppRoute.Auth.createRoute(false)
        else -> AppRoute.Main.route
    }

    // React to auth state changes
    LaunchedEffect(isAuthenticated, isBootstrapping) {
        if (isBootstrapping) return@LaunchedEffect

        val current = navController.currentDestination?.route
        AppLogger.info(
            "Nav state: authenticated=$isAuthenticated, current=$current",
            category = "Nav"
        )

        when {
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
        composable("loading") {
            LoadingOverlay(message = "Opening the aperture\u2026")
        }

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
                        is AuthRoute.Landing -> { /* SessionManager auto-detects */ }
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

        composable(AppRoute.Main.route) {
            RootTabScreen(tabNavigator = tabNavigator)
        }
    }
}
