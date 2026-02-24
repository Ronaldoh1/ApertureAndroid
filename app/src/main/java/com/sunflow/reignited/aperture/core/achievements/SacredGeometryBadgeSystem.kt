package com.sunflow.reignited.aperture.core.achievements
data class GeometryBadge(val id: String, val shape: String, val name: String, val requirement: String, val earned: Boolean = false)
object SacredGeometryBadgeSystem {
    val badges = listOf(
        GeometryBadge("flower", "FlowerOfLife", "Flower of Life", "Complete 5 courses"),
        GeometryBadge("seed", "SeedOfLife", "Seed of Life", "7-day streak"),
        GeometryBadge("vesica", "VesicaPiscis", "Vesica Piscis", "Earn first achievement"),
        GeometryBadge("merkaba", "StarTetrahedron", "Merkaba", "Complete all consciousness courses"),
        GeometryBadge("torus", "TorusField", "Torus Field", "30-day streak"),
        GeometryBadge("ouroboros", "Ouroboros", "Ouroboros", "Complete the full journey")
    )
}