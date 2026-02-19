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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors
import com.sunflow.reignited.aperture.features.cosmos.ui.CosmosScreen
import com.sunflow.reignited.aperture.features.landing.ui.LandingScreen
import com.sunflow.reignited.aperture.features.placeholder.AlexandriaPlaceholder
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
    Home("tab_home", "Home", Icons.Filled.AutoAwesome),
    Timeline("tab_timeline", "Timeline", Icons.Filled.History),
    Cosmos("tab_cosmos", "Cosmos", Icons.Filled.Public),
    Alexandria("tab_alexandria", "Alexandria", Icons.Filled.LibraryBooks),
    More("tab_more", "More", Icons.Filled.MoreHoriz),
}

/**
 * Root tab screen — pixel-matched to iOS RootTabView.
 * Now receives TabNavigator for cross-module tab switching
 * (Landing card → Cosmos tab, etc.)
 */
@Composable
fun RootTabScreen(
    tabNavigator: TabNavigator,
) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    // Listen for programmatic tab switches from Landing cards
    LaunchedEffect(Unit) {
        tabNavigator.tabEvents.collect { tab ->
            navController.navigate(tab.route) {
                popUpTo(navController.graph.findStartDestination().id) {
                    saveState = true
                }
                launchSingleTop = true
                restoreState = true
            }
        }
    }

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
            composable(Tab.Cosmos.route) { CosmosScreen() }
            composable(Tab.Alexandria.route) { AlexandriaPlaceholder() }
            composable(Tab.More.route) { MorePlaceholder() }
        }
    }
}
