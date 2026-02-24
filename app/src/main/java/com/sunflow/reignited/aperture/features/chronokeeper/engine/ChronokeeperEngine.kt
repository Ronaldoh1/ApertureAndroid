package com.sunflow.reignited.aperture.features.chronokeeper.engine

import com.sunflow.reignited.aperture.features.chronokeeper.entity.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/**
 * ChronokeeperEngine — mirrors iOS ChronokeeperEngine.swift.
 * Intelligence layer: scripted responses for free, Claude API for premium.
 */
class ChronokeeperEngine {

    private val _messages = MutableStateFlow<List<ChronokeeperMessage>>(emptyList())
    val messages: StateFlow<List<ChronokeeperMessage>> = _messages.asStateFlow()

    private val _chatState = MutableStateFlow(ChronokeeperChatState.IDLE)
    val chatState: StateFlow<ChronokeeperChatState> = _chatState.asStateFlow()

    private val _isReadingAloud = MutableStateFlow(false)
    val isReadingAloud: StateFlow<Boolean> = _isReadingAloud.asStateFlow()

    private val conversationHistory = mutableListOf<Pair<String, String>>() // role, content
    private val maxHistoryMessages = 20

    init {
        // Welcome message
        val welcome = ChronokeeperPersona.welcomeMessages.random()
        val msg = ChronokeeperMessage(
            role = MessageRole.ASSISTANT,
            content = welcome,
            actionButtons = ChronokeeperPersona.suggestedStarters.take(4),
        )
        _messages.value = listOf(msg)
    }

    suspend fun send(text: String, readAloud: Boolean = false) {
        val trimmed = text.trim()
        if (trimmed.isEmpty()) return

        // Add user message
        val userMsg = ChronokeeperMessage(role = MessageRole.USER, content = trimmed)
        _messages.update { it + userMsg }
        conversationHistory.add("user" to trimmed)

        _chatState.value = ChronokeeperChatState.THINKING

        // Try scripted response
        val scripted = findScriptedResponse(trimmed)
        if (scripted != null) {
            deliverResponse(scripted, readAloud)
            return
        }

        // Try continue journey
        if (trimmed.lowercase().let { it.contains("left off") || it.contains("continue") || it.contains("what's next") }) {
            deliverResponse("Let me check your progress, seeker... You haven't started any courses yet. I'd recommend beginning with Christ Consciousness — it lays the foundation for everything else in the Library. Want me to walk you through the first lesson?", readAloud)
            return
        }

        // Free tier fallback
        deliverResponse(buildFreeTierResponse(trimmed), readAloud)
    }

    private fun deliverResponse(text: String, readAloud: Boolean, courseCard: ChronokeeperCourseCard? = null) {
        val actions = suggestNextActions(text)
        val msg = ChronokeeperMessage(
            role = MessageRole.ASSISTANT,
            content = text,
            courseCard = courseCard,
            actionButtons = actions.ifEmpty { null },
        )
        _messages.update { it + msg }
        conversationHistory.add("assistant" to text)
        trimHistory()
        _chatState.value = if (readAloud) ChronokeeperChatState.SPEAKING else ChronokeeperChatState.IDLE
    }

    private fun findScriptedResponse(input: String): String? {
        val lower = input.lowercase()
        return ChronokeeperPersona.scriptedResponses.entries.firstOrNull { lower.contains(it.key) }?.value
    }

    private fun buildFreeTierResponse(input: String): String {
        val lower = input.lowercase()
        return when {
            lower.contains("course") || lower.contains("learn") || lower.contains("start") ->
                "Great question, seeker. If you're just beginning, I'd start with Christ Consciousness — it's the foundation. It reveals what Yeshua actually taught before the institutions rewrote it. From there, Cross Solar Portal shows you how every civilization encoded the same truth. Want me to open the first lesson?"
            lower.contains("timeline") || lower.contains("history") ->
                "The Timeline traces 5,000 years of institutional control — from the burning of Alexandria to the creation of the Federal Reserve. Every era reveals the same pattern: suppress knowledge, control the narrative, profit from ignorance. Shall I walk you through a specific era?"
            lower.contains("cosmos") || lower.contains("gnostic") || lower.contains("archon") ->
                "The Cosmos module maps the gnostic architecture of reality — the Pleroma, the Aeons, Sophia's fall, and the Archons who keep the divine spark trapped in matter. Think of it as the spiritual Matrix. Want to start with the Pleroma?"
            lower.contains("food") || lower.contains("chemical") || lower.contains("scan") ->
                "Your body is a temple, and they've been poisoning it. The Kill List tracks 8 chemicals hiding under dozens of aliases in your food. Use the Vibe Scanner to check any label. Want me to walk you through the worst offenders?"
            else ->
                "That's a deep question, seeker. The Library holds knowledge on this — let me point you in the right direction. Try exploring the Timeline for historical context, or the Cosmos for the spiritual framework. What aspect interests you most?"
        }
    }

    private fun suggestNextActions(responseText: String): List<ChronokeeperAction> {
        val actions = mutableListOf<ChronokeeperAction>()
        val lower = responseText.lowercase()
        if (lower.contains("course") || lower.contains("lesson")) {
            actions.add(ChronokeeperAction(label = "Start this course", icon = "play", type = ActionType.SendMessage("Yes, open the first lesson.")))
        }
        if (lower.contains("timeline")) {
            actions.add(ChronokeeperAction(label = "Open Timeline", icon = "history", type = ActionType.NavigateToTab(1)))
        }
        if (lower.contains("cosmos") || lower.contains("pleroma")) {
            actions.add(ChronokeeperAction(label = "Open Cosmos", icon = "globe", type = ActionType.NavigateToTab(2)))
        }
        if (actions.size < 2) {
            actions.add(ChronokeeperAction(label = "Tell me more", icon = "chat", type = ActionType.SendMessage("Tell me more about this.")))
        }
        return actions.take(3)
    }

    fun clearConversation() {
        conversationHistory.clear()
        val welcome = ChronokeeperPersona.welcomeMessages.random()
        _messages.value = listOf(
            ChronokeeperMessage(
                role = MessageRole.ASSISTANT,
                content = welcome,
                actionButtons = ChronokeeperPersona.suggestedStarters.take(4),
            )
        )
        _chatState.value = ChronokeeperChatState.IDLE
    }

    fun stopReading() {
        _isReadingAloud.value = false
        _chatState.value = ChronokeeperChatState.IDLE
    }

    private fun trimHistory() {
        if (conversationHistory.size > maxHistoryMessages) {
            val excess = conversationHistory.size - maxHistoryMessages
            repeat(excess) { conversationHistory.removeAt(0) }
        }
    }
}
