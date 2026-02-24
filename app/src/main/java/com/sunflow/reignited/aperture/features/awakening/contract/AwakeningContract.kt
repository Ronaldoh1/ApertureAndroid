package com.sunflow.reignited.aperture.features.awakening.contract

import com.sunflow.reignited.aperture.features.awakening.entity.*

data class AwakeningUiState(
    val profile: AwakeningProfile = AwakeningProfile(),
    val showDailyCheckIn: Boolean = false,
    val showDissonanceLog: Boolean = false,
    val showRealityAudit: Boolean = false,
    val showQuestionBank: Boolean = false,
    val showEmotionalProcessing: Boolean = false,
    val showCourseHub: Boolean = false,
    val isLoading: Boolean = false,
)

sealed interface AwakeningEvent {
    data object ViewDidLoad : AwakeningEvent
    data class ToggleSheet(val sheet: AwakeningSheet) : AwakeningEvent
    data class SaveCheckIn(val moment: String, val intensity: Int, val category: UnconsciousnessCategory, val insight: String?) : AwakeningEvent
    data class SaveDissonance(val trigger: String, val taught: String, val observed: String, val intensity: Int, val domain: DissonanceDomain) : AwakeningEvent
    data class SaveAuditEntry(val domain: AuditDomain, val belief: String, val status: BeliefStatus, val origin: String?) : AwakeningEvent
    data class SaveQuestionReflection(val questionId: String, val reflection: String) : AwakeningEvent
}

enum class AwakeningSheet { DAILY_CHECK_IN, DISSONANCE_LOG, REALITY_AUDIT, QUESTION_BANK, EMOTIONAL_PROCESSING, COURSE_HUB }
