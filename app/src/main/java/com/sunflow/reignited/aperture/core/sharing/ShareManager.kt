package com.sunflow.reignited.aperture.core.sharing

object ShareManager {
    fun shareText(text: String): String = text
    fun shareCourseLink(courseId: String): String = "https://sunflow.app/course/$courseId"
    fun shareInsight(title: String, body: String): String = "$title\n\n$body\n\n— via SunFlow: Reignited"
}
