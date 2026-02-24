package com.sunflow.reignited.aperture.features.awakening.submodules.foodconsciousness
data class ToxicDrink(val name: String, val chemicals: String, val effect: String)
object ToxicDrinksData {
    val drinks = listOf(
        ToxicDrink("Energy Drinks", "Excessive caffeine, taurine, artificial colors", "Cardiovascular stress, anxiety, crashes"),
        ToxicDrink("Diet Soda", "Aspartame, phosphoric acid, caramel color", "Metabolic disruption, gut destruction"),
        ToxicDrink("Tap Water (unfiltered)", "Fluoride, chlorine, pharmaceutical residues", "Pineal calcification, hormonal disruption"),
        ToxicDrink("Commercial Juice", "High-fructose corn syrup, artificial flavors", "Sugar spike, nutrient-void calories")
    )
}