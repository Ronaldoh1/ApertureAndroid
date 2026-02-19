package com.sunflow.reignited.aperture.navigation

/**
 * App-level routes — mirrors iOS AppRootView conditional rendering.
 */
sealed class AppRoute(val route: String) {
    data object Tutorial : AppRoute("tutorial")
    data object Auth : AppRoute("auth?startInSignUp={startInSignUp}") {
        fun createRoute(startInSignUp: Boolean = false) = "auth?startInSignUp=$startInSignUp"
    }
    data object Main : AppRoute("main")
}
