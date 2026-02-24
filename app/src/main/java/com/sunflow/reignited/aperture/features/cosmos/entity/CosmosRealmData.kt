package com.sunflow.reignited.aperture.features.cosmos.entity

import androidx.compose.ui.graphics.Color
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors

/**
 * Complete Gnostic Cosmology — mirrors iOS CosmosEntity.swift.
 * 11 realms, 27 entities, Demonized ones, Biblical Lies.
 */
object CosmosRealmData {

    val realms: List<CosmicRealm> = listOf(
        CosmicRealm(name = "Hylic World", order = 1, subtitle = "The Material World", emoji = "\uD83C\uDF0D",
            description = "The physical realm of matter where divine sparks are trapped in flesh. This is not your home - it\'s the prison you forgot you\'re in.",
            color = Color(0xFF7F8C8D), entities = listOf(
                CosmicEntity(name = "Humanity", description = "Most humans live unaware of their divine origin. Trapped in cycles of work, consumption, and distraction, they\'ve forgotten the light within.", emoji = "\uD83D\uDC64"),
            )),
        CosmicRealm(name = "Lunar Sphere", order = 2, subtitle = "First Gate of Ascent", emoji = "\uD83C\uDF19",
            description = "The moon doesn\'t shine its own light - it only reflects the sun. A perfect metaphor for this realm of borrowed truth.",
            color = Color(0xFFBDC3C7), entities = listOf(
                CosmicEntity(name = "First Archon", description = "This Archon rules over illusion and the subconscious. It governs dreams, emotions, and the tidal pulls of the psyche.", emoji = "\uD83C\uDF19"),
            )),
        CosmicRealm(name = "Mercury Sphere", order = 3, subtitle = "The Realm of Communication & Deception", emoji = "\u2638\uFE0F",
            description = "Mercury rules communication, commerce, and deception. This Archon governs the manipulation of truth through words.",
            color = Color(0xFF8E44AD), entities = listOf(
                CosmicEntity(name = "Archon of Mercury", description = "This Archon\'s power lies in the manipulation of language and meaning. It rules over contracts, commerce, and the subtle lies that bind souls.", emoji = "\u2638\uFE0F"),
            )),
        CosmicRealm(name = "Venus Sphere", order = 4, subtitle = "The Realm of Desire & Attachment", emoji = "\uD83D\uDC9B",
            description = "Venus governs desire, attraction, beauty, and attachment. This Archon doesn\'t just rule lust — it rules ALL attachment to the material world.",
            color = Color(0xFFE91E63), entities = listOf(
                CosmicEntity(name = "Archon of Venus", description = "This Archon uses beauty and desire to anchor souls to matter. Not through ugliness — through making the cage so attractive you don\'t want to leave.", emoji = "\uD83D\uDC9B"),
            )),
        CosmicRealm(name = "Solar Sphere", order = 5, subtitle = "The Central Sphere - True & False Light", emoji = "\u2600\uFE0F",
            description = "The material sun is not the TRUE sun. It\'s a copy, a reflection of the divine light above.",
            color = Color(0xFFFFD700), entities = listOf(
                CosmicEntity(name = "Archon of the Sun", description = "This Archon presents itself as the ultimate light while actually being a dim reflection of the true light from the Pleroma.", emoji = "\u2600\uFE0F"),
                CosmicEntity(name = "The Sun Gods", description = "Every culture worshipped the Sun — not because they were primitive, but because they UNDERSTOOD. The physical sun is a symbol of the divine light within all consciousness.", emoji = "\u2600\uFE0F"),
            )),
        CosmicRealm(name = "Mars Sphere", order = 6, subtitle = "The Realm of Wrath & Division", emoji = "\u2694\uFE0F",
            description = "Mars rules war, anger, division, and conflict. Every war, every \'us vs them,\' every rage-inducing headline — all fuel for this sphere.",
            color = Color(0xFFE74C3C), entities = listOf(
                CosmicEntity(name = "Archon of Mars", description = "This Archon\'s power grows through division. It matters not which side you\'re on — only that you\'re fighting.", emoji = "\u2694\uFE0F"),
            )),
        CosmicRealm(name = "Jupiter Sphere", order = 7, subtitle = "The Realm of False Authority", emoji = "\uD83C\uDFDB\uFE0F",
            description = "Jupiter rules kingship, authority, law, and religion. This Archon is the power behind every institution that claims divine right to rule.",
            color = Color(0xFF3498DB), entities = listOf(
                CosmicEntity(name = "Archon of Jupiter", description = "This Archon establishes hierarchies and convinces sparks that they need external authority. Churches, governments, corporations — all echo this Archon\'s principle.", emoji = "\uD83C\uDFDB\uFE0F"),
            )),
        CosmicRealm(name = "Saturn Sphere", order = 8, subtitle = "Outermost Boundary - Yaldabaoth\'s Throne", emoji = "\uD83D\uDD2E",
            description = "Saturn marks the boundary of the material cosmos — the outermost limit of the Demiurge\'s creation. Beyond this sphere lies freedom.",
            color = Color(0xFF2C3E50), entities = listOf(
                CosmicEntity(name = "Yaldabaoth", description = "The creator of the material world. Born from Sophia\'s mistake, he declared: \'I am God and there is no other.\' This is the confession of ignorance, not power.", emoji = "\uD83D\uDC41\uFE0F"),
                CosmicEntity(name = "Saturn/Kronos", description = "Saturn represents time, which is the ultimate prison of the material world. Everything in matter is subject to entropy, aging, and death.", emoji = "\u23F0"),
            )),
        CosmicRealm(name = "Ogdoad", order = 9, subtitle = "Above the Seven - Sophia\'s Realm", emoji = "\u2728",
            description = "The eighth sphere, above the seven planetary Archons. This is where Sophia currently dwells after her fall.",
            color = Color(0xFF9B59B6), entities = listOf(
                CosmicEntity(name = "Sophia", description = "She wanted to know the unknowable Father without her partner, and in her solitary reaching, she accidentally produced Yaldabaoth. The whole material universe is the result of Sophia\'s cosmic \'oops.\'", emoji = "\u2728"),
                CosmicEntity(name = "Sophia\'s Story", description = "Sophia, the youngest Aeon, got curious. She tried to understand the Father alone, without her partner. In Gnostic cosmology, creation requires pairs. She went solo, and instead of divine understanding, she produced a formless, ignorant thing — the Demiurge.", emoji = "\uD83D\uDCDC"),
            )),
        CosmicRealm(name = "Aeons", order = 10, subtitle = "Divine Emanations from the Source", emoji = "\uD83C\uDF1F",
            description = "Divine beings that emanate from the Source in pairs (syzygies). Like white light splitting into colors.",
            color = Color(0xFF1ABC9C), entities = listOf(
                CosmicEntity(name = "The Syzygies", description = "Aeons exist in male-female pairs. Each pair represents a complete aspect of divine nature: Depth/Silence, Mind/Truth, Word/Life, Human/Church.", emoji = "\u262F\uFE0F"),
                CosmicEntity(name = "Christ/Logos", description = "In Gnostic thought, Christ is an Aeon sent from the Pleroma to awaken the divine sparks trapped in matter. He didn\'t come to die for sins — he came to TEACH.", emoji = "\u2728"),
            )),
        CosmicRealm(name = "The Pleroma", order = 11, subtitle = "The Realm of Divine Fullness", emoji = "\u2600\uFE0F",
            description = "The realm of absolute divine fullness — everything that exists in perfection. This is where you came from. This is where you\'re going. This is what you ARE when you remember.",
            color = Color(0xFFFFD700), entities = listOf(
                CosmicEntity(name = "Barbelo", description = "The first emanation from the Source — the primal divine feminine. She is the \'thought\' of the unknowable Father, the first self-reflection. All Aeons flow from her.", emoji = "\uD83C\uDF1F"),
                CosmicEntity(name = "The Monad", description = "The ultimate Source — that which cannot be named, described, or known directly. It is beyond existence and non-existence. Even calling it \'God\' limits it.", emoji = "\u2600\uFE0F"),
            )),
    )

    // ── The Demonized Ones ──
    val demonizedOnes: List<CosmicEntity> = listOf(
        CosmicEntity(name = "Lucifer", titles = listOf("Light-Bringer", "Morning Star", "Venus"), isDemonized = true,
            description = "\'Lucifer\' is Latin for \'LIGHT-BRINGER.\' The term originally referred to the planet Venus. In Isaiah 14:12, \'Helel ben Shahar\' was about a BABYLONIAN KING, not a fallen angel. The Church needed a villain.",
            trueNature = "The Light-Bringer. Venus. The Morning Star that heralds the dawn."),
        CosmicEntity(name = "The Serpent of Eden", titles = listOf("The Instructor", "Bringer of Gnosis", "The Liberator"), isDemonized = true,
            description = "In Gnostic Christianity, the serpent is the HERO. The Demiurge wanted humans ignorant. The serpent said: \'Your eyes will be OPENED. You will KNOW.\' The serpent told the TRUTH. The Demiurge lied.",
            trueNature = "The first teacher. The bringer of knowledge."),
        CosmicEntity(name = "Satan", titles = listOf("The Adversary", "The Accuser", "The Tester"), isDemonized = true,
            description = "In Hebrew, \'Satan\' literally means \'adversary.\' In the Book of Job, Satan isn\'t God\'s enemy — he\'s God\'s PROSECUTING ATTORNEY. The arch-nemesis idea is a LATER invention.",
            trueNature = "A role in the heavenly court, not a being."),
        CosmicEntity(name = "The Watchers", titles = listOf("Fallen Angels", "Nephilim Fathers", "Teachers"), isDemonized = true,
            description = "The Book of Enoch describes angels who descended and taught humans forbidden knowledge: metallurgy, cosmetics, astrology, medicine. They brought KNOWLEDGE and TECHNOLOGY.",
            trueNature = "Teachers of civilization. Prometheus figures."),
        CosmicEntity(name = "Demons", titles = listOf("Daemons", "Spirits", "Gods of Conquered Peoples"), isDemonized = true,
            description = "Greek \'daemon\' originally meant \'spirit\' — NEUTRAL. Socrates had a daemon. Every indigenous deity was relabeled \'demonic\' when Christianity conquered pagan cultures.",
            trueNature = "The gods of conquered peoples, relabeled."),
        CosmicEntity(name = "Lilith", titles = listOf("First Wife", "Night Mother", "The Independent One"), isDemonized = true,
            description = "Lilith was Adam\'s first wife, created EQUAL from the same dust. When Adam demanded she be submissive, she refused and LEFT Eden. The first woman who said \'no\' became the first monster.",
            trueNature = "The first feminist. The woman who chose freedom over submission."),
    )

    // ── Biblical Lies ──
    val biblicalLies: List<BiblicalLie> = listOf(
        BiblicalLie(title = "Original Sin", whatTheyTold = "You are born sinful and need saving", whatItActuallyMeans = "You are born divine and need REMEMBERING. The \'sin\' is forgetting your true nature.", evidence = "The concept of Original Sin was formalized by Augustine in the 5th century, not by Jesus."),
        BiblicalLie(title = "You Need a Mediator", whatTheyTold = "You cannot reach God without a priest", whatItActuallyMeans = "Yeshua said the Kingdom of God is WITHIN you (Luke 17:21). No mediator needed.", evidence = "The priesthood was established for institutional control, not spiritual necessity."),
        BiblicalLie(title = "Fear God", whatTheyTold = "God is wrathful and you should be afraid", whatItActuallyMeans = "The Hebrew word \'yirah\' means awe/reverence, not terror. They weaponized translation.", evidence = "Multiple Hebrew scholars confirm \'fear of God\' means awe, wonder, and respect."),
        BiblicalLie(title = "Blind Faith is Virtue", whatTheyTold = "Blessed are those who believe without seeing", whatItActuallyMeans = "Every mystery tradition teaches DIRECT EXPERIENCE. Gnosis = knowledge through experience.", evidence = "Thomas 2: \'Seek and do not stop seeking until you find.\'"),
        BiblicalLie(title = "The Body is Sinful", whatTheyTold = "The flesh is weak and sinful", whatItActuallyMeans = "Your body is a TEMPLE housing a divine spark. Hating your body serves those who want you weak.", evidence = "1 Corinthians 6:19: \'Your body is a temple of the Holy Spirit.\'"),
        BiblicalLie(title = "Women Should Be Silent", whatTheyTold = "1 Timothy 2:12 — women must not teach", whatItActuallyMeans = "Mary Magdalene was Yeshua\'s closest disciple. Women led the earliest churches.", evidence = "Scholars widely consider 1 Timothy pseudepigraphal (not written by Paul)."),
        BiblicalLie(title = "God Demands Blood Sacrifice", whatTheyTold = "Atonement requires the shedding of blood", whatItActuallyMeans = "This is Demiurge theology. The true God of the Pleroma doesn\'t need your blood.", evidence = "Hosea 6:6: \'I desire mercy, not sacrifice.\'"),
        BiblicalLie(title = "Only One Path to God", whatTheyTold = "Christianity is the only way to salvation", whatItActuallyMeans = "Every tradition carries a piece of the truth. The Gnostics knew this 2,000 years ago.", evidence = "The same core teachings appear in Hinduism, Buddhism, Sufism, Hermeticism, and more."),
        BiblicalLie(title = "The Kingdom is Coming Later", whatTheyTold = "Wait for the Second Coming", whatItActuallyMeans = "Thomas 113: \'The Kingdom is spread upon the earth and people do not see it.\' It\'s HERE. NOW.", evidence = "Gospel of Thomas, Logion 113."),
        BiblicalLie(title = "Suffering is God\'s Will", whatTheyTold = "God works in mysterious ways", whatItActuallyMeans = "Suffering feeds the Archons. The Gnostic view: suffering is the SYSTEM, not the plan.", evidence = "The Gnostic framework explains suffering without blaming the divine."),
        BiblicalLie(title = "God Tests You", whatTheyTold = "Trials are tests of faith", whatItActuallyMeans = "The Demiurge tests. The true God liberates.", evidence = "James 1:13: \'God cannot be tempted by evil, and he himself tempts no one.\'"),
        BiblicalLie(title = "Obey, Don\'t Question", whatTheyTold = "Just have faith; don\'t question God", whatItActuallyMeans = "Yeshua said SEEK. Thomas said FIND. The Gnostics said KNOW. Questioning IS the path.", evidence = "Proverbs 25:2: \'It is the glory of God to conceal a matter; to search out a matter is the glory of kings.\'"),
        BiblicalLie(title = "Final Judgment Awaits", whatTheyTold = "God will judge the living and the dead", whatItActuallyMeans = "Each Archon judges the ascending soul. Gnosis provides the passwords to pass through.", evidence = "Gnostic texts describe the ascent through spheres, not a single final judgment."),
        BiblicalLie(title = "Knowledge is Dangerous", whatTheyTold = "The Tree of Knowledge brought the Fall", whatItActuallyMeans = "Knowledge is LIBERATION. They demonized the very thing that sets you free.", evidence = "Gnosis = knowledge. The word \'heresy\' comes from Greek \'hairesis\' meaning \'choice.\'"),
        BiblicalLie(title = "YHWH is the Supreme God", whatTheyTold = "The God of the Old Testament is the Most High", whatItActuallyMeans = "The Gnostics identified YHWH with the Demiurge — a lesser creator who THOUGHT he was supreme.", evidence = "Isaiah 45:5 — Yaldabaoth\'s confession: \'I am God and there is no other.\' Ignorance, not truth."),
    )

    // ── Pre-Dated Saviors — same story, different name ──
    val preDatedSaviors: List<PreDatedSavior> = listOf(
        PreDatedSavior("Horus", "Egyptian (3000 BCE)", listOf("Born Dec 25", "Virgin birth (Isis)", "12 followers", "Crucified and resurrected", "Called the Light")),
        PreDatedSavior("Mithra", "Persian (1400 BCE)", listOf("Born Dec 25", "Born in a cave", "12 followers", "Died and resurrected after 3 days", "Sunday worship")),
        PreDatedSavior("Krishna", "Hindu (3000 BCE)", listOf("Virgin birth (Devaki)", "Divine incarnation", "Performed miracles", "Died by arrow (pierced)", "Ascended to heaven")),
        PreDatedSavior("Dionysus", "Greek (1500 BCE)", listOf("Born of a virgin", "Turned water to wine", "Died and resurrected", "Called King of Kings", "Ate ritual meal of bread and wine")),
        PreDatedSavior("Attis", "Phrygian (1200 BCE)", listOf("Born of a virgin (Nana)", "Died on a tree", "Resurrected after 3 days", "Celebrated at spring equinox", "Body and blood consumed")),
        PreDatedSavior("Osiris", "Egyptian (2500 BCE)", listOf("Killed and dismembered", "Resurrected by Isis", "Lord of the dead", "Judge of the afterlife", "Eternal life through him")),
    )

    val sunWorshipCultures: List<SunWorshipCulture> = listOf(
        SunWorshipCulture("Egyptian", "Ra / Aten / Amun-Ra", "Nile Valley", "The original and most sophisticated solar theology. Ra sails through the underworld each night and is reborn each dawn."),
        SunWorshipCulture("Sumerian", "Utu / Shamash", "Mesopotamia", "The first recorded sun worship. Utu was the god of justice and truth — light reveals all."),
        SunWorshipCulture("Hindu", "Surya", "Indian Subcontinent", "Surya rides a chariot pulled by seven horses (seven colors of light). The Gayatri Mantra is the most sacred prayer to the sun."),
        SunWorshipCulture("Aztec", "Tonatiuh", "Mesoamerica", "The Fifth Sun. The Aztecs believed we live in the era of the fifth sun, and civilization must honor the sun to prevent darkness."),
        SunWorshipCulture("Inca", "Inti", "South America", "Children of the Sun. The Inca emperor was considered a direct descendant of Inti. Inti Raymi remains the most important festival."),
        SunWorshipCulture("Japanese", "Amaterasu", "Japan", "The Sun Goddess. One of the few feminine sun deities. The Japanese imperial family claims descent from Amaterasu."),
        SunWorshipCulture("Norse", "Sól", "Scandinavia", "Sól rides her chariot across the sky, pursued by the wolf Sköll. At Ragnarök, she is swallowed — but her daughter takes her place."),
        SunWorshipCulture("Roman", "Sol Invictus", "Roman Empire", "The Unconquered Sun. December 25 was his birthday. Emperor Aurelian made it the state religion in 274 CE."),
        SunWorshipCulture("Persian", "Mithra", "Persia/Iran", "Mithra was born from a rock on December 25, witnessed by shepherds. His followers practiced baptism and a sacred meal."),
        SunWorshipCulture("Celtic", "Lugh / Belenus", "British Isles", "Lughnasadh was the harvest festival honoring Lugh, the god of light. Belenus was the healing sun god."),
    )
}
