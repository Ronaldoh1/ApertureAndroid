package com.sunflow.reignited.aperture.core.navigation
object NavigationManager { var currentRoute: String = "home"; fun navigateTo(route: String) { currentRoute = route } }