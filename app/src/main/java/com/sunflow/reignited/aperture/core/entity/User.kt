package com.sunflow.reignited.aperture.core.entity

import kotlinx.serialization.Serializable

/**
 * User model — mirrors iOS User struct.
 */
@Serializable
data class User(
    val id: String,
    val email: String,
    val displayName: String? = null,
    val profileImageURL: String? = null,
    val createdAt: Long = System.currentTimeMillis(),
    val lastLoginAt: Long = System.currentTimeMillis(),

    // Progress tracking
    val totalMinutesConsumed: Int = 0,
    val currentStreak: Int = 0,
    val longestStreak: Int = 0,
    val savedContentIds: List<String> = emptyList(),
    val completedModules: List<String> = emptyList(),

    // Preferences
    val preferredLanguage: String = "en",
    val notificationsEnabled: Boolean = true,
    val darkModeEnabled: Boolean = true,
)
