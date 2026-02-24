package com.sunflow.reignited.aperture.features.awakening.submodules.immigrationlaw
data class LegalRight(val title: String, val description: String, val legalBasis: String)
data class VisaCategory(val code: String, val name: String, val description: String, val duration: String)
object ImmigrationLawData {
    val rights = listOf(
        LegalRight("Right to Remain Silent", "You do not have to answer questions about your immigration status", "5th Amendment"),
        LegalRight("Right to an Attorney", "You can request a lawyer before answering questions", "6th Amendment"),
        LegalRight("Right to Refuse Entry", "ICE cannot enter your home without a judicial warrant", "4th Amendment"),
        LegalRight("Right to a Hearing", "You have the right to appear before an immigration judge", "INA Section 240")
    )
    val visas = listOf(
        VisaCategory("H-1B", "Specialty Occupation", "For workers in specialized fields", "3 years, extendable to 6"),
        VisaCategory("F-1", "Student", "For academic studies at US institutions", "Duration of studies"),
        VisaCategory("K-1", "Fianc\u00E9(e)", "For foreign fianc\u00E9(e)s of US citizens", "90 days to marry"),
        VisaCategory("TPS", "Temporary Protected Status", "For nationals of designated countries", "Varies by designation")
    )
}