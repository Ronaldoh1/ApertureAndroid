package com.sunflow.reignited.aperture.features.timeline.entity

/**
 * Divine Feminine Timeline Entries — mirrors iOS DivineFeminineTimelineEntries.
 * Tracks the systematic suppression of the feminine divine across history.
 */
object DivineFeminineData {
    val entries: List<TimelineEra> = listOf(
        TimelineEra(year = 160, yearDisplay = "160 CE", title = "Valentinus: The Real Trinity Taught in Rome",
            subtitle = "The largest Christian school honors Barbelo",
            description = "Valentinus taught in Rome that the true divine Trinity included a FEMININE principle — Barbelo, the divine feminine. His school was the largest Christian school in Rome. Not fringe. Mainstream.",
            icon = "\u2600\uFE0F", category = EraCategory.GNOSTIC,
            dragonComment = "The largest Christian school in Rome taught the divine feminine. They erased this."),
        TimelineEra(year = 180, yearDisplay = "180 CE", title = "Against Heresies: Barbelo Called a Phantasy",
            subtitle = "The book that weaponized suppression",
            description = "Irenaeus writes Against Heresies, specifically targeting Barbelo and the feminine divine. He doesn\'t just disagree — he creates the framework for violent suppression of all competing views.",
            icon = "\u2600\uFE0F", category = EraCategory.ROMAN,
            dragonComment = "He didn\'t win the argument. He won the war."),
        TimelineEra(year = 367, yearDisplay = "367 CE", title = "Burn or Bury — Monks Choose to Bury",
            subtitle = "The act of resistance that saved Nag Hammadi",
            description = "When Athanasius ordered all non-canonical books destroyed, monks at Nag Hammadi chose to BURY them instead. They sealed gospels about Sophia, Barbelo, and Mary Magdalene in a clay jar.",
            icon = "\u2600\uFE0F", category = EraCategory.ROMAN,
            dragonComment = "Someone risked death to save these words. That tells you everything about their value."),
        TimelineEra(year = 415, yearDisplay = "415 CE", title = "Hypatia: Murdered for Holding Knowledge While Female",
            subtitle = "The enforcement mechanism made visible",
            description = "Hypatia of Alexandria — mathematician, astronomer, philosopher — was stripped naked and flayed alive by a Christian mob. Her crime: being a woman who held knowledge and taught it publicly.",
            icon = "\u2600\uFE0F", category = EraCategory.ROMAN,
            dragonComment = "They didn\'t just kill her. They made her an example. Don\'t be a woman with knowledge."),
        TimelineEra(year = 591, yearDisplay = "591 CE", title = "Pope Gregory Creates Mary the Prostitute",
            subtitle = "The fabrication that lasted 1,378 years",
            description = "Pope Gregory I conflates Mary Magdalene with the unnamed sinful woman in Luke 7. With one sermon, he transforms Yeshua\'s closest disciple into a prostitute. This lie lasted until 1969.",
            icon = "\u2600\uFE0F", category = EraCategory.RELIGIOUS_SUPPRESSION,
            dragonComment = "She was his partner in teaching. They made her a whore. 1,378 years of slander."),
        TimelineEra(year = 1209, yearDisplay = "1209 CE", title = "Albigensian Crusade: Kill Them All",
            subtitle = "The only crusade launched against fellow Christians",
            description = "The Cathars honored the feminine divine and rejected papal authority. The Pope launched a crusade against them. At Béziers, the papal legate said: \'Kill them all. God will know his own.\' 20,000 slaughtered.",
            icon = "\u2600\uFE0F", category = EraCategory.RELIGIOUS_SUPPRESSION,
            dragonComment = "They murdered 20,000 Christians because those Christians honored the divine feminine."),
    )
}
