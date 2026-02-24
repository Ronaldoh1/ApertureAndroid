package com.sunflow.reignited.aperture.core.flowstate
import kotlinx.coroutines.flow.MutableStateFlow; import kotlinx.coroutines.flow.StateFlow
object FlowOrchestrator {
    private val _phase = MutableStateFlow(FlowPhase.PREPARING)
    val phase: StateFlow<FlowPhase> = _phase
    private val _elapsed = MutableStateFlow(0)
    val elapsed: StateFlow<Int> = _elapsed
    fun startSession() { _phase.value = FlowPhase.ENTERING }
    fun advancePhase() { val next = FlowPhase.entries.indexOf(_phase.value) + 1; if (next < FlowPhase.entries.size) _phase.value = FlowPhase.entries[next] }
    fun completeSession() { _phase.value = FlowPhase.COMPLETE }
    fun reset() { _phase.value = FlowPhase.PREPARING; _elapsed.value = 0 }
}