package com.sunflow.reignited.aperture.core.ice
data class EmergencyContact(val name: String, val phone: String, val relationship: String)
object ICEEmergencyManager { var contacts = mutableListOf<EmergencyContact>(); var medicalNotes: String = "" }