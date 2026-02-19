package com.sunflow.reignited.aperture.navigation

import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Shared tab navigation — allows any module to switch tabs.
 * Landing cards use this to navigate: "Explore" → Cosmos, etc.
 * Mirrors iOS's programmatic tab switching via TabView(selection:).
 */
@Singleton
class TabNavigator @Inject constructor() {

    private val _tabEvents = MutableSharedFlow<Tab>(extraBufferCapacity = 1)
    val tabEvents: SharedFlow<Tab> = _tabEvents.asSharedFlow()

    fun navigateToTab(tab: Tab) {
        _tabEvents.tryEmit(tab)
    }

    /** Map route strings from LandingCard → Tab. */
    fun routeToTab(route: String?): Tab? = when (route) {
        "cosmos", "tab_cosmos" -> Tab.Cosmos
        "timeline", "tab_timeline" -> Tab.Timeline
        "alexandria", "tab_alexandria" -> Tab.Alexandria
        "more", "tab_more" -> Tab.More
        "home", "tab_home" -> Tab.Home
        else -> null
    }
}
