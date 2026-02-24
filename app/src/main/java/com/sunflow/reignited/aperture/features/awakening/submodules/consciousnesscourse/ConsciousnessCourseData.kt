package com.sunflow.reignited.aperture.features.awakening.submodules.consciousnesscourse
data class ConsciousnessLesson(val id: String, val title: String, val content: String, val keyInsight: String)
data class ConsciousnessModule(val title: String, val lessons: List<ConsciousnessLesson>)
object ConsciousnessCourseData {
    val modules = listOf(
        ConsciousnessModule("What Is Consciousness?", listOf(
            ConsciousnessLesson("c1", "The Hard Problem", "David Chalmers posed the question: why is there subjective experience at all?", "Science can describe correlates of consciousness but cannot explain WHY there is experience."),
            ConsciousnessLesson("c2", "Qualia", "The redness of red, the painfulness of pain — these cannot be reduced to information processing.", "Your inner experience is irreducible."),
            ConsciousnessLesson("c3", "The Binding Problem", "How does the brain create unified experience from distributed neural activity?", "Unity of consciousness remains unexplained by materialism.")
        )),
        ConsciousnessModule("Beyond the Brain", listOf(
            ConsciousnessLesson("c4", "Near-Death Experiences", "Verified perception during clinical death challenges the brain-generates-consciousness model.", "Consciousness may not depend on the brain."),
            ConsciousnessLesson("c5", "Psi Research", "Dean Radin\'s meta-analyses show statistically significant anomalous cognition.", "The evidence exists. The paradigm refuses to update."),
            ConsciousnessLesson("c6", "Panpsychism", "Consciousness may be a fundamental feature of reality, like mass or charge.", "What if everything is conscious to some degree?")
        ))
    )
}