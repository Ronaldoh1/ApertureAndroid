package com.sunflow.reignited.aperture.core.badges.entity

import androidx.compose.ui.graphics.Color
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors

/**
 * Sacred Geometry shapes earned by completing courses/modules.
 * Each shape has a gnostic meaning and complexity level.
 * Replaces the old dragon companion system.
 */
enum class SacredGeometryShape(
    val displayName: String,
    val icon: String,
    val complexity: Int,
    val gnosticMeaning: String,
    val color: Color,
) {
    VESICA_PISCIS(
        "Vesica Piscis", "◉", 1,
        "The womb of creation. Where two circles intersect, new reality is born.",
        ApertureColors.Cyan,
    ),
    SEED_OF_LIFE(
        "Seed of Life", "❂", 1,
        "The seven days of creation encoded in geometry.",
        ApertureColors.Blue,
    ),
    FLOWER_OF_LIFE(
        "Flower of Life", "✿", 3,
        "The blueprint of the universe. All forms emerge from this pattern.",
        ApertureColors.Gold,
    ),
    HEXAGRAM(
        "Hexagram", "✡", 2,
        "As above, so below. The union of masculine and feminine.",
        ApertureColors.Violet,
    ),
    METATRONS_CUBE(
        "Metatron's Cube", "⬡", 5,
        "The throne of God. Contains all Platonic solids.",
        ApertureColors.Cyan,
    ),
    INFINITY_LOOP(
        "Infinity Loop", "∞", 1,
        "The eternal return. No beginning, no end.",
        ApertureColors.Gold,
    ),
    TETRAHEDRON(
        "Tetrahedron", "△", 2,
        "Fire element. Divine masculine energy and willpower.",
        ApertureColors.Red,
    ),
    HEXAHEDRON(
        "Hexahedron", "⬜", 2,
        "Earth element. Stability and foundation.",
        ApertureColors.Orange,
    ),
    OCTAHEDRON(
        "Octahedron", "◇", 3,
        "Air element. Bridge between physical and spiritual.",
        ApertureColors.Blue,
    ),
    ICOSAHEDRON(
        "Icosahedron", "⬠", 4,
        "Water element. Emotional fluidity and flow state.",
        ApertureColors.Cyan,
    ),
    DODECAHEDRON(
        "Dodecahedron", "⬟", 4,
        "Ether/Spirit element. The universe container.",
        ApertureColors.Violet,
    ),
    TORUS(
        "Torus", "◎", 3,
        "The shape of the universe. Energy flows in and transforms.",
        ApertureColors.Gold,
    ),
    GOLDEN_SPIRAL(
        "Golden Spiral", "🌀", 4,
        "The fingerprint of God. Pattern of natural growth.",
        ApertureColors.Gold,
    ),
    TREE_OF_LIFE(
        "Tree of Life", "🌳", 5,
        "The map of consciousness. Ten spheres, 22 paths.",
        ApertureColors.Cyan,
    ),
    SRI_YANTRA(
        "Sri Yantra", "🔺", 6,
        "The supreme yantra. The cosmos in geometry.",
        ApertureColors.Violet,
    ),
    MERKABA_FIELD(
        "Merkaba Field", "✦", 5,
        "The light body vehicle. Dimensional travel activated.",
        ApertureColors.Cyan,
    ),
    COSMIC_EGG(
        "Cosmic Egg", "🥚", 7,
        "The primordial form. All potential before manifestation.",
        ApertureColors.Gold,
    ),
    YANTRA_64(
        "64 Tetrahedron", "❖", 7,
        "The structure of the vacuum. Unified field geometry.",
        ApertureColors.Violet,
    ),
    PLATONIC_SOLIDS(
        "Platonic Solids", "⬡", 6,
        "The five perfect forms. Building blocks of reality.",
        ApertureColors.Cyan,
    ),
}

/**
 * A badge earned by the user.
 */
data class SacredBadge(
    val id: String,
    val shape: SacredGeometryShape,
    val moduleId: String,
    val moduleTitle: String,
    val earnedDate: Long = System.currentTimeMillis(),
    val customLineColorHex: String? = null,
    val customBackgroundColorHex: String? = null,
    val customGlowColorHex: String? = null,
)

/**
 * Module-to-geometry mapping.
 * Every user earns the SAME shape for the same module — no shape repeats.
 */
object ModuleBadgeMapping {

    private val mapping = mapOf(
        // Timeline eras
        "timeline_complete" to SacredGeometryShape.GOLDEN_SPIRAL,
        // Cosmos realms
        "cosmos_complete" to SacredGeometryShape.METATRONS_CUBE,
        // Alexandria traditions
        "alexandria_nag_hammadi" to SacredGeometryShape.FLOWER_OF_LIFE,
        "alexandria_hermetic" to SacredGeometryShape.HEXAGRAM,
        "alexandria_valentinian" to SacredGeometryShape.VESICA_PISCIS,
        "alexandria_enochian" to SacredGeometryShape.OCTAHEDRON,
        "alexandria_sumerian" to SacredGeometryShape.ICOSAHEDRON,
        "alexandria_mandaean" to SacredGeometryShape.SEED_OF_LIFE,
        "alexandria_preserved" to SacredGeometryShape.TETRAHEDRON,
        // Forbidden Gospels
        "forbidden_thomas" to SacredGeometryShape.SRI_YANTRA,
        "forbidden_mary" to SacredGeometryShape.TREE_OF_LIFE,
        "forbidden_philip" to SacredGeometryShape.TORUS,
        "forbidden_judas" to SacredGeometryShape.MERKABA_FIELD,
        // Awakening (future)
        "awakening_complete" to SacredGeometryShape.COSMIC_EGG,
        // God Mode (future)
        "godmode_complete" to SacredGeometryShape.YANTRA_64,
    )

    fun shapeFor(moduleId: String): SacredGeometryShape {
        return mapping[moduleId] ?: run {
            // Deterministic fallback from module ID hash
            val hash = kotlin.math.abs(moduleId.hashCode())
            SacredGeometryShape.entries[hash % SacredGeometryShape.entries.size]
        }
    }
}
