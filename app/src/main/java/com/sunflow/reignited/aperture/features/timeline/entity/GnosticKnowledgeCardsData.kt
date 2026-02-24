package com.sunflow.reignited.aperture.features.timeline.entity

import java.util.UUID

data class GnosticSection(val id: String = UUID.randomUUID().toString(), val title: String, val content: String)
data class GnosticCard(val title: String, val subtitle: String, val emoji: String, val sections: List<GnosticSection>, val id: String = UUID.randomUUID().toString())

/**
 * Gnostic Knowledge Cards — mirrors iOS GnosticKnowledgeCards.
 * Deep-dive cards on Gnostic concepts.
 */
object GnosticKnowledgeCardsData {
    val cards = listOf(
        GnosticCard("Who Were the Gnostics?", "The Keepers of Direct Knowledge", "\uD83D\uDD25", listOf(
            GnosticSection(title = "What is Gnosis?", content = "Gnosis (Greek: \u03B3\u03BD\u1FF6\u03C3\u03B9\u03C2) means direct, experiential KNOWLEDGE — not belief, not faith, not hearsay. The Gnostics claimed you could KNOW God directly, without priests, without institutions."),
            GnosticSection(title = "Why Were They Dangerous?", content = "If every person can access divine truth directly, you don\'t need a church. You don\'t need a priest. You don\'t need to tithe. The entire power structure of organized religion collapses."),
            GnosticSection(title = "The Spark Within", content = "Gnostics taught that every human contains a divine spark — a fragment of the true God trapped in matter. Your mission: REMEMBER what you are. Wake up. Escape the matrix of material illusion."),
            GnosticSection(title = "The Nag Hammadi Library", content = "In 1945, an Egyptian farmer found 13 leather-bound codices buried in a jar near Nag Hammadi. These contained gospels the Church had tried to destroy — the Gospel of Thomas, Gospel of Philip, and more."),
            GnosticSection(title = "Key Gnostic Texts", content = "The Gospel of Thomas (114 sayings of Jesus, no narrative), The Apocryphon of John (the secret teaching), Pistis Sophia (Wisdom\'s journey), The Gospel of Truth (Valentinus\' masterwork)."),
        )),
        GnosticCard("The Demiurge", "The False God of the Material World", "\uD83D\uDC41\uFE0F", listOf(
            GnosticSection(title = "The Shocking Claim", content = "The Gnostics\' most radical teaching: the God of the Old Testament is NOT the supreme God. He is the Demiurge (Greek: craftsman) — a lesser being who CREATED the material world but is NOT the source of all existence."),
            GnosticSection(title = "Yaldabaoth", content = "The Demiurge\'s secret name is Yaldabaoth — \'child of chaos.\' He declared \'I am God and there is no other\' (Isaiah 45:5) because he genuinely didn\'t know there was a higher God above him. Ignorance, not evil."),
            GnosticSection(title = "The Archons", content = "Below the Demiurge are the ARCHONS (rulers) — entities that maintain the structure of material reality and keep divine sparks trapped in cycles of ignorance."),
            GnosticSection(title = "The Matrix Connection", content = "The Gnostic worldview IS the Matrix. Material reality = the Matrix. The Demiurge = the Architect. Archons = Agents. Gnosis = the red pill. The Wachowskis read these texts."),
            GnosticSection(title = "Modern Implications", content = "If the god of institutions is the Demiurge, then every institution built in his name — churches, governments, banks — serves the WRONG master. This is why they burned the books."),
        )),
        GnosticCard("Sophia", "Divine Wisdom & The Fallen Light", "\u2728", listOf(
            GnosticSection(title = "The Divine Feminine", content = "Sophia (Wisdom) is the feminine aspect of God. In Gnostic mythology, she attempted creation without her consort, producing the flawed Demiurge. Her \'fall\' into matter is the reason divine sparks are trapped here."),
            GnosticSection(title = "Sophia\'s Redemption", content = "Sophia\'s journey is YOUR journey. She fell into ignorance, recognized her error, repented, and was restored. Every human soul follows the same arc: fall, awakening, return."),
            GnosticSection(title = "Where Sophia Hides", content = "Philo-SOPHIA (love of wisdom). SOFIA the city. Hagia SOPHIA the cathedral. They kept her name everywhere but erased her meaning. She\'s hiding in plain sight."),
        )),
        GnosticCard("The Archons", "Rulers of the Material Prison", "\uD83D\uDC79", listOf(
            GnosticSection(title = "Seven Chief Archons", content = "Classical Gnostic texts describe seven chief Archons, associated with the seven classical planets. To ascend after death, the soul must pass through each sphere, answering to each Archon. Gnosis provides the \'passwords.\'"),
            GnosticSection(title = "Archontic Influence", content = "Archons feed on human emotion — especially fear, anger, and suffering. They engineer conflict, maintain division, and prevent humans from discovering their divine nature."),
            GnosticSection(title = "Modern Archons", content = "Replace \'Archons\' with \'institutions\' and the framework still works. Systems that feed on human suffering, maintain ignorance, and punish those who question. The language is mythological; the pattern is real."),
        )),
        GnosticCard("Enemies of the Gnostics", "Who Destroyed Direct Knowledge?", "\u2694\uFE0F", listOf(
            GnosticSection(title = "Irenaeus of Lyon (180 CE)", content = "Wrote \'Against Heresies\' — the playbook for suppressing Gnostic teachings. He didn\'t just argue theology; he created a framework for persecution that lasted 1,800 years."),
            GnosticSection(title = "Emperor Constantine (325 CE)", content = "At Nicaea, he didn\'t choose Christianity because it was true — he chose it because it was USEFUL. A religion with hierarchy, obedience, and central authority = perfect for empire."),
            GnosticSection(title = "Emperor Theodosius (380 CE)", content = "Made Christianity the ONLY legal religion. Not content with promotion — he mandated it. All other paths: criminal. This is when the killing started in earnest."),
        )),
    )
}
