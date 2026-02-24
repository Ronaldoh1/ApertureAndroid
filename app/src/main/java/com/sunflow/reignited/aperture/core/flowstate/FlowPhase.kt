package com.sunflow.reignited.aperture.core.flowstate
enum class FlowPhase(val label: String, val emoji: String, val durationMinutes: Int) {
    PREPARING("Preparing", "\uD83E\uDDE0", 5), ENTERING("Entering Flow", "\uD83C\uDF0A", 10),
    DEEP_WORK("Deep Flow", "\uD83D\uDD25", 45), REST("Integration", "\uD83C\uDF3F", 10),
    COMPLETE("Complete", "\u2705", 0)
}