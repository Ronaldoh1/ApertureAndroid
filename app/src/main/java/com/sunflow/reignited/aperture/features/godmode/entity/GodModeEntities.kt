package com.sunflow.reignited.aperture.features.godmode.entity

import java.util.UUID
import java.util.Date

data class RealityShift(
    val id: String = UUID.randomUUID().toString(),
    var desire: String = "",
    var scene: String = "",
    var feelingState: String = "",
    var completedNights: Int = 0,
    var targetNights: Int = 14,
    var status: ShiftStatus = ShiftStatus.PLANTING,
    var notes: String = ""
) {
    enum class ShiftStatus(val label: String) {
        PLANTING("Planting"), EMBODYING("Embodying"), MANIFESTING("Manifesting"), REALIZED("Realized"), REVISED("Revised")
    }
    val progress: Float get() = completedNights.toFloat() / targetNights.coerceAtLeast(1)
}

data class SATSSession(val id: String = UUID.randomUUID().toString(), val scene: String = "", val feeling: String = "", val duration: Int = 7, val completed: Boolean = false)
data class ThreeSixNineSession(val id: String = UUID.randomUUID().toString(), val intention: String = "", val phase: String = "3 - Planting", val reps: Int = 0)
data class RevisionEntry(val id: String = UUID.randomUUID().toString(), val originalEvent: String = "", val revisedEvent: String = "", val feeling: String = "")
data class MentalDietEntry(val id: String = UUID.randomUUID().toString(), val negativeThought: String = "", val flippedThought: String = "")
data class SynchronicityEntry(val id: String = UUID.randomUUID().toString(), val description: String = "", val category: String = "Other")
