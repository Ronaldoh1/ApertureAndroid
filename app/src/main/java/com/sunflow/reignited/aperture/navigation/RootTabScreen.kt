package com.sunflow.reignited.aperture.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.MoreHoriz
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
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
import com.sunflow.reignited.aperture.features.awakening.ui.AwakeningScreen
import com.sunflow.reignited.aperture.features.chronokeeper.ui.ChronokeeperChatScreen
import com.sunflow.reignited.aperture.features.cosmos.ui.CosmosScreen
import com.sunflow.reignited.aperture.features.landing.ui.LandingScreen
import com.sunflow.reignited.aperture.features.more.ui.MoreScreen
import com.sunflow.reignited.aperture.features.timeline.ui.TimelineScreen

// 6-tab layout matching iOS: Home | Timeline | Cosmos | Awakening | Guide | More
enum class Tab(val route: String, val label: String, val icon: ImageVector) {
    Home("tab_home", "Home", Icons.Filled.AutoAwesome),
    Timeline("tab_timeline", "Timeline", Icons.Filled.History),
    Cosmos("tab_cosmos", "Cosmos", Icons.Filled.Public),
    Awakening("tab_awakening", "Awakening", Icons.Filled.WbSunny),
    Guide("tab_guide", "Guide", Icons.Filled.Chat),
    More("tab_more", "More", Icons.Filled.MoreHoriz),
}

@Composable
fun RootTabScreen(tabNavigator: TabNavigator) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    LaunchedEffect(Unit) {
        tabNavigator.tabEvents.collect { tab ->
            navController.navigate(tab.route) {
                popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                launchSingleTop = true; restoreState = true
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
                                popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                launchSingleTop = true; restoreState = true
                            }
                        },
                        icon = { Icon(tab.icon, tab.label) },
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
        NavHost(navController, Tab.Home.route, Modifier.padding(innerPadding)) {
            composable(Tab.Home.route) { LandingScreen(onTabSelected = { index -> val tab = Tab.entries.getOrNull(index) ?: return@LandingScreen; navController.navigate(tab.route) { popUpTo(navController.graph.findStartDestination().id) { saveState = true }; launchSingleTop = true; restoreState = true } }) }
            composable(Tab.Timeline.route) { TimelineScreen() }
            composable(Tab.Cosmos.route) { CosmosScreen() }
            composable(Tab.Awakening.route) { AwakeningScreen() }
            composable(Tab.Guide.route) { ChronokeeperChatScreen() }
            composable(Tab.More.route) { MoreScreen() }
        }
    }
}
