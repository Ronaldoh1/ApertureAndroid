package com.sunflow.reignited.aperture.core.achievements
object AchievementTriggers {
    fun onCourseComplete(courseId: String) { AchievementsManager.updateProgress("first_course", 1f); AchievementsManager.updateProgress("ten_courses", 0.1f) }
    fun onStreakDay(day: Int) { if (day >= 7) AchievementsManager.unlock("week_streak"); if (day >= 30) AchievementsManager.unlock("month_streak") }
    fun onBadgeEarned() { AchievementsManager.updateProgress("all_badges", 0.1f) }
    fun onGodModeUnlock() { AchievementsManager.unlock("godmode") }
}