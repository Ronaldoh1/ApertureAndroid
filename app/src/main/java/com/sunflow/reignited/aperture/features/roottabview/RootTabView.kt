package com.sunflow.reignited.aperture.features.roottabview

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.ChatBubble
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.MoreHoriz
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material.icons.outlined.AutoStories
import androidx.compose.material.icons.outlined.ChatBubble
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.MoreHoriz
import androidx.compose.material.icons.outlined.Public
import androidx.compose.material.icons.outlined.WbSunny
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureTypography
import com.sunflow.reignited.aperture.features.landing.ui.LandingScreen

/**
 * Tab definition — mirrors iOS RootTabView tabs.
 * 7 tabs: Home (0), Timeline (1), Cosmos (2), Awakening (3), Library (4), Guide (5), More (6)
 */
data class ApertureTab(
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
)

val apertureTabs = listOf(
    ApertureTab("Home", Icons.Filled.WbSunny, Icons.Outlined.WbSunny),               // sparkles
    ApertureTab("Timeline", Icons.Filled.History, Icons.Outlined.History),              // clock.arrow.circlepath
    ApertureTab("Cosmos", Icons.Filled.Public, Icons.Outlined.Public),                  // globe.americas
    ApertureTab("Awakening", Icons.Filled.WbSunny, Icons.Outlined.WbSunny),            // sun.max
    ApertureTab("Library", Icons.Filled.AutoStories, Icons.Outlined.AutoStories),       // books.vertical
    ApertureTab("Guide", Icons.Filled.ChatBubble, Icons.Outlined.ChatBubble),           // bubble.left.and.text.bubble.right
    ApertureTab("More", Icons.Filled.MoreHoriz, Icons.Outlined.MoreHoriz),              // ellipsis.circle
)

/**
 * RootTabView — mirrors iOS RootTabView.swift.
 * Deep space tab bar with gold accent, 7 tabs.
 */
@Composable
fun RootTabView() {
    var selectedTab by rememberSaveable { mutableIntStateOf(0) }
    val gold = Color(0xFFFFD700)
    val deepSpace = Color(0xFF0A0A0F)

    Scaffold(
        containerColor = deepSpace,
        bottomBar = {
            NavigationBar(
                containerColor = deepSpace,
                tonalElevation = 0.dp,
            ) {
                apertureTabs.forEachIndexed { index, tab ->
                    val selected = selectedTab == index
                    NavigationBarItem(
                        selected = selected,
                        onClick = { selectedTab = index },
                        icon = {
                            Icon(
                                imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                contentDescription = tab.label,
                            )
                        },
                        label = {
                            Text(
                                text = tab.label,
                                fontSize = 10.sp,
                                fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Medium,
                            )
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = gold,
                            selectedTextColor = gold,
                            unselectedIconColor = Color.White.copy(alpha = 0.4f),
                            unselectedTextColor = Color.White.copy(alpha = 0.4f),
                            indicatorColor = gold.copy(alpha = 0.08f),
                        )
                    )
                }
            }
        }
    ) { padding ->
        // Tab content
        when (selectedTab) {
            0 -> LandingScreen(
                onTabSelected = { selectedTab = it },
                modifier = Modifier.padding(padding),
            )
            // 1 -> TimelineScreen(modifier = Modifier.padding(padding))
            // 2 -> CosmosScreen(modifier = Modifier.padding(padding))
            // 3 -> AwakeningScreen(modifier = Modifier.padding(padding))
            // 4 -> AlexandriaScreen(modifier = Modifier.padding(padding))
            // 5 -> ChronokeeperScreen(modifier = Modifier.padding(padding))
            // 6 -> MoreScreen(modifier = Modifier.padding(padding))
            else -> LandingScreen(
                onTabSelected = { selectedTab = it },
                modifier = Modifier.padding(padding),
            )
        }
    }
}
