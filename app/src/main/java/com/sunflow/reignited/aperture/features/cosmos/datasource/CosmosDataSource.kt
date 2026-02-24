package com.sunflow.reignited.aperture.features.cosmos.datasource

import androidx.compose.ui.graphics.Color
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors
import com.sunflow.reignited.aperture.features.cosmos.entity.CosmicEntity
import com.sunflow.reignited.aperture.features.cosmos.entity.CosmicRealm
import com.sunflow.reignited.aperture.features.cosmos.entity.CosmosItem
import com.sunflow.reignited.aperture.features.cosmos.entity.CosmosSegment
import javax.inject.Inject
import javax.inject.Singleton

interface CosmosDataSource {
    fun getRealms(): List<CosmicRealm>
    fun getTraditions(): List<CosmosItem>
    fun getStandaloneEntities(): List<CosmosItem>
}

@Singleton
class LocalCosmosDataSource @Inject constructor() : CosmosDataSource {

    override fun getRealms(): List<CosmicRealm> = listOf(
        // ── LEVEL 0: HYLE (MATTER) ─────────────────────────
        CosmicRealm(
            id = "realm_hyle", order = 0,
            name = "Hyle", greekName = "ὕλη (Matter)",
            subtitle = "The Material World",
            description = "The physical realm of matter where divine sparks are trapped in flesh. This is not your home — it's the prison you forgot you're in.",
            color = Color(0xFF665B4D), icon = "🌍",
            significance = "This is where you currently are. The material world is designed to make you forget.",
            entities = listOf(
                CosmicEntity("e_humanity", "Humanity", listOf("The Sleepers", "Divine Sparks in Flesh"),
                    "Most humans live unaware of their divine origin. Trapped in cycles of work, consumption, and distraction.",
                    "The pearl in mud. The gold buried in earth.", ApertureColors.Cyan, "👤",
                    listOf("Divine Spark", "Sophia's Light"), "You are not a body with a soul. You are a soul temporarily wearing a body.",
                    "The term 'pneumatic' comes from 'pneuma' (breath/spirit)."),
                CosmicEntity("e_institutions", "Institutions", listOf("Earthly Powers", "Control Systems"),
                    "Governments, religions, media, education — the structures that maintain the material illusion.",
                    "The walls of the prison. The script of the simulation.", Color(0xFFEF5350), "🏛️",
                    listOf("Archonic Influence", "Demiurgic Design"), "Institutions are reflections of the Archons — they maintain order through control, not truth."),
            ),
        ),
        // ── LEVEL 1: SPHERE OF THE MOON ────────────────────
        CosmicRealm(
            id = "realm_moon", order = 1,
            name = "Sphere of the Moon", greekName = "Σελήνη (Selene)",
            subtitle = "First Gate of Ascent",
            description = "The realm of illusion, reflection, and the unconscious mind. The moon doesn't shine its own light — it only reflects.",
            color = Color(0xFFB3BFD1), icon = "🌙",
            significance = "First barrier to break. Your beliefs about reality are reflections, not truths.",
            entities = listOf(
                CosmicEntity("e_moon_archon", "First Archon", listOf("Keeper of Illusions", "Lord of Reflection"),
                    "Rules over illusion and the subconscious. Keeps souls trapped in reflected light rather than true light.",
                    "The mirror that shows you everything except your true self.", Color(0xFFB3BFD1), "🌙",
                    listOf("Illusion", "Subconscious"), "To pass the Moon gate: realize that everything you were taught to believe was designed to keep you here."),
            ),
        ),
        // ── LEVEL 2: SPHERE OF THE SUN ─────────────────────
        CosmicRealm(
            id = "realm_sun", order = 2,
            name = "Sphere of the Sun", greekName = "Ἥλιος (Helios)",
            subtitle = "The Solar Gate",
            description = "The realm of ego consciousness and rational mind. The sun illuminates but can also blind.",
            color = Color(0xFFFFD700), icon = "☀️",
            significance = "Where intellect meets spirit. Your mind is a tool, not your identity.",
            entities = listOf(
                CosmicEntity("e_ra", "Ra / Helios", listOf("The Sun God", "Lord of Light"),
                    "Solar deity across traditions. Represents conscious awareness — the light of reason that can illuminate or blind.",
                    "The eye that sees all but cannot see itself.", Color(0xFFFFD700), "☀️",
                    listOf("Consciousness", "Apollo", "Sol Invictus"), "Solar awareness is necessary but insufficient. You need both light and the ability to see in darkness.",
                    "Nearly every ancient culture independently developed sun worship — convergent spiritual evolution."),
                CosmicEntity("e_apollo", "Apollo", listOf("God of Light & Truth", "The Rational Divine"),
                    "Greek god of light, music, and prophecy. Represents the highest expression of rational consciousness.",
                    "The lyre — harmony through understanding.", Color(0xFFFFD700), "🎵",
                    listOf("Ra", "Helios", "Truth"), "Apollo shows that truth and beauty are the same thing viewed from different angles."),
            ),
        ),
        // ── LEVEL 3: SPHERE OF THE STARS ───────────────────
        CosmicRealm(
            id = "realm_stars", order = 3,
            name = "Sphere of the Stars", greekName = "Ἀπλανής (Fixed Stars)",
            subtitle = "The Cosmic Teachers",
            description = "The realm of the great teachers and messengers who descended to help humanity remember.",
            color = Color(0xFF9C27B0), icon = "⭐",
            significance = "The teachers came down so you could go up. Their message: you are divine.",
            entities = listOf(
                CosmicEntity("e_jesus", "Jesus / Yeshua", listOf("The Christ", "Logos Incarnate"),
                    "Not the Demiurge's son — a messenger from the true Father, sent to awaken the sleeping sparks.",
                    "The cross — descent into matter to liberate spirit.", Color(0xFFFFD700), "✝️",
                    listOf("Logos", "Sophia", "Pleroma"), "'The Kingdom of God is within you' (Luke 17:21) — the most Gnostic verse in the canonical Bible.",
                    "The Gospel of Thomas, excluded from the Bible, contains sayings scholars believe are as old as the canonical Gospels."),
                CosmicEntity("e_buddha", "Siddhartha Gautama", listOf("The Buddha", "The Awakened One"),
                    "Achieved liberation from the cycle of suffering. Taught that attachment to the material world is the source of all pain.",
                    "The lotus — rising from mud to bloom in light.", Color(0xFF4CAF50), "☸️",
                    listOf("Enlightenment", "Nirvana"), "'The mind is everything. What you think, you become.' Direct parallel to Gnostic gnosis.",
                    "Buddha and Jesus lived ~500 years apart but taught remarkably similar core messages."),
                CosmicEntity("e_magdalene", "Mary Magdalene", listOf("Apostle to the Apostles", "Companion of Christ"),
                    "The most important disciple, deliberately diminished by the Church. She understood the teachings that Peter never grasped.",
                    "The sacred feminine — wisdom that institutions tried to erase.", Color(0xFFE91E63), "🌹",
                    listOf("Sophia", "Jesus", "Feminine Divine"), "The Gospel of Mary reveals teachings Jesus gave to her alone — teachings about the ascent of the soul past the Archons."),
            ),
        ),
        // ── LEVEL 4: PLEROMA ───────────────────────────────
        CosmicRealm(
            id = "realm_pleroma", order = 4,
            name = "Pleroma", greekName = "Πλήρωμα (Fullness)",
            subtitle = "The Divine Fullness",
            description = "The realm of the Aeons — divine emanations of the true God. This is where you came from before the fall.",
            color = ApertureColors.Cyan, icon = "💎",
            significance = "Your true home. The Pleroma is not far away — it's the reality underneath the illusion.",
            entities = listOf(
                CosmicEntity("e_sophia", "Sophia", listOf("Divine Wisdom", "The Fallen Aeon"),
                    "Her passion to know the Father created the Demiurge and the material world. She planted the divine spark in humanity as an act of love.",
                    "The dove — wisdom descending into matter.", Color(0xFF2196F3), "🕊️",
                    listOf("Wisdom", "Achamoth", "Holy Spirit"), "Sophia is why you're here AND why you can leave. She fell so you could rise.",
                    "In Hebrew, 'Chokmah' (wisdom) is feminine. The Church systematically erased the feminine divine."),
                CosmicEntity("e_logos", "Logos", listOf("The Word", "Divine Reason"),
                    "The ordering principle of reality. In the beginning was the Logos — not a person, but the fundamental pattern of truth.",
                    "The code underlying the simulation.", ApertureColors.Cyan, "🔤",
                    listOf("Christ", "Truth", "Sophia"), "'In the beginning was the Word' (John 1:1) — John was writing Gnostic cosmology in plain sight."),
                CosmicEntity("e_barbelo", "Barbelo", listOf("First Thought", "The Mother-Father"),
                    "The first emanation of the Monad. Barbelo is both the thought of God and the mother of all Aeons.",
                    "The first mirror — God seeing itself.", Color(0xFF9C27B0), "✨",
                    listOf("Monad", "First Thought"), "Barbelo represents the moment consciousness becomes self-aware — the universe waking up to itself."),
            ),
        ),
        // ── LEVEL 5: MONAD ─────────────────────────────────
        CosmicRealm(
            id = "realm_monad", order = 5,
            name = "Monad", greekName = "Μονάς (The One)",
            subtitle = "The Source of All",
            description = "The ineffable, unknowable source from which everything emanates. Not a god — the ground of all being.",
            color = Color.White, icon = "🔆",
            significance = "You cannot think your way here. The Monad is experienced, not understood.",
            entities = listOf(
                CosmicEntity("e_monad", "The One", listOf("The Invisible Spirit", "The Unknown Father"),
                    "Beyond all description. The Monad is not a being — it is Being itself. Everything that exists is an emanation of this source.",
                    "Not a symbol — all symbols point here.", Color.White, "∞",
                    listOf("All"), "The Monad does not create. It emanates. Like the sun doesn't choose to shine — light is its nature.",
                    "Every mystical tradition converges on the same ineffable source: Ein Sof, Brahman, Tao, The One."),
            ),
        ),
    )

    override fun getTraditions(): List<CosmosItem> = listOf(
        CosmosItem("t_canon", "Canonical vs. Alternative", "Hidden Texts",
            "Many texts were excluded from the Bible at Nicaea (325 AD). Who decided which books were 'divine'?",
            "📚", CosmosSegment.TRADITIONS, 0xFFFF9800),
        CosmosItem("t_hell", "Hell, Fear & Control", "Manufactured Terror",
            "The modern concept of hell evolved over centuries. It's a control mechanism, not original teaching.",
            "🔥", CosmosSegment.TRADITIONS, 0xFFEF5350),
        CosmosItem("t_antichrist", "Antichrist Narratives", "Political Weapon",
            "The Antichrist concept has been weaponized against enemies throughout history.",
            "👹", CosmosSegment.TRADITIONS, 0xFF9C27B0),
        CosmosItem("t_revelation", "Revelation Decoded", "Political Allegory",
            "Revelation was a coded critique of Rome, not a prediction of the future. Know the context.",
            "📖", CosmosSegment.TRADITIONS, 0xFF3F51B5),
        CosmosItem("t_salvation", "Salvation Reframed", "Beyond Faith Alone",
            "Gnostic salvation is through knowledge (gnosis), not mere belief. Wake up, don't just believe.",
            "💡", CosmosSegment.TRADITIONS, 0xFF4CAF50),
    )

    override fun getStandaloneEntities(): List<CosmosItem> = listOf(
        CosmosItem("se_yaldabaoth", "Yaldabaoth", "The Demiurge",
            "The blind god who created the material world, thinking himself supreme. 'I am God and there is no other.'",
            "🦁", CosmosSegment.ENTITIES, 0xFFEF5350),
        CosmosItem("se_sophia", "Sophia", "Divine Wisdom",
            "The fallen Aeon whose passion created the world. She planted the divine spark in humanity.",
            "🕊️", CosmosSegment.ENTITIES, 0xFF2196F3),
        CosmosItem("se_christ", "The Christ", "The Redeemer",
            "Sent from the Pleroma to awaken the sleeping sparks. Not the Demiurge's son, but from the true Father.",
            "✝️", CosmosSegment.ENTITIES, 0xFFFFD700),
        CosmosItem("se_lilith", "Lilith", "First Woman",
            "Adam's first wife who refused submission. Demonized by patriarchy, she represents feminine power.",
            "🌙", CosmosSegment.ENTITIES, 0xFF9C27B0),
        CosmosItem("se_samael", "Samael", "Blind God",
            "Another name for the Demiurge. 'Blind god' because he cannot see the true light above.",
            "☠️", CosmosSegment.ENTITIES, 0xFF37474F),
        CosmosItem("se_metatron", "Metatron", "Scribe of God",
            "The transformed Enoch, highest of angels. Keeper of celestial secrets.",
            "📜", CosmosSegment.ENTITIES, 0xFF00BCD4),
    )
}
