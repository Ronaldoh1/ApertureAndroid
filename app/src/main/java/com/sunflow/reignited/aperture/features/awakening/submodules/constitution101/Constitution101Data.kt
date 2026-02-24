package com.sunflow.reignited.aperture.features.awakening.submodules.constitution101
data class AmendmentInfo(val number: Int, val title: String, val text: String, val whatItMeans: String, val whyItMatters: String)
object Constitution101Data {
    val amendments = listOf(
        AmendmentInfo(1, "Freedom of Speech, Religion, Press", "Congress shall make no law...", "You can say what you think, worship how you want, and publish what you discover.", "Without this, awakening content would be illegal."),
        AmendmentInfo(2, "Right to Bear Arms", "A well regulated Militia...", "The people retain the right to defend themselves.", "An armed population is harder to tyrannize."),
        AmendmentInfo(4, "No Unreasonable Search", "The right of the people to be secure...", "Government needs a warrant based on probable cause.", "Mass surveillance violates this daily."),
        AmendmentInfo(5, "Due Process", "No person shall be deprived of life, liberty...", "You cannot be forced to incriminate yourself.", "The foundation of legal protection."),
        AmendmentInfo(10, "States\' Rights", "Powers not delegated to the United States...", "Federal government only has powers explicitly granted.", "Most federal overreach violates this amendment.")
    )
}