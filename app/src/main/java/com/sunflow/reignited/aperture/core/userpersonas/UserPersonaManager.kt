package com.sunflow.reignited.aperture.core.userpersonas

enum class UserPersona(val title: String, val description: String, val emoji: String) {
    SEEKER("Seeker", "Just starting to question the narrative", "\uD83D\uDD0D"),
    QUESTIONER("Questioner", "Actively investigating hidden truths", "\u2753"),
    AWAKENED("Awakened", "Patterns are becoming clear", "\uD83D\uDC41\uFE0F"),
    SOVEREIGN("Sovereign", "Living from awakened awareness", "\u2600\uFE0F")
}

object UserPersonaManager {
    var currentPersona: UserPersona = UserPersona.SEEKER
    fun advance() { val next = UserPersona.entries.indexOf(currentPersona) + 1; if (next < UserPersona.entries.size) currentPersona = UserPersona.entries[next] }
}
