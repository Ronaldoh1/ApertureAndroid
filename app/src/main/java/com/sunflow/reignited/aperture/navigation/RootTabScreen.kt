package com.sunflow.reignited.aperture.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.LibraryBooks
import androidx.compose.material.icons.filled.MoreHoriz
import androidx.compose.material.icons.filled.Public
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors
import com.sunflow.reignited.aperture.features.landing.ui.LandingScreen
import com.sunflow.reignited.aperture.features.placeholder.AlexandriaPlaceholder
import com.sunflow.reignited.aperture.features.placeholder.CosmosPlaceholder
import com.sunflow.reignited.aperture.features.placeholder.MorePlaceholder
import com.sunflow.reignited.aperture.features.placeholder.TimelinePlaceholder

/**
 * Tab definition — mirrors iOS RootTabView tab items.
 */
enum class Tab(
    val route: String,
    val label: String,
    val icon: ImageVector,
) {
    Home("tab_home", "Home", Icons.Filled.AutoAwesome),         // sparkles
    Timeline("tab_timeline", "Timeline", Icons.Filled.History),  // clock.arrow.circlepath
    Cosmos("tab_cosmos", "Cosmos", Icons.Filled.Public),         // globe.americas.fill
    Alexandria("tab_alexandria", "Alexandria", Icons.Filled.LibraryBooks), // books.vertical.fill
    More("tab_more", "More", Icons.Filled.MoreHoriz),           // ellipsis.circle.fill
}

/**
 * Root tab screen — pixel-matched to iOS RootTabView.
 * 5-tab bottom navigation: Home, Timeline, Cosmos, Alexandria, More.
 * Cyan accent on selected tab, cosmic-dark bar background.
 */
@Composable
fun RootTabScreen() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    Scaffold(
        containerColor = Color.Transparent,
        bottomBar = {
            NavigationBar(
                containerColor = ApertureColors.GradientStart.copy(alpha = 0.95f),
                contentColor = ApertureColors.TextPrimary,
            ) {
                Tab.entries.forEach { tab ->
                    val selected = currentDestination?.hierarchy?.any { it.route == tab.route } == true

                    NavigationBarItem(
                        selected = selected,
                        onClick = {
                            navController.navigate(tab.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = {
                            Icon(
                                imageVector = tab.icon,
                                contentDescription = tab.label,
                            )
                        },
                        label = { Text(tab.label) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = ApertureColors.Cyan,
                            selectedTextColor = ApertureColors.Cyan,
                            unselectedIconColor = ApertureColors.TextMuted,
                            unselectedTextColor = ApertureColors.TextMuted,
                            indicatorColor = ApertureColors.Cyan.copy(alpha = 0.12f),
                        ),
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Tab.Home.route,
            modifier = Modifier.padding(innerPadding),
        ) {
            composable(Tab.Home.route) { LandingScreen() }
            composable(Tab.Timeline.route) { TimelinePlaceholder() }
            composable(Tab.Cosmos.route) { CosmosPlaceholder() }
            composable(Tab.Alexandria.route) { AlexandriaPlaceholder() }
            composable(Tab.More.route) { MorePlaceholder() }
        }
    }
}
