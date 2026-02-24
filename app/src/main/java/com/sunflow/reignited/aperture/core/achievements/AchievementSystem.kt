package com.sunflow.reignited.aperture.core.achievements
data class AchievementDefinition(val id: String, val title: String, val description: String, val emoji: String, val requirement: Int, val category: String)
object AchievementSystem {
    val definitions = listOf(
        AchievementDefinition("first_course", "First Step", "Complete your first course", "\uD83C\uDFAF", 1, "seeker"),
        AchievementDefinition("week_streak", "Week Warrior", "7-day streak", "\uD83D\uDD25", 7, "consistency"),
        AchievementDefinition("ten_courses", "Knowledge Seeker", "Complete 10 courses", "\uD83D\uDCDA", 10, "seeker"),
        AchievementDefinition("all_badges", "Badge Master", "Collect all sacred geometry badges", "\u2728", 10, "mastery"),
        AchievementDefinition("month_streak", "Consistent Soul", "30-day streak", "\uD83D\uDCAA", 30, "consistency"),
        AchievementDefinition("godmode", "God Mode Activated", "Unlock GodMode", "\u26A1", 1, "mastery")
    )
    fun check(id: String, currentValue: Int): Boolean = definitions.find { it.id == id }?.let { currentValue >= it.requirement } ?: false
}