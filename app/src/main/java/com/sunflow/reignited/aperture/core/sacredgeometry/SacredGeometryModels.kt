package com.sunflow.reignited.aperture.core.sacredgeometry

data class SacredBadge(val id: String, val name: String, val symbol: String, val description: String, val unlocked: Boolean = false, val dateEarned: Long? = null)
enum class SacredShape(val displayName: String, val emoji: String) {
    FLOWER_OF_LIFE("Flower of Life", "\uD83C\uDF38"),
    SEED_OF_LIFE("Seed of Life", "\uD83C\uDF31"),
    METATRONS_CUBE("Metatron's Cube", "\uD83D\uDD33"),
    SRI_YANTRA("Sri Yantra", "\uD83D\uDD3A"),
    VESICA_PISCIS("Vesica Piscis", "\u26C0"),
    TORUS("Torus", "\uD83C\uDF69"),
    FIBONACCI_SPIRAL("Fibonacci Spiral", "\uD83C\uDF00"),
    GOLDEN_RATIO("Golden Ratio", "\u03C6"),
    MERKABA("Merkaba", "\u2721\uFE0F"),
    PLATONIC_SOLIDS("Platonic Solids", "\u25C6")
}
