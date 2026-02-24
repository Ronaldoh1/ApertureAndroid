package com.sunflow.reignited.aperture.core.achievements

data class Achievement(val id: String, val title: String, val emoji: String, val description: String, val unlocked: Boolean = false, val progress: Float = 0f)
data class AchievementCategory(val name: String, val achievements: List<Achievement>)

object AchievementsManager {
    private val _achievements = mutableListOf<Achievement>()
    val achievements: List<Achievement> get() = _achievements
    
    fun unlock(id: String) { _achievements.indexOfFirst { it.id == id }.takeIf { it >= 0 }?.let { _achievements[it] = _achievements[it].copy(unlocked = true) } }
    fun updateProgress(id: String, progress: Float) { _achievements.indexOfFirst { it.id == id }.takeIf { it >= 0 }?.let { _achievements[it] = _achievements[it].copy(progress = progress) } }

    val categories = listOf(
        AchievementCategory("Seeker", listOf(
            Achievement("first_course", "First Step", "\uD83C\uDFAF", "Complete your first course"),
            Achievement("week_streak", "Week Warrior", "\uD83D\uDD25", "7-day streak"),
            Achievement("ten_courses", "Knowledge Seeker", "\uD83D\uDCDA", "Complete 10 courses")
        )),
        AchievementCategory("Awakened", listOf(
            Achievement("all_badges", "Badge Master", "\u2728", "Collect all sacred geometry badges"),
            Achievement("month_streak", "Consistent Soul", "\uD83D\uDCAA", "30-day streak"),
            Achievement("godmode", "God Mode Activated", "\u26A1", "Access God Mode")
        ))
    )
}
