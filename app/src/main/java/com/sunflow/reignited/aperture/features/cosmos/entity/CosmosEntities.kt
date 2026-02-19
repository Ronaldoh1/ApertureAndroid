package com.sunflow.reignited.aperture.features.cosmos.entity

import androidx.compose.ui.graphics.Color

/**
 * Cosmos section — segmented control tabs matching iOS.
 * Spheres: Gnostic realm hierarchy (Hyle → Pleroma)
 * Traditions: Canonical vs Alternative perspectives
 * Entities: Individual cosmic beings
 */
enum class CosmosSegment(val label: String, val icon: String) {
    SPHERES("Spheres", "circle.hexagonpath"),
    TRADITIONS("Traditions", "text.book.closed"),
    ENTITIES("Entities", "sparkles"),
}

/**
 * Cosmic realm — one level of the Gnostic hierarchy.
 * Realms go from Hyle (bottom, matter) to Pleroma (top, fullness).
 */
data class CosmicRealm(
    val id: String,
    val order: Int,              // 0 = bottom (Hyle), higher = closer to Source
    val name: String,
    val greekName: String?,
    val subtitle: String,
    val description: String,
    val color: Color,
    val icon: String,
    val entities: List<CosmicEntity>,
    val significance: String,
)

/**
 * Entity within a realm — god, archon, aeon, institution, etc.
 */
data class CosmicEntity(
    val id: String,
    val name: String,
    val titles: List<String>,
    val description: String,
    val symbolism: String,
    val color: Color,
    val icon: String,
    val associatedWith: List<String>,
    val gnosticTeaching: String,
    val funFact: String? = null,
)

/**
 * Content item for Traditions and standalone Entities segments.
 */
data class CosmosItem(
    val id: String,
    val title: String,
    val subtitle: String,
    val description: String,
    val icon: String,
    val segment: CosmosSegment,
    val color: Long,
)
