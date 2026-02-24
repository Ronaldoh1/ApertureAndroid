package com.sunflow.reignited.aperture.core.streaks

object StreakTracker {
    var currentStreak: Int = 0
    var longestStreak: Int = 0
    var lastCheckIn: Long = 0L
    fun checkIn() { val now = System.currentTimeMillis(); val dayMs = 86400000L; if (now - lastCheckIn < dayMs * 2) currentStreak++ else currentStreak = 1; if (currentStreak > longestStreak) longestStreak = currentStreak; lastCheckIn = now }
}
