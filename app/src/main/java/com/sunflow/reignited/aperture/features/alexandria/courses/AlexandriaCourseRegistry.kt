package com.sunflow.reignited.aperture.features.alexandria.courses

import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors

object AlexandriaCourseRegistry {
    val allCourses: List<AlexandriaCourse> = listOf(
        AlexandriaCourse("anti_christ_decoded", "Anti-Christ Decoded", "Not a person — a system", "😈", ApertureColors.Red, 2,
            modules = listOf(
                ACModule("acd_1", 1, "The Name Game", "What 'anti-christ' actually means", "📖", listOf(
                    ACLesson("acd_1_1", "Etymology of Anti-Christos", "'Anti' in Greek means 'in place of', not 'against'. Anti-Christ = anything that REPLACES your inner Christ consciousness with external authority.", "The anti-christ isn't coming. It's been here for 1700 years — it's any system that says 'you need US to reach God.'", "List 3 institutions that position themselves between you and your direct spiritual experience."),
                )),
                ACModule("acd_2", 2, "The Replacement System", "How inner knowing was externalized", "🏛️", listOf(
                    ACLesson("acd_2_1", "From Gnosis to Dogma", "The early church didn't just suppress Gnostic texts — they replaced direct knowing with belief-based obedience. The shift: 'The Kingdom is within you' became 'The Kingdom is accessed through us.'", "Every institution that claims monopoly on truth is operating the anti-christ pattern.", "Identify one belief you hold that came from an institution rather than your own experience."),
                )),
            ),
            guideComment = "This course redefines the most misunderstood concept in Christianity. Not a person. A pattern.",
        ),
        AlexandriaCourse("baphomet_mirror", "Baphomet Mirror", "The demonized symbol decoded", "🐐", ApertureColors.Violet, 3,
            modules = listOf(ACModule("bm_1", 1, "Symbol History", "Origins of the image", "🔍", listOf(
                ACLesson("bm_1_1", "Eliphas Lévi's Creation", "The famous Baphomet image was drawn in 1856 by Eliphas Lévi. It represents the union of opposites: masculine/feminine, light/dark, above/below. It was never meant to represent evil — it represents BALANCE.", "The symbol of balance was turned into the symbol of evil by those who profit from imbalance.", "Research one other symbol that was demonized after being sacred (hint: pentagram, serpent, owl)."),
            ))),
            guideComment = "They demonized the symbol of balance. Because balanced people don't need saviors.",
        ),
        AlexandriaCourse("gospel_judas", "Gospel of Judas", "The betrayer who understood", "🗝️", ApertureColors.Red, 2,
            modules = listOf(ACModule("gj_1", 1, "The Discovery", "Found in Egypt, 1970s", "📜", listOf(
                ACLesson("gj_1_1", "The Codex Tchacos", "Discovered in the 1970s in Egypt, the Gospel of Judas presents a radical inversion: Judas didn't betray Jesus. He was the ONLY disciple who understood the mission. Jesus asked him to do it.", "The most hated figure in Christianity might have been the only one who truly understood.", "Consider: who else in history was vilified for understanding something others couldn't?"),
            ))),
            guideComment = "What if the 'villain' was the only one who got it?",
        ),
        AlexandriaCourse("guilt_and_power", "Guilt & Power", "How guilt was weaponized", "⚖️", ApertureColors.Orange, 1,
            modules = listOf(ACModule("gp_1", 1, "Original Sin", "The guilt engine", "🍎", listOf(
                ACLesson("gp_1_1", "Born Guilty", "Original sin: the idea that you are born fundamentally flawed. Not because of anything you did — because of what a mythical ancestor did. This creates a permanent debt that only the institution can forgive.", "If you're born guilty, you're born needing a savior. If you need a savior, you need the institution that sells salvation.", "Write down 3 things you feel guilty about. For each: who benefits from that guilt?"),
            ))),
            guideComment = "Guilt is the most efficient control mechanism ever invented. Free people don't feel guilty for existing.",
        ),
        AlexandriaCourse("twelve_plus_one", "12 + 1", "The universal sacred pattern", "🔢", ApertureColors.Cyan, 2,
            modules = listOf(ACModule("tpo_1", 1, "The Pattern", "12 appears everywhere", "🌀", listOf(
                ACLesson("tpo_1_1", "Twelve Everywhere", "12 disciples. 12 zodiac signs. 12 months. 12 hours. 12 tribes of Israel. 12 knights of the round table. 12 Olympians. The 13th is always the center — the Christ, the sun, the king.", "The pattern of 12+1 is encoded in every civilization because it reflects cosmic architecture.", "Count how many 12+1 patterns you can find in mythology, religion, and daily life."),
            ))),
            guideComment = "Once you see the 12+1 pattern, you can't unsee it. It's everywhere.",
        ),
        AlexandriaCourse("cross_solar_portal", "Cross as Solar Portal", "Not execution — illumination", "✝️", ApertureColors.Gold, 2,
            modules = listOf(ACModule("csp_1", 1, "Solar Cross", "Pre-Christian origins", "☀️", listOf(
                ACLesson("csp_1_1", "The Cross Before Christ", "The cross symbol appears in Egyptian, Celtic, Hindu, Native American, and Sumerian traditions — all BEFORE Christianity. It represents the intersection of the ecliptic and celestial equator. A solar marker, not an execution device.", "The cross was a map of the sky before it became a symbol of suffering.", "Research: find 3 pre-Christian cultures that used the cross symbol."),
            ))),
            guideComment = "They took a solar navigation tool and turned it into a guilt device.",
        ),
        AlexandriaCourse("crucifixion_initiation", "Crucifixion as Initiation", "Mystery school interpretation", "🌅", ApertureColors.Violet, 3,
            modules = listOf(ACModule("ci_1", 1, "The Mystery Schools", "Death of ego", "🏛️", listOf(
                ACLesson("ci_1_1", "Ritual Death", "In Egyptian, Greek, and other mystery schools, initiates underwent symbolic death and resurrection. 3 days in darkness. Emerging 'reborn.' The crucifixion narrative follows this EXACT template.", "The crucifixion story is an initiation narrative — the death of ego and resurrection of consciousness.", "What part of your old self has 'died' during your awakening? What emerged?"),
            ))),
            guideComment = "Every mystery school taught death and resurrection. It's not history — it's a manual.",
        ),
        AlexandriaCourse("anunnaki", "Anunnaki", "Those who from heaven came", "👽", ApertureColors.Cyan, 3,
            modules = listOf(ACModule("an_1", 1, "Sumerian Accounts", "The oldest creation stories", "📜", listOf(
                ACLesson("an_1_1", "Enki and Enlil", "The Sumerian tablets describe beings called Anunnaki — 'those who from heaven to earth came.' They describe genetic modification, civilization building, and a hierarchy of beings that maps surprisingly well onto later religious narratives.", "The oldest written stories describe beings from elsewhere who shaped humanity. Every religion since has been a remix.", "Compare the Sumerian creation account with Genesis. List the parallels."),
            ))),
            guideComment = "The oldest stories humanity wrote down weren't myths. They were reports.",
        ),
        AlexandriaCourse("nephilim_watchers", "Nephilim & Watchers", "The Book of Enoch revealed", "👼", ApertureColors.Blue, 3,
            modules = listOf(ACModule("nw_1", 1, "1 Enoch", "The removed book", "📖", listOf(
                ACLesson("nw_1_1", "Why It Was Removed", "1 Enoch describes the Watchers — beings who descended, taught forbidden knowledge, and produced the Nephilim. Jude quotes it directly (Jude 1:14). It was canon, then removed. The Ethiopian church still keeps it.", "A book quoted IN the Bible was removed FROM the Bible. The politics of canon reveal the politics of control.", "Read Jude 1:14-15 in any Bible. Then read 1 Enoch 1:9. They're the same text."),
            ))),
            guideComment = "Jude 1:14 quotes Enoch. The source material is removed. The reference remains. Awkward.",
        ),
        AlexandriaCourse("christ_consciousness", "Christ Consciousness", "The divine spark within", "☀️", ApertureColors.Gold, 1,
            modules = listOf(ACModule("cc_1", 1, "Yeshua's Real Teaching", "Kingdom within", "✨", listOf(
                ACLesson("cc_1_1", "The Inner Kingdom", "Christ = Christos = 'anointed one.' It's not a surname — it's a STATE OF BEING. Yeshua's core teaching: 'The Kingdom of God is within you' (Luke 17:21). He was teaching self-realization, not founding a religion.", "Christ isn't a person to worship — it's a state of consciousness to activate.", "Sit quietly for 5 minutes. Ask: 'What would it mean if the divine is already within me?'"),
            ))),
            guideComment = "His name wasn't Jesus Christ. His title was Yeshua the Christos — the anointed one. A state, not a name.",
        ),
        AlexandriaCourse("elohim", "Elohim", "The plural gods of Genesis", "👥", ApertureColors.Violet, 2,
            modules = listOf(ACModule("el_1", 1, "Let US Make Man", "The plural problem", "📖", listOf(
                ACLesson("el_1_1", "Genesis 1:26", "'Let US make man in OUR image.' Elohim is PLURAL. The Hebrew is unambiguous. Monotheism was imposed later — the original text describes multiple beings.", "The very first page of the Bible describes multiple creators. Monotheism came later.", "Read Genesis 1:26 in Hebrew interlinear. Note every plural pronoun."),
            ))),
            guideComment = "Page one. Verse twenty-six. Plural. They've been explaining this away for centuries.",
        ),
        AlexandriaCourse("abracadabra", "Abracadabra", "I create as I speak", "🗣️", ApertureColors.Gold, 1,
            modules = listOf(ACModule("ab_1", 1, "The Power of Words", "Vibrational creation", "🔊", listOf(
                ACLesson("ab_1_1", "Aramaic Origins", "Abracadabra comes from the Aramaic 'Avra Kehdabra' — 'I create as I speak.' It was not a magic trick. It was a statement about the creative power of consciousness expressed through language.", "Words are not descriptions of reality. They are instructions for creating it.", "Notice your self-talk today. What are you 'creating as you speak'?"),
            ))),
            guideComment = "They turned the most powerful phrase in human history into a children's magic trick.",
        ),
        AlexandriaCourse("alchemy", "Alchemy", "Lead to gold — within", "⚗️", ApertureColors.Gold, 2,
            modules = listOf(ACModule("alc_1", 1, "Inner Transformation", "Not chemistry — consciousness", "🔥", listOf(
                ACLesson("alc_1_1", "The Great Work", "Alchemy was never about turning lead into gold. It was about turning the 'lead' of unconscious, conditioned existence into the 'gold' of awakened consciousness. The Philosopher's Stone is YOU.", "The entire history of alchemy is a coded manual for consciousness transformation.", "What 'lead' (unconscious pattern) in your life is ready to become 'gold'?"),
            ))),
            guideComment = "They let you think alchemists were failed chemists. They were successful psychologists.",
        ),
        AlexandriaCourse("antarctica", "Antarctica", "What's under the ice", "🧊", ApertureColors.Cyan, 4, isPremium = true,
            modules = listOf(ACModule("ant_1", 1, "Hidden History", "The frozen continent", "🗺️", listOf(
                ACLesson("ant_1_1", "The Antarctic Treaty", "In 1959, 12 nations signed the Antarctic Treaty — the ONLY thing they've ever agreed on. No military, no mining, no independent exploration. Why? What requires that level of coordinated restriction?", "The one thing every government agrees on is that you can't freely explore Antarctica.", "Research the Antarctic Treaty. List what is specifically prohibited and ask: why?"),
            ))),
            guideComment = "The one continent every government agrees you can't freely explore. Nothing suspicious there.",
        ),
        AlexandriaCourse("144000", "The 144,000", "A frequency, not a headcount", "🔢", ApertureColors.Violet, 3,
            modules = listOf(ACModule("oft_1", 1, "Decoding Revelation", "Sacred mathematics", "🌀", listOf(
                ACLesson("oft_1_1", "Not Literal", "144,000 = 12 × 12 × 1000. It's sacred mathematics, not a census. 12 tribes × 12 gates × the multiplier of completion. It represents a frequency of consciousness, not a literal number of chosen people.", "Revelation is a consciousness manual written in code. The code is mathematical.", "Calculate: 12 × 12 × 1000. Then research where else 144 appears in sacred geometry."),
            ))),
            guideComment = "They turned a frequency code into an exclusion list. Classic institutional move.",
        ),
        AlexandriaCourse("tarot_arcana", "Tarot Arcana", "A map, not fortune telling", "🃏", ApertureColors.Violet, 2,
            modules = listOf(ACModule("ta_1", 1, "The Fool's Journey", "22 stages of awakening", "🌀", listOf(
                ACLesson("ta_1_1", "The Major Arcana", "The 22 Major Arcana cards map the journey of consciousness from The Fool (innocent potential) through The World (integrated completion). This is a consciousness map encoded in imagery.", "The Tarot was never about predicting the future. It's about understanding the journey of the soul.", "Look up the 22 Major Arcana. Which card represents where you are right now?"),
            ))),
            guideComment = "They banned it as 'devil's cards' because a consciousness map in everyone's hands is dangerous to institutions.",
        ),
        AlexandriaCourse("tonantzin", "Tonantzin", "The goddess Rome buried", "🌺", ApertureColors.Orange, 2,
            modules = listOf(ACModule("ton_1", 1, "The Erasure", "From goddess to virgin", "🏔️", listOf(
                ACLesson("ton_1_1", "Tepeyac Hill", "The Aztecs worshipped Tonantzin ('Our Sacred Mother') at Tepeyac Hill for centuries. After the conquest, the Spanish built a church on the exact same spot and replaced her with the Virgin of Guadalupe. Same hill. Same devotion. Different name.", "They didn't destroy the goddess. They put a Catholic mask on her. The devotion continued — just redirected.", "Visit (or research) any Catholic site in Latin America. Ask: what was worshipped here BEFORE?"),
            ))),
            guideComment = "Your abuela's devotion to Guadalupe? That's Tonantzin wearing a disguise. The goddess survived.",
        ),
        AlexandriaCourse("fourth_turning", "The Fourth Turning", "Cycles of history", "🔄", ApertureColors.Orange, 2,
            modules = listOf(ACModule("ft_1", 1, "Generational Cycles", "80-year patterns", "📊", listOf(
                ACLesson("ft_1_1", "The Strauss-Howe Theory", "Every ~80 years, societies go through a crisis that reshapes everything. The last Fourth Turning was WWII (1940s). We're in one NOW. These cycles aren't random — they're predictable.", "History doesn't repeat, but it rhymes in 80-year cycles. We're in the crisis turning right now.", "Map the last 4 crises: ~1780 (Revolution), ~1860 (Civil War), ~1940 (WWII), ~2020 (?). See the pattern."),
            ))),
            guideComment = "Once you see the 80-year cycle, current events stop being surprising and start being predictable.",
        ),
        AlexandriaCourse("money_decoded", "Money Decoded", "The spell of currency", "💰", ApertureColors.Gold, 1,
            modules = listOf(ACModule("md_1", 1, "What IS Money?", "The illusion exposed", "💵", listOf(
                ACLesson("md_1_1", "Fiat Magic", "Money is not backed by gold (since 1971). It's created from nothing when banks issue loans. The Federal Reserve is not federal and has no reserves. Your labor is traded for digits on a screen.", "Money is a belief system enforced by institutions. Once you see the mechanism, the spell weakens.", "Research: how is money 'created'? Trace a dollar from the Fed to your wallet."),
            ))),
            guideComment = "The Federal Reserve: not federal, no reserves. Greatest brand name in history.",
        ),
        AlexandriaCourse("lemuria_atlantis", "Lemuria & Atlantis", "Lost civilizations", "🌊", ApertureColors.Cyan, 4, isPremium = true,
            modules = listOf(ACModule("la_1", 1, "The Evidence", "What mainstream rejects", "🗿", listOf(
                ACLesson("la_1_1", "Plato's Account", "Plato described Atlantis in Timaeus and Critias — not as myth but as history told to Solon by Egyptian priests. A civilization destroyed ~9600 BCE. Mainstream dismisses it. Graham Hancock's evidence suggests otherwise.", "When the most respected philosopher in Western history says it's real and academia says it's myth, ask who benefits from the denial.", "Read Plato's Timaeus 24e-25d. He explicitly says it's NOT a myth."),
            ))),
            guideComment = "Plato said it was real. Solon said it was real. The Egyptian priests said it was real. Academia says myth.",
        ),
        AlexandriaCourse("urantia_gaia", "Urantia & Gaia", "Alternative cosmologies", "🌍", ApertureColors.Cyan, 3,
            modules = listOf(ACModule("ug_1", 1, "Beyond Mainstream", "Other frameworks", "🔭", listOf(
                ACLesson("ug_1_1", "The Urantia Book", "2,097 pages of detailed cosmology channeled in the 1930s. Describes a universe of inhabited worlds, spiritual hierarchies, and a detailed account of Jesus's life that differs significantly from the Gospels.", "Whether you believe it's channeled or not, the Urantia Book contains a cosmological framework that dwarfs mainstream religion in scope and detail.", "Read Paper 1 of the Urantia Book (free online). Compare its description of God with any church's."),
            ))),
            guideComment = "2,097 pages of detailed cosmology that makes the Bible look like a pamphlet. Make of that what you will.",
        ),
    )
}
