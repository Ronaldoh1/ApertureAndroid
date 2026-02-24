package com.sunflow.reignited.aperture.features.quantumnourish.entity

data class NourishBadge(val id: String, val title: String, val emoji: String, val description: String, val earned: Boolean = false)
data class NourishChallenge(val id: String, val title: String, val days: Int, val description: String, val progress: Int = 0)

object NourishGamification {
    val badges = listOf(
        NourishBadge("first_scan", "First Scan", "\uD83D\uDD0D", "Scanned your first product"),
        NourishBadge("clean_week", "Clean Week", "\uD83C\uDF3F", "7 days of clean eating"),
        NourishBadge("water_warrior", "Water Warrior", "\uD83D\uDCA7", "Drank 8 glasses for 7 days"),
        NourishBadge("label_reader", "Label Reader", "\uD83D\uDCF1", "Scanned 50 products"),
        NourishBadge("vibe_master", "Vibe Master", "\u2728", "Average vibe score above 80 for a month")
    )
    val challenges = listOf(
        NourishChallenge("sugar_detox", "Sugar Detox", 7, "No processed sugar for 7 days"),
        NourishChallenge("whole_foods", "Whole Foods Only", 14, "Only eat whole, unprocessed foods"),
        NourishChallenge("hydration", "Hydration Challenge", 30, "8+ glasses of water daily")
    )
}
