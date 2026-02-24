package com.sunflow.reignited.aperture.core.flowstate

data class FlowSession(val id: String = java.util.UUID.randomUUID().toString(), val task: String, val durationMinutes: Int, val energyBefore: Int, val energyAfter: Int? = null, val completed: Boolean = false, val timestamp: Long = System.currentTimeMillis())
data class FlowStats(val totalSessions: Int = 0, val totalMinutes: Int = 0, val avgEnergy: Float = 0f, val longestStreak: Int = 0)

object FlowStateEngine {
    private val sessions = mutableListOf<FlowSession>()
    fun startSession(task: String, duration: Int, energy: Int): FlowSession { val s = FlowSession(task = task, durationMinutes = duration, energyBefore = energy); sessions.add(s); return s }
    fun completeSession(id: String, energyAfter: Int) { sessions.indexOfFirst { it.id == id }.takeIf { it >= 0 }?.let { sessions[it] = sessions[it].copy(completed = true, energyAfter = energyAfter) } }
    fun getStats(): FlowStats { val completed = sessions.filter { it.completed }; return FlowStats(completed.size, completed.sumOf { it.durationMinutes }, completed.mapNotNull { it.energyAfter }.average().toFloat(), 0) }
}
