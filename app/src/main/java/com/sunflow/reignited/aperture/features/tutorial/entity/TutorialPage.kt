package com.sunflow.reignited.aperture.features.tutorial.entity

/**
 * Tutorial page model — mirrors iOS TutorialPage + TutorialPageModel.
 */
data class TutorialPage(
    val title: String,
    val subtitle: String,
    val iconName: String,
)

/** Default tutorial pages matching iOS TutorialPresenter.pages */
val DefaultTutorialPages = listOf(
    TutorialPage(
        title = "Welcome to Aperture",
        subtitle = "A cosmic space to build clarity, habits, and momentum.",
        iconName = "sparkles"
    ),
    TutorialPage(
        title = "Sacred Geometry",
        subtitle = "Patterns that calm the mind and train attention.",
        iconName = "grid_3x3"
    ),
    TutorialPage(
        title = "Track your path",
        subtitle = "Log small wins and watch patterns become progress.",
        iconName = "trending_up"
    ),
    TutorialPage(
        title = "Stay consistent",
        subtitle = "Micro actions, repeated, become your new operating system.",
        iconName = "local_fire_department"
    ),
    TutorialPage(
        title = "Ready to begin?",
        subtitle = "Continue to create your account and enter the app.",
        iconName = "arrow_circle_right"
    ),
)
