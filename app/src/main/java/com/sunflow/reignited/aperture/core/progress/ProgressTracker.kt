package com.sunflow.reignited.aperture.core.progress

data class JourneyProgress(val coursesCompleted: Int = 0, val totalCourses: Int = 63, val currentPhase: String = "Seeker", val streakDays: Int = 0, val badgesEarned: Int = 0, val totalXP: Int = 0)
data class CourseProgress(val courseId: String, val lessonsCompleted: Int = 0, val totalLessons: Int = 1, val quizScore: Int? = null, val completed: Boolean = false)

object ProgressTracker {
    private val courseProgress = mutableMapOf<String, CourseProgress>()
    var journey = JourneyProgress()
    fun completeCourse(id: String) { courseProgress[id] = (courseProgress[id] ?: CourseProgress(id)).copy(completed = true); journey = journey.copy(coursesCompleted = courseProgress.count { it.value.completed }) }
    fun getCourseProgress(id: String): CourseProgress = courseProgress[id] ?: CourseProgress(id)
}
