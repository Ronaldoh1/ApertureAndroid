package com.sunflow.reignited.aperture.features.cosmos.entity

data class KingdomModule(val title: String, val subtitle: String, val emoji: String, val description: String, val practices: List<String>)

/**
 * Kingdom Within — mirrors iOS KingdomWithinEntity.
 * The inner journey teachings.
 */
object KingdomWithinData {
    val modules = listOf(
        KingdomModule("The Divine Spark", "You Are Not Your Body", "\u2728",
            "Every human contains a fragment of divine light — a spark from the Pleroma trapped in matter. Your first task: remember what you are.",
            listOf("Sit in darkness and feel the light within", "Observe thoughts without identifying with them", "Practice the \'I AM\' meditation")),
        KingdomModule("The Inner Temple", "Your Body is Sacred Architecture", "\uD83C\uDFDB\uFE0F",
            "The body contains 33 vertebrae (the 33 degrees of masonry). The pineal gland sits where the pharaoh\'s crown chakra was depicted. Your spine is Jacob\'s Ladder.",
            listOf("Spinal breathing meditation", "Crown chakra activation", "Third eye decalcification practices")),
        KingdomModule("Christ Consciousness", "The Kingdom Within", "\u2600\uFE0F",
            "Luke 17:21 — \'The Kingdom of God is within you.\' This isn\'t metaphor. Christ consciousness is a STATE, not a person. It\'s the recognition of your divine nature.",
            listOf("Heart-centered meditation", "Forgiveness practice", "Unity consciousness exercises")),
        KingdomModule("Sophia\'s Return", "Integrating Divine Feminine", "\uD83C\uDF19",
            "Sophia fell into matter and awaits redemption. Her journey mirrors yours. Integrating the feminine divine means reuniting wisdom with knowledge, intuition with logic.",
            listOf("Moon gazing meditation", "Journaling with Sophia", "Sacred feminine invocation")),
        KingdomModule("The Ascent", "Passing Through the Spheres", "\uD83D\uDE80",
            "Gnostic texts describe the soul ascending through the seven planetary spheres after death. But why wait? The inner ascent can begin NOW through gnosis.",
            listOf("Sphere meditation (7 chakras = 7 spheres)", "Archon password practice", "Light body activation")),
    )

    // ── Properties referenced by CosmosScreen ──
    val revelation: String = "The Kingdom of God is not a place you go when you die. It's a state of consciousness you can access RIGHT NOW. Every mystery tradition teaches this. Luke 17:21 — 'The Kingdom of God is WITHIN you.'"

    val parallels: List<Pair<String, String>> = listOf(
        "33 Vertebrae" to "Your spine has 33 vertebrae. Freemasonry has 33 degrees. Jesus lived 33 years. The spine is Jacob's Ladder.",
        "Pineal Gland" to "The 'third eye' sits at the geometric center of the brain. Every ancient culture depicted it. The pharaoh's uraeus. The Hindu tilak. The Eye of Horus.",
        "Seven Chakras = Seven Spheres" to "The Gnostic seven planetary spheres map to the Hindu chakra system. Same map, different language.",
    )

    val luciferDecoded: CosmicEntity = CosmicEntity(
        name = "Lucifer — The Light-Bringer",
        description = "'Lucifer' is Latin for LIGHT-BRINGER. The term originally referred to Venus, the morning star. Isaiah 14:12 was about a Babylonian king, not a fallen angel. The Church needed a villain — so they took the name of LIGHT itself and made it evil.",
        emoji = "\u2B50",
        isDemonized = true,
        trueNature = "The Light-Bringer. Venus. The Morning Star that heralds the dawn.",
    )

    val satanDecoded: CosmicEntity = CosmicEntity(
        name = "Satan — The Adversary",
        description = "In Hebrew, 'Satan' (שָׂטָן) literally means 'adversary' or 'accuser'. In the Book of Job, Satan isn't God's enemy — he's God's PROSECUTING ATTORNEY. He works FOR the heavenly court. The arch-nemesis narrative was a LATER invention to control through fear.",
        emoji = "\u2696\uFE0F",
        isDemonized = true,
        trueNature = "A role in the heavenly court, not a cosmic being. The original 'devil's advocate'.",
    )
}
