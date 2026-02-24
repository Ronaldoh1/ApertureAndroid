package com.sunflow.reignited.aperture.features.timeline.entity

/**
 * Esoteric Timeline Entries — mirrors iOS EsotericTimelineEntries.
 * Secret societies and hidden knowledge groups across history.
 */
object EsotericEntriesData {
    val entries: List<TimelineEra> = listOf(
        TimelineEra(year = 1119, yearDisplay = "1119 CE", title = "Knights Templar Founded",
            subtitle = "Warrior monks with a secret",
            description = "Nine knights take vows to protect pilgrims but spend 9 years excavating under Solomon\'s Temple. What they found changed European civilization. They became the first international bankers, built cathedrals encoded with sacred geometry, and amassed more wealth than most kingdoms.",
            icon = "\u2694\uFE0F", category = EraCategory.HIDDEN_HISTORY,
            dragonComment = "Nine men dig under a temple for a decade and emerge as the most powerful organization in Europe. Nobody asks what they found?"),
        TimelineEra(year = 1307, yearDisplay = "1307 CE", title = "Friday the 13th — Templar Arrest",
            subtitle = "The original Friday the 13th",
            description = "On Friday, October 13, 1307, King Philip IV of France ordered the simultaneous arrest of every Templar in France. This is why Friday the 13th is \'unlucky\'. Their entire naval fleet vanished from La Rochelle.",
            icon = "\u2694\uFE0F", category = EraCategory.HIDDEN_HISTORY,
            dragonComment = "They were too powerful. They knew too much. And their fleet simply... disappeared."),
        TimelineEra(year = 1614, yearDisplay = "1614 CE", title = "Rosicrucian Manifestos",
            subtitle = "The Invisible College speaks",
            description = "Three manifestos appear claiming an invisible brotherhood has secretly guided civilization for centuries. The Fama Fraternitatis describes Christian Rosenkreuz traveling to the East and returning with unified knowledge.",
            icon = "\uD83C\uDF39", category = EraCategory.HIDDEN_HISTORY,
            dragonComment = "They called themselves invisible for a reason. You only see what they want you to see."),
        TimelineEra(year = 1717, yearDisplay = "1717 CE", title = "Grand Lodge of England Founded",
            subtitle = "The original Masons go public",
            description = "Four lodges form the first Grand Lodge in London. Freemasonry goes from operative (actual builders) to speculative (philosophical). The American Founding Fathers were almost all Masons. Washington, Franklin, Hancock.",
            icon = "\uD83C\uDFDB\uFE0F", category = EraCategory.HIDDEN_HISTORY,
            dragonComment = "The symbols on the dollar bill aren\'t accidents. Every founder knew what they meant."),
        TimelineEra(year = 1776, yearDisplay = "1776 CE", title = "Bavarian Illuminati Founded",
            subtitle = "Enlightenment\'s secret weapon",
            description = "Adam Weishaupt founds the Order of the Illuminati to oppose superstition, religious influence over public life, and abuses of state power. The goal: infiltrate existing power structures to reform them from within.",
            icon = "\uD83D\uDC41\uFE0F", category = EraCategory.HIDDEN_HISTORY,
            dragonComment = "They lasted 9 years before being exposed. Or did they just go deeper?"),
        TimelineEra(year = 1513, yearDisplay = "1513 CE", title = "Piri Reis Map",
            subtitle = "A map that shouldn\'t exist",
            description = "Ottoman admiral Piri Reis creates a map showing the coast of Antarctica — without ice. Antarctica wasn\'t \'discovered\' until 1820, and the last time it was ice-free was over 6,000 years ago. He claims he used source maps from the Library of Alexandria.",
            icon = "\uD83D\uDDFA\uFE0F", category = EraCategory.HIDDEN_HISTORY,
            dragonComment = "A map of something \'undiscovered\' drawn from sources that were \'destroyed.\' Someone is lying about history."),
    )
}
