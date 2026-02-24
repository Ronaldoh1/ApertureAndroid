package com.sunflow.reignited.aperture.features.awakening.viewmodel

import androidx.lifecycle.ViewModel
import com.sunflow.reignited.aperture.features.awakening.contract.AwakeningEvent
import com.sunflow.reignited.aperture.features.awakening.contract.AwakeningSheet
import com.sunflow.reignited.aperture.features.awakening.contract.AwakeningUiState
import com.sunflow.reignited.aperture.features.awakening.entity.*
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class AwakeningViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(AwakeningUiState())
    val uiState: StateFlow<AwakeningUiState> = _uiState.asStateFlow()

    fun onEvent(event: AwakeningEvent) {
        when (event) {
            is AwakeningEvent.ViewDidLoad -> { /* Load from storage in future */ }
            is AwakeningEvent.ToggleSheet -> toggleSheet(event.sheet)
            is AwakeningEvent.SaveCheckIn -> saveCheckIn(event)
            is AwakeningEvent.SaveDissonance -> saveDissonance(event)
            is AwakeningEvent.SaveAuditEntry -> saveAudit(event)
            is AwakeningEvent.SaveQuestionReflection -> saveReflection(event)
        }
    }

    private fun toggleSheet(sheet: AwakeningSheet) {
        _uiState.update {
            when (sheet) {
                AwakeningSheet.DAILY_CHECK_IN -> it.copy(showDailyCheckIn = !it.showDailyCheckIn)
                AwakeningSheet.DISSONANCE_LOG -> it.copy(showDissonanceLog = !it.showDissonanceLog)
                AwakeningSheet.REALITY_AUDIT -> it.copy(showRealityAudit = !it.showRealityAudit)
                AwakeningSheet.QUESTION_BANK -> it.copy(showQuestionBank = !it.showQuestionBank)
                AwakeningSheet.EMOTIONAL_PROCESSING -> it.copy(showEmotionalProcessing = !it.showEmotionalProcessing)
                AwakeningSheet.COURSE_HUB -> it.copy(showCourseHub = !it.showCourseHub)
            }
        }
    }

    private fun saveCheckIn(e: AwakeningEvent.SaveCheckIn) {
        val entry = DailyCheckIn(java.util.UUID.randomUUID().toString(), System.currentTimeMillis(), e.moment, e.intensity, e.category, e.insight)
        _uiState.update { it.copy(profile = it.profile.copy(checkIns = it.profile.checkIns + entry), showDailyCheckIn = false) }
        recalculateLevel()
    }

    private fun saveDissonance(e: AwakeningEvent.SaveDissonance) {
        val entry = CognitiveDissonanceEntry(java.util.UUID.randomUUID().toString(), System.currentTimeMillis(), e.trigger, e.taught, e.observed, e.intensity, e.domain)
        _uiState.update { it.copy(profile = it.profile.copy(dissonanceLog = it.profile.dissonanceLog + entry), showDissonanceLog = false) }
        recalculateLevel()
    }

    private fun saveAudit(e: AwakeningEvent.SaveAuditEntry) {
        val entry = RealityAuditEntry(java.util.UUID.randomUUID().toString(), e.domain, e.belief, e.status, e.origin)
        _uiState.update { it.copy(profile = it.profile.copy(auditEntries = it.profile.auditEntries + entry), showRealityAudit = false) }
        recalculateLevel()
    }

    private fun saveReflection(e: AwakeningEvent.SaveQuestionReflection) {
        _uiState.update { state ->
            val updated = state.profile.questionHistory.map { q -> if (q.id == e.questionId) q.copy(reflection = e.reflection) else q }
            state.copy(profile = state.profile.copy(questionHistory = updated))
        }
        recalculateLevel()
    }

    private fun recalculateLevel() {
        _uiState.update { state ->
            val score = state.profile.currentScore
            val newLevel = AwakeningLevel.entries.lastOrNull { score >= it.requiredScore } ?: AwakeningLevel.NPC
            state.copy(profile = state.profile.copy(currentLevel = newLevel))
        }
    }
}
