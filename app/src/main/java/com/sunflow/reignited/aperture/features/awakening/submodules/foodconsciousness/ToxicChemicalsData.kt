package com.sunflow.reignited.aperture.features.awakening.submodules.foodconsciousness
data class ToxicChemical(val name: String, val found: String, val effect: String, val banned: String)
object ToxicChemicalsData {
    val chemicals = listOf(
        ToxicChemical("Sodium Fluoride", "Tap water, toothpaste", "Calcifies pineal gland, neurotoxin", "Banned in most of Europe"),
        ToxicChemical("Aspartame", "Diet sodas, sugar-free gum", "Excitotoxin, linked to neurological damage", "Restricted in some countries"),
        ToxicChemical("BHA/BHT", "Cereal, chips, butter", "Endocrine disruptor, possible carcinogen", "Banned in Japan, EU restricted"),
        ToxicChemical("rBGH/rBST", "Conventional dairy", "Growth hormone linked to cancer", "Banned in EU, Canada, Japan"),
        ToxicChemical("Glyphosate", "Most non-organic grains", "Disrupts gut microbiome, probable carcinogen", "Banned in many EU countries"),
        ToxicChemical("Titanium Dioxide", "Candy, toothpaste", "Nanoparticle that crosses blood-brain barrier", "Banned in EU as food additive")
    )
}