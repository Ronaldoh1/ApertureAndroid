package com.sunflow.reignited.aperture.core.deeplinks

object DeepLinkHandler {
    fun handleUri(uri: String): DeepLinkTarget? {
        return when {
            uri.contains("course/") -> DeepLinkTarget.Course(uri.substringAfter("course/"))
            uri.contains("timeline") -> DeepLinkTarget.Timeline
            uri.contains("cosmos") -> DeepLinkTarget.Cosmos
            uri.contains("godmode") -> DeepLinkTarget.GodMode
            else -> null
        }
    }
}
sealed class DeepLinkTarget { data class Course(val id: String) : DeepLinkTarget(); data object Timeline : DeepLinkTarget(); data object Cosmos : DeepLinkTarget(); data object GodMode : DeepLinkTarget() }
