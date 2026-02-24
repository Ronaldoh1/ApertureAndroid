package com.sunflow.reignited.aperture.features.chronokeeper.entity

import java.util.UUID

/**
 * Chat message — mirrors iOS ChronokeeperMessage.
 */
data class ChronokeeperMessage(
    val id: String = UUID.randomUUID().toString(),
    val role: MessageRole,
    val content: String,
    val timestamp: Long = System.currentTimeMillis(),
    val isStreaming: Boolean = false,
    val courseCard: ChronokeeperCourseCard? = null,
    val actionButtons: List<ChronokeeperAction>? = null,
)

enum class MessageRole { USER, ASSISTANT, SYSTEM }

/**
 * Course card embedded in chat — mirrors iOS ChronokeeperCourseCard.
 */
data class ChronokeeperCourseCard(
    val id: String,
    val title: String,
    val subtitle: String,
    val icon: String,
    val colorHex: String,
    val progress: Double = 0.0,
    val moduleCount: Int = 0,
    val lessonCount: Int = 0,
)

/**
 * Action buttons in chat — mirrors iOS ChronokeeperAction.
 */
data class ChronokeeperAction(
    val id: String = UUID.randomUUID().toString(),
    val label: String,
    val icon: String,
    val type: ActionType,
)

sealed class ActionType {
    data class SendMessage(val text: String) : ActionType()
    data object ContinueJourney : ActionType()
    data class NavigateToTab(val tabIndex: Int) : ActionType()
    data class OpenCourse(val courseId: String) : ActionType()
}

enum class ChronokeeperChatState { IDLE, THINKING, STREAMING, SPEAKING }
