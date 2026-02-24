package com.sunflow.reignited.aperture.features.cosmos.entity

data class DBZLevel(val name: String, val gnosticEquivalent: String, val dbzParallel: String, val description: String, val emoji: String)

/**
 * DBZ Divine Hierarchy — mirrors iOS DBZDivineHierarchyEntity.
 * Dragon Ball Z cosmic hierarchy mapped to Gnostic cosmology.
 */
object DBZDivineHierarchyData {
    val levels = listOf(
        DBZLevel("Zeno (Omni-King)", "The Monad / The Source", "Can erase entire universes with a thought",
            "The unknowable Source that contains everything. Beyond comprehension. Even the angels of destruction bow to it.", "\uD83D\uDC51"),
        DBZLevel("Grand Priest", "Barbelo / First Emanation", "Strongest fighter below Zeno",
            "The first emanation from the Source. The primal feminine/masculine principle from which all other divine beings flow.", "\u2728"),
        DBZLevel("Beerus", "Archon of Saturn / Yaldabaoth", "God of Destruction for Universe 7",
            "The ruler who maintains the material world through cycles of creation and destruction. Thinks he\'s the highest authority.", "\uD83D\uDC3E"),
        DBZLevel("Whis", "Sophia / Divine Wisdom", "Angel attendant and teacher to Beerus",
            "The wisdom figure who guides the destructive force. More powerful than the destroyer but serves rather than rules.", "\uD83D\uDC7C"),
        DBZLevel("Shin (Supreme Kai)", "Christ/Logos Aeon", "Creator deity for Universe 7",
            "The creator figure who works within the system but is far below the true Source. A lesser creator.", "\uD83D\uDD2E"),
        DBZLevel("Dai Kaiō (Grand Kai)", "Higher Aeon", "Oversees the four directional Kais",
            "Higher-order divine being in the celestial bureaucracy. Part of the system of cosmic governance.", "\uD83C\uDF1F"),
        DBZLevel("King Kai (North Kai)", "Planetary Archon", "Goku\'s first divine teacher",
            "Rules over a quarter of the living universe. The first \'gate\' a warrior must pass through to ascend higher.", "\uD83D\uDC7D"),
        DBZLevel("King Enma (Yama)", "Archon of Judgment", "Judges all dead souls",
            "The judge at the boundary between life and death. Every ascending soul must pass his judgment. Gnosis provides the passwords.", "\u2696\uFE0F"),
        DBZLevel("Kami / Dende", "Earth\'s Archon", "Guardian of Earth",
            "The planetary spirit. Relatively benevolent but limited in scope. Can only see and influence one world.", "\uD83C\uDF0D"),
    )
}
