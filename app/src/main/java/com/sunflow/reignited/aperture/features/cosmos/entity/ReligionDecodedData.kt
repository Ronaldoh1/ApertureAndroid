package com.sunflow.reignited.aperture.features.cosmos.entity

/**
 * Religion Decoded Data — mirrors iOS ReligionDecodedEntity.swift.
 * Characters, symbols, holidays decoded for Christianity, Judaism, Islam.
 */
object ReligionDecodedData {

    // ── Christianity Decoded ──
    val christianCharacters = listOf(
        DecodedCharacter("Jesus Christ", "Son of God, Savior", "Solar deity archetype. Born Dec 25 (Sol Invictus). 12 disciples = 12 zodiac signs. Dies at 33 (vertebrae in spine). Resurrection = sun rising after 3 days at winter solstice."),
        DecodedCharacter("Virgin Mary", "Mother of God", "Isis → Demeter → Cybele → Mary. The Divine Mother archetype survived by changing names. Blue robe = sky goddess. Standing on the crescent moon = lunar symbolism."),
        DecodedCharacter("12 Disciples", "Followers of Jesus", "12 zodiac constellations. The sun (Son) travels through 12 houses. Every solar tradition has 12 followers/knights/tribes."),
        DecodedCharacter("Judas", "The Betrayer", "Scorpio. The zodiac sign that \'kills\' the sun as it descends into winter. Judas\'s 30 pieces of silver = 30 days in a lunar month."),
        DecodedCharacter("Satan", "God\'s Enemy", "Hebrew \u05E9\u05B8\u05C2\u05D8\u05B8\u05DF means \'adversary\' — a ROLE, not a being. In Job, Satan works FOR God as a prosecutor. The arch-villain is a medieval invention."),
        DecodedCharacter("Mary Magdalene", "Repentant Prostitute", "Yeshua\'s closest disciple and likely partner. Called \'prostitute\' by Pope Gregory in 591 CE. The Gospel of Philip calls her his \'companion.\' 1,378 years of slander."),
    )

    val christianSymbols = listOf(
        DecodedSymbol("The Cross", "Christ\'s sacrifice", "The cross predates Christianity by millennia. It represents the sun at the intersection of the ecliptic and celestial equator. Found in Egyptian, Hindu, and pre-Columbian traditions."),
        DecodedSymbol("The Fish (Ichthys)", "Jesus the Fisher of Men", "The Age of Pisces began around 1 CE. Jesus = the avatar of the Piscean age. Before him, Moses (Aries/Ram). Before that, the Bull (Taurus) — golden calf."),
        DecodedSymbol("The Halo", "Divine light of saints", "The sun disk. Every solar deity has one. Ra, Apollo, Surya, Helios — ALL depicted with a circle of light around the head. The Church kept the symbol but erased the source."),
        DecodedSymbol("Christmas Tree", "Christian tradition", "Pre-Christian Yule tradition. The evergreen tree symbolizes eternal life through the darkest time of year. Jeremiah 10:3-4 literally describes and condemns this pagan practice."),
    )

    val christianHolidays = listOf(
        DecodedHoliday("Christmas", "Birth of Christ", "December 25 = birthday of Sol Invictus, Mithra, Horus, and Dionysus. Winter solstice + 3 days (sun \'dies\' Dec 22, \'reborn\' Dec 25). First Christmas celebration: 336 CE."),
        DecodedHoliday("Easter", "Resurrection of Christ", "Named after Eostre/Ishtar, goddess of fertility. Eggs = fertility symbols. Rabbits = lunar symbols (Eostre\'s hare). Always on first Sunday after first full moon after spring equinox."),
        DecodedHoliday("Good Friday", "Crucifixion of Christ", "The sun (Son) is \'crucified\' at the intersection (cross) of the ecliptic. It \'dies\' and descends into the underworld for 3 days before \'rising again.\' Astronomical allegory."),
        DecodedHoliday("Halloween", "All Saints\' Eve", "Samhain — Celtic new year when the veil between worlds thins. The Church placed All Saints\' Day on November 1 to absorb the existing celebration. Same strategy as Christmas."),
    )

    // ── Judaism Decoded ──
    val jewishCharacters = listOf(
        DecodedCharacter("Yahweh / Jehovah / El", "The One True God", "El is the supreme Canaanite god. Elohim is PLURAL — \'gods.\' YHWH may have been a storm/war deity adopted as supreme. The Gnostics identified him as the Demiurge."),
        DecodedCharacter("Abraham", "Father of Monotheism", "Abraham came from Ur — center of Sin (moon god) worship. His father Terah made idols. The Abrahamic journey may encode the transition from polytheism to monolatry."),
        DecodedCharacter("Moses", "Lawgiver, Prophet", "Egyptian \'mose\' = \'child of.\' Thut-MOSE, Ra-MSES. Mount Sinai = mountain of Sin (moon god). The Exodus may encode initiatory knowledge from Egyptian mystery schools."),
        DecodedCharacter("12 Tribes of Israel", "God\'s Chosen People", "12 = zodiac. Each tribe corresponds to a zodiac sign. Jacob\'s blessings in Genesis 49 map to astrological attributes."),
        DecodedCharacter("Solomon", "Wisest King", "Sol-Om-On: Sun (Latin Sol) + Sun (Hindu Om/Aum) + Sun (Egyptian On/Heliopolis). His temple encoded sacred geometry and astronomical alignments."),
    )

    val jewishSymbols = listOf(
        DecodedSymbol("Star of David \u2721\uFE0F", "Symbol of Judaism", "The hexagram appears in Hindu, Buddhist, and Hermetic traditions THOUSANDS of years before Judaism adopted it (17th century). Acts 7:43 calls it the \'star of Remphan\' (Saturn)."),
        DecodedSymbol("Tefillin (Black Cube)", "Prayer boxes", "The black cube = Saturn symbolism. Found in Islam (Kaaba), Freemasonry, and corporate logos. The cube of Saturn/Kronos = material world prison."),
        DecodedSymbol("Menorah (7 Branches)", "Temple lampstand", "7 branches = 7 classical planets = 7 Archons in Gnostic cosmology. The central flame = the sun. The menorah is a cosmic map."),
        DecodedSymbol("The Ark of the Covenant", "Container for the Tablets", "Egyptian Bark of Amun — a portable shrine carried by priests. Same dimensions, same purpose, same priestly tradition. The Ark is Egyptian technology."),
    )

    // ── Islam Decoded ──
    val islamicCharacters = listOf(
        DecodedCharacter("Allah", "The One God", "Al-Lah was the supreme deity of the pre-Islamic Arabian pantheon. \'Allah\' inscriptions predate Muhammad. The Kaaba housed 360 idols before Islam."),
        DecodedCharacter("Muhammad", "Final Prophet", "Seal of the Prophets — but the Quran also references pre-Islamic \'hanif\' monotheists. The concept of submission (islam) to one God predated the religion."),
    )

    val islamicSymbols = listOf(
        DecodedSymbol("Crescent Moon", "Symbol of Islam", "Sin, the Mesopotamian moon god. The crescent was already atop Arabian temples centuries before Islam. Muhammad\'s tribe (Quraysh) were custodians of the Kaaba."),
        DecodedSymbol("Kaaba (Black Cube)", "House of God", "Pre-Islamic shrine housing 360 idols. The Black Stone may be a meteorite. The cube = Saturn = material world. Same symbolism as Jewish tefillin."),
    )

    // ── Control Mechanisms ──
    val controlMechanisms = listOf(
        ReligionControlMechanism("Original Sin", "You are born broken and need institutional salvation", "Creates lifelong dependency on the institution for \'forgiveness\'"),
        ReligionControlMechanism("Tithing / Zakat", "God requires 10% of your income", "Funds the institution. The divine spark needs no funding."),
        ReligionControlMechanism("Confessional", "Tell your sins to a priest", "800 years of intelligence gathering on every powerful family in Europe"),
        ReligionControlMechanism("Excommunication / Takfir", "We can cut you off from God", "Social death weapon. Compliance through fear of spiritual exile."),
        ReligionControlMechanism("Heaven/Hell Binary", "Obey = eternal reward, disobey = eternal torture", "The ultimate carrot and stick. No middle ground. No nuance. Obey."),
    )

    // ── Sun Worship Connections (used by CosmosScreen) ──
    val sunWorshipConnections: List<Pair<String, String>> = listOf(
        "Christianity" to "December 25 = birthday of Sol Invictus. Sunday worship. Halos = sun disc. 'Son of God' = 'Sun of God'. The resurrection = the sun rising.",
        "Judaism" to "Menorah = tree of light. Sabbath candles. Hanukkah = Festival of Lights. The burning bush = solar fire. Moses' face 'shone' after meeting God.",
        "Islam" to "Crescent moon + star (Venus). Prayer times follow the sun. The Kaaba's Black Stone may be a meteorite — a stone from the heavens.",
        "Hinduism" to "Surya = Sun God. Gayatri Mantra = prayer to solar light. Diwali = Festival of Lights. The chakra system mirrors the solar spectrum.",
        "Buddhism" to "Enlightenment = becoming light. Aureole/mandorla behind Buddha = sun disc. Vesak celebrated at full moon.",
    )

    // ── Etymology Reveals ──
    val etymologyReveals: List<EtymologyReveal> = listOf(
        EtymologyReveal("Church", "Greek 'kyriakon'", "Means 'of the Lord' — but 'kirk' comes from 'Circe', the Greek sorceress. The circle. The circuit."),
        EtymologyReveal("Holy", "Old English 'hālig'", "Related to 'whole', 'heal'. To be holy is to be WHOLE — not pious, but COMPLETE."),
        EtymologyReveal("Sin", "Hebrew 'khata'", "Archery term meaning 'to miss the mark'. Not moral failure — just being off target. Recalibrate."),
        EtymologyReveal("Devil", "Greek 'diabolos'", "Means 'one who throws across' — a slanderer. Not a horned monster. A concept of accusation."),
        EtymologyReveal("Amen", "Egyptian 'Amun'", "The hidden god of Egyptian theology. Every prayer ends with an invocation of the Egyptian solar deity."),
    )

    // ── Global Sun Traditions (used by CosmosScreen) ──
    object GlobalSunTraditions {
        val americas = listOf(
            "Aztec — Tonatiuh" to "The Fifth Sun. Blood sacrifices to keep the sun moving. The Aztecs understood cosmic cycles.",
            "Inca — Inti" to "Children of the Sun. Inti Raymi festival. The emperor was the sun's representative.",
            "Maya — Kinich Ahau" to "The Sun-Faced Lord. The Maya tracked solar cycles with astonishing precision.",
        )
        val africa = listOf(
            "Egypt — Ra/Aten" to "The most sophisticated solar theology. Akhenaten's monotheism was sun worship.",
            "Dogon — Amma" to "The Dogon knew about Sirius B centuries before telescopes. Cosmic knowledge.",
        )
        val europe = listOf(
            "Roman — Sol Invictus" to "The Unconquered Sun. December 25 was his birthday. Christianity absorbed the date.",
            "Celtic — Lugh/Belenus" to "Lughnasadh harvest festival. Stone circles aligned to solstices.",
            "Norse — Sól" to "The sun goddess rides her chariot, pursued by the wolf. Ragnarök = solar eclipse.",
        )
        val asia = listOf(
            "Hindu — Surya" to "Seven-horse chariot = seven colors of light. The Gayatri Mantra is the oldest solar prayer.",
            "Japanese — Amaterasu" to "Sun Goddess. The imperial family claims descent. One of few feminine sun deities.",
            "Persian — Mithra" to "Born December 25 in a cave. Witnessed by shepherds. Sound familiar?",
        )
    }
}
