package com.sunflow.reignited.aperture.features.awakening.submodules.foodconsciousness
data class FastFoodExpose(val chain: String, val item: String, val reality: String)
object FastFoodData {
    val exposes = listOf(
        FastFoodExpose("McDonald\'s", "Chicken McNuggets", "Contains TBHQ, dimethylpolysiloxane (silicone), and 40+ ingredients"),
        FastFoodExpose("Subway", "\'Fresh\' Bread", "Contained azodicarbonamide (yoga mat chemical) until public outcry"),
        FastFoodExpose("Starbucks", "Frappuccinos", "Up to 75g sugar per drink — 3x daily recommended limit"),
        FastFoodExpose("General", "Seed Oils", "Soybean, canola, corn oil — inflammatory, oxidize easily, in everything")
    )
}