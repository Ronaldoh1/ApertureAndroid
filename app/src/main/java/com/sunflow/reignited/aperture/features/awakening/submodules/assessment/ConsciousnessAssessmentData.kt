package com.sunflow.reignited.aperture.features.awakening.submodules.assessment
data class AssessmentQuestion(val id: String, val text: String, val category: String, val options: List<String>)
data class AssessmentResult(val level: Int, val title: String, val description: String, val nextSteps: List<String>)
object ConsciousnessAssessmentData {
    val questions = listOf(
        AssessmentQuestion("q1", "When you watch the news, what do you notice first?", "awareness", listOf("The story", "The framing", "The narrative structure", "The intended emotional response")),
        AssessmentQuestion("q2", "How do you respond to beliefs that challenge your worldview?", "openness", listOf("Reject immediately", "Feel uncomfortable", "Consider briefly", "Explore deeply")),
        AssessmentQuestion("q3", "How often do you experience meaningful coincidences?", "synchronicity", listOf("Never", "Rarely", "Weekly", "Daily")),
        AssessmentQuestion("q4", "Can you feel the energy of a room when you walk in?", "sensitivity", listOf("No", "Sometimes", "Usually", "Always")),
        AssessmentQuestion("q5", "What is your relationship with mainstream institutions?", "sovereignty", listOf("Full trust", "Mostly trust", "Question often", "Research everything"))
    )
    val levels = listOf(
        AssessmentResult(1, "Sleeper", "You\'re beginning to stir. The matrix still feels comfortable.", listOf("Start with Pattern Recognition course", "Journal daily observations")),
        AssessmentResult(2, "Questioner", "You sense something is off. Good. That\'s the start.", listOf("Explore Sacred Etymology", "Try the Psyop Detection course")),
        AssessmentResult(3, "Seeker", "You\'re actively pulling back curtains. Keep going.", listOf("Deep dive into Consciousness PhD", "Explore GodMode")),
        AssessmentResult(4, "Awakened", "You see the code. Now help others see it too.", listOf("Become a guide in AwakeTogether", "Create your own content")),
        AssessmentResult(5, "Sovereign", "You\'ve transcended the game. You ARE the signal.", listOf("Mentor others", "Build new systems"))
    )
}