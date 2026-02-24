package com.sunflow.reignited.aperture.features.quantumnourish.entity

data class FoodItem(val name: String, val vibeScore: Int, val category: String, val warnings: List<String> = emptyList(), val benefits: List<String> = emptyList())
data class ScanResult(val barcode: String, val product: String, val score: Int, val ingredients: List<String>, val warnings: List<String>)
data class CleansingProtocol(val name: String, val duration: String, val description: String, val steps: List<String>)
data class FitnessRoutine(val name: String, val chakra: String, val exercises: List<String>, val duration: Int)

object VibeSpectrumDatabase {
    val highVibe = listOf(
        FoodItem("Raw Honey", 95, "Sweetener", benefits = listOf("Enzymes", "Antioxidants", "Antimicrobial")),
        FoodItem("Blueberries", 92, "Fruit", benefits = listOf("Anthocyanins", "Brain health", "Anti-inflammatory")),
        FoodItem("Turmeric", 90, "Spice", benefits = listOf("Curcumin", "Anti-inflammatory", "Neuroprotective")),
        FoodItem("Spirulina", 94, "Superfood", benefits = listOf("Complete protein", "B12", "Chlorophyll")),
        FoodItem("Spring Water", 98, "Water", benefits = listOf("Minerals", "Structured", "Alive"))
    )
    val lowVibe = listOf(
        FoodItem("High Fructose Corn Syrup", 5, "Sweetener", warnings = listOf("Liver damage", "Insulin resistance", "Addictive")),
        FoodItem("Artificial Colors", 3, "Additive", warnings = listOf("Neurotoxic", "Hyperactivity", "Carcinogenic")),
        FoodItem("MSG", 8, "Additive", warnings = listOf("Excitotoxin", "Headaches", "Neurodegenerative")),
        FoodItem("Aspartame", 2, "Sweetener", warnings = listOf("Neurotoxic", "Methanol conversion", "Seizure risk"))
    )
}
