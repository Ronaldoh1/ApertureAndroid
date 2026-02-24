package com.sunflow.reignited.aperture.features.awakening.submodules.arsenal
object AwakeningArsenalService {
    private val completedMethods = mutableSetOf<String>()
    fun markComplete(methodId: String) { completedMethods.add(methodId) }
    fun isComplete(methodId: String): Boolean = methodId in completedMethods
    fun getProgress(tradition: String): Float {
        val methods = AwakeningArsenalData.traditions.find { it.name == tradition }?.methods ?: return 0f
        if (methods.isEmpty()) return 0f
        return completedMethods.count { m -> methods.any { it.id == m } }.toFloat() / methods.size
    }
}