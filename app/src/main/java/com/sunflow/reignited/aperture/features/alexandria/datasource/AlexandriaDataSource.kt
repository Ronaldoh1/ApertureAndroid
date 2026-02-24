package com.sunflow.reignited.aperture.features.alexandria.datasource

import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors
import com.sunflow.reignited.aperture.features.alexandria.entity.ForbiddenGospel
import com.sunflow.reignited.aperture.features.alexandria.entity.SacredText
import com.sunflow.reignited.aperture.features.alexandria.entity.TextImportance
import com.sunflow.reignited.aperture.features.alexandria.entity.TextTradition
import javax.inject.Inject
import javax.inject.Singleton

interface AlexandriaDataSource {
    fun getTraditions(): List<TextTradition>
    fun getForbiddenGospels(): List<ForbiddenGospel>
}

@Singleton
class LocalAlexandriaDataSource @Inject constructor() : AlexandriaDataSource {

    // ═══════════════════════════════════════════════════
    // FORBIDDEN GOSPELS
    // ═══════════════════════════════════════════════════

    override fun getForbiddenGospels(): List<ForbiddenGospel> = listOf(
        ForbiddenGospel(
            id = "fg_thomas", name = "Gospel of Thomas", icon = "📜",
            color = ApertureColors.Gold, dateWritten = "50-100 CE",
            dateRemoved = "367 CE (Athanasius's Canon)", removedBy = "Bishop Athanasius / Council of Rome",
            keyQuote = "If you bring forth what is within you, what you bring forth will save you. If you do not bring forth what is within you, what you do not bring forth will destroy you.",
            teaching = "114 direct sayings of Jesus with zero narrative framing. No miracles, no crucifixion story, no institution. Just a teacher pointing inward. 'The Kingdom of God is within you' is the entire message. Jesus as consciousness teacher, not sacrificial lamb.",
            whyHidden = "If the Kingdom is within you, you don't need a priest. You don't need a church. You don't need to confess to anyone. You ARE the divine. That's ungovernable.",
            modernRelevance = "Every self-help book, every meditation app, every therapy session that tells you the answers are within — they're all echoing Thomas. The original was just more direct.",
            guideComment = "This was Saying 3. In their own book (Luke 17:21) it still says 'the Kingdom of God is within you.' They just hope you don't notice.",
            textUrl = "https://gnosis.org/naghamm/gosthom.html",
        ),
        ForbiddenGospel(
            id = "fg_mary", name = "Gospel of Mary Magdalene", icon = "🌹",
            color = ApertureColors.Violet, dateWritten = "2nd century CE",
            dateRemoved = "~200-367 CE (gradual suppression)", removedBy = "Church Fathers (Irenaeus, Tertullian, Athanasius)",
            keyQuote = "The Savior said: There is no sin, but it is you who make sin when you do the things that are like the nature of adultery, which is called sin.",
            teaching = "Mary Magdalene as Jesus's closest disciple — the one who truly understood. She receives private teachings the male disciples didn't get. Peter is jealous, challenges her authority. It's about ascending through layers of ignorance, not external salvation.",
            whyHidden = "A woman as the primary disciple? Receiving teachings the men didn't? Leading the community? That destroys the patriarchal hierarchy the Church was building. She had to become 'the prostitute' instead.",
            modernRelevance = "The suppression of feminine spiritual authority is the template for every glass ceiling. They didn't just erase Mary — they erased the model of balanced leadership.",
            guideComment = "Peter said 'Did he really speak to a woman without our knowledge?' 2000 years later, men are still asking the same question.",
            textUrl = "https://gnosis.org/library/marygosp.htm",
        ),
        ForbiddenGospel(
            id = "fg_philip", name = "Gospel of Philip", icon = "💍",
            color = ApertureColors.Cyan, dateWritten = "2nd-3rd century CE",
            dateRemoved = "367 CE", removedBy = "Athanasius / Roman Church",
            keyQuote = "Names given to the worldly are very deceptive, for they divert our thoughts from what is correct to what is incorrect.",
            teaching = "The Bridal Chamber mystery — spiritual union of masculine and feminine within. Names and labels are tools of deception. The sacraments are about inner transformation, not external ritual. Jesus and Mary Magdalene as spiritual partners demonstrating unified consciousness.",
            whyHidden = "The Bridal Chamber sacrament suggests you can achieve divine union within yourself. No priest needed. Also: Jesus and Mary as partners rather than teacher and reformed prostitute breaks the celibacy narrative.",
            modernRelevance = "Every time you notice how language shapes your reality — how labels create boxes — you're doing Philip's work. 'Names given to the worldly are deceptive.'",
            guideComment = "Philip said names are deceptive. Think about that every time someone labels you.",
            textUrl = "https://gnosis.org/naghamm/gop.html",
        ),
        ForbiddenGospel(
            id = "fg_judas", name = "Gospel of Judas", icon = "🗝️",
            color = ApertureColors.Red, dateWritten = "2nd century CE",
            dateRemoved = "~180 CE (Irenaeus condemns it)", removedBy = "Irenaeus / Church Fathers",
            keyQuote = "Step away from the others and I shall tell you the mysteries of the kingdom. It is possible for you to reach it, but you will grieve a great deal.",
            teaching = "Judas as the ONLY disciple who truly understood Jesus. The 'betrayal' was actually the highest act of service — releasing Jesus from the material body so the divine mission could complete. The other disciples were worshipping a false god (the Demiurge) without knowing it.",
            whyHidden = "If Judas was the hero, the entire guilt-and-redemption narrative collapses. No betrayal = no guilt = no need for the Church to absolve you. The entire control mechanism falls apart.",
            modernRelevance = "How many 'villains' in history were actually the ones who understood? The pattern of vilifying truth-tellers hasn't changed.",
            guideComment = "The most hated figure in Christianity might have been the only one who got it. Let that sink in.",
            textUrl = "https://gnosis.org/library/judas.htm",
        ),
    )

    // ═══════════════════════════════════════════════════
    // TRADITIONS & SACRED TEXTS
    // ═══════════════════════════════════════════════════

    override fun getTraditions(): List<TextTradition> = listOf(

        // ── 1. NAG HAMMADI ──────────────────────────────
        TextTradition(
            id = "trad_nag_hammadi",
            name = "The Nag Hammadi Library",
            subtitle = "The texts they buried in 1945",
            icon = "📚", color = ApertureColors.Gold,
            period = "1st-4th Century CE",
            description = "In 1945, an Egyptian farmer discovered a sealed jar near Nag Hammadi containing 13 leather-bound codices. 52 texts that had been buried for 1600 years — hidden to survive the Roman Church's systematic destruction of Gnostic knowledge.",
            significance = "The single most important archaeological discovery for understanding early Christianity. These texts show that the version Rome chose was just ONE of many — and arguably not the original.",
            guideComment = "Someone buried these in a jar in Egypt. Knowing they'd be found. Knowing you'd read them. Thank them.",
            texts = listOf(
                SacredText(
                    id = "nh_thomas", name = "Gospel of Thomas",
                    alternateNames = listOf("Logion", "Sayings Gospel"),
                    period = "50-100 CE", icon = "📜", color = ApertureColors.Gold,
                    summary = "114 direct sayings of Jesus. No miracles, no narrative — just pure teaching pointing inward.",
                    keyTeachings = listOf("The Kingdom is within you", "Know yourself and you will be known", "Become a single one (unified consciousness)"),
                    whatTheyBuried = "Jesus as consciousness teacher, not sacrificial savior. Inner divinity, not external authority.",
                    fullTextPreview = "These are the secret sayings which the living Jesus spoke and which Didymos Judas Thomas wrote down...",
                    importance = TextImportance.ESSENTIAL,
                    guideComment = "If you read ONE text from this library, read this. It changes everything.",
                    textUrl = "https://gnosis.org/naghamm/gosthom.html",
                ),
                SacredText(
                    id = "nh_apocryphon_john", name = "Apocryphon of John",
                    alternateNames = listOf("Secret Book of John", "Secret Revelation of John"),
                    period = "2nd Century CE", icon = "📖", color = ApertureColors.Violet,
                    summary = "The Gnostic creation myth. How consciousness descended into matter and how to ascend back.",
                    keyTeachings = listOf("The Demiurge (Yaldabaoth) created this world in ignorance", "The divine spark is trapped in matter", "Gnosis is the path of return"),
                    whatTheyBuried = "The idea that the 'God' of the Old Testament might be an ignorant creator, not the true source.",
                    fullTextPreview = "The teaching of the savior, and the revelation of the mysteries and the things hidden in silence...",
                    importance = TextImportance.ESSENTIAL,
                    guideComment = "This is the operating system manual for the matrix. Read it slowly.",
                    textUrl = "https://gnosis.org/naghamm/apocjn-davies.html",
                ),
                SacredText(
                    id = "nh_gospel_truth", name = "Gospel of Truth",
                    period = "140-180 CE", icon = "✨", color = ApertureColors.Cyan,
                    summary = "A Valentinian meditation on the nature of ignorance, error, and return to the Father.",
                    keyTeachings = listOf("Error/ignorance is the root of suffering", "The Father seeks the lost through gnosis", "Awakening dissolves the nightmare"),
                    whatTheyBuried = "Sin isn't moral failing — it's ignorance. And ignorance is cured by knowledge, not confession.",
                    fullTextPreview = "The gospel of truth is joy for those who have received grace from the Father of truth...",
                    importance = TextImportance.IMPORTANT,
                    guideComment = "Valentinus almost became Pope. Imagine if he had. Different world.",
                    textUrl = "https://gnosis.org/naghamm/got.html",
                ),
                SacredText(
                    id = "nh_hypostasis", name = "Hypostasis of the Archons",
                    alternateNames = listOf("Reality of the Rulers"),
                    period = "3rd Century CE", icon = "👁️", color = ApertureColors.Red,
                    summary = "The nature and origin of the rulers (archons) who control this reality.",
                    keyTeachings = listOf("The archons rule through ignorance", "They create systems of control", "The divine feminine (Sophia) is the key to liberation"),
                    whatTheyBuried = "A systematic analysis of how spiritual control systems operate — still relevant today.",
                    fullTextPreview = "On account of the reality of the authorities, inspired by the spirit of the father of truth...",
                    importance = TextImportance.IMPORTANT,
                    guideComment = "Read this and then watch the news. Same playbook. Literally.",
                    textUrl = "https://gnosis.org/naghamm/hypostas.html",
                ),
                SacredText(
                    id = "nh_thunder", name = "Thunder, Perfect Mind",
                    period = "2nd-3rd Century CE", icon = "⚡", color = ApertureColors.Violet,
                    summary = "A divine feminine voice speaks in paradoxes, claiming to be all opposites simultaneously.",
                    keyTeachings = listOf("I am the first and the last", "I am the honored and the scorned", "Unity transcends all opposites"),
                    whatTheyBuried = "The divine feminine speaking with absolute authority. Not Mary, not Eve — the feminine face of God itself.",
                    fullTextPreview = "I was sent forth from the power, and I have come to those who reflect upon me...",
                    importance = TextImportance.RECOMMENDED,
                    guideComment = "This is what the divine feminine sounds like when she's not filtered through patriarchy. Raw power.",
                    textUrl = "https://gnosis.org/naghamm/thunder.html",
                ),
            ),
        ),

        // ── 2. PRESERVED BY ENEMIES ─────────────────────
        TextTradition(
            id = "trad_preserved",
            name = "Preserved By Enemies",
            subtitle = "Texts that survived through condemnation",
            icon = "🔥", color = ApertureColors.Red,
            period = "2nd-5th Century CE",
            description = "Ironically, some Gnostic teachings survived because Church Fathers quoted them extensively while arguing against them. Irenaeus, Hippolytus, and others preserved what they tried to destroy.",
            significance = "The heresy hunters accidentally became archivists. Every text they quoted to condemn became a surviving fragment.",
            guideComment = "They wrote entire books explaining why these ideas were dangerous. In doing so, they preserved the ideas. Comedy gold.",
            texts = listOf(
                SacredText(
                    id = "pe_gospel_mary", name = "Gospel of Mary Magdalene",
                    period = "2nd Century CE", icon = "🌹", color = ApertureColors.Violet,
                    summary = "Mary as Jesus's closest disciple, receiving private teachings the men didn't get.",
                    keyTeachings = listOf("Ascent through layers of ignorance", "There is no sin — only missing the mark", "The feminine as primary spiritual authority"),
                    whatTheyBuried = "Feminine spiritual leadership. Mary as the one who understood, not Peter.",
                    fullTextPreview = "Will matter then be destroyed or not? The Savior said: All nature, all formations, all creatures exist in and with one another...",
                    importance = TextImportance.ESSENTIAL,
                    guideComment = "Peter was jealous. 2000 years of patriarchy because one guy couldn't handle it.",
                    textUrl = "https://gnosis.org/library/marygosp.htm",
                ),
                SacredText(
                    id = "pe_gospel_judas", name = "Gospel of Judas",
                    period = "2nd Century CE", icon = "🗝️", color = ApertureColors.Red,
                    summary = "Judas as the only disciple who truly understood — the 'betrayal' as the highest service.",
                    keyTeachings = listOf("Judas understood what others couldn't", "The material body is a prison", "True service sometimes looks like betrayal"),
                    whatTheyBuried = "The entire guilt-redemption narrative. No betrayal = no guilt = no need for Church absolution.",
                    fullTextPreview = "The secret account of the revelation that Jesus spoke in conversation with Judas Iscariot...",
                    importance = TextImportance.IMPORTANT,
                    guideComment = "The most hated figure in Christianity might have been the only one who got it.",
                    textUrl = "https://gnosis.org/library/judas.htm",
                ),
            ),
        ),

        // ── 3. VALENTINIAN ──────────────────────────────
        TextTradition(
            id = "trad_valentinian",
            name = "Valentinian School",
            subtitle = "The Gnostics who almost became orthodox",
            icon = "💎", color = ApertureColors.Cyan,
            period = "2nd-3rd Century CE",
            description = "Valentinus was the most influential Gnostic teacher and nearly became Bishop of Rome. His school taught that salvation comes through gnosis — experiential knowing of your divine origin.",
            significance = "Valentinian Christianity was the most sophisticated alternative to what became orthodoxy. It lost not because it was wrong, but because it was uncontrollable.",
            guideComment = "Valentinus almost became Pope. If he had, Christianity would teach self-knowledge instead of obedience.",
            texts = listOf(
                SacredText(
                    id = "val_philip", name = "Gospel of Philip",
                    period = "2nd-3rd Century CE", icon = "💍", color = ApertureColors.Cyan,
                    summary = "Sacramental theology centered on the Bridal Chamber — inner union of masculine and feminine.",
                    keyTeachings = listOf("Names are deceptive tools", "The Bridal Chamber is inner union", "Truth cannot be received through words alone"),
                    whatTheyBuried = "You can achieve divine union within yourself. No priest needed.",
                    fullTextPreview = "A Hebrew makes another Hebrew, and such a person is called 'proselyte.' But a proselyte does not make another proselyte...",
                    importance = TextImportance.IMPORTANT,
                    guideComment = "'Names given to the worldly are very deceptive.' Think about that every time someone labels you.",
                    textUrl = "https://gnosis.org/naghamm/gop.html",
                ),
                SacredText(
                    id = "val_treatise_resurrection", name = "Treatise on Resurrection",
                    period = "2nd Century CE", icon = "🔄", color = ApertureColors.Gold,
                    summary = "Resurrection is not a future event — it's a present-tense awakening from the sleep of ignorance.",
                    keyTeachings = listOf("Resurrection is NOW, not after death", "The world is an illusion", "Awakening is the true resurrection"),
                    whatTheyBuried = "If resurrection happens while alive, you don't need to die to be saved. The afterlife promise loses its power.",
                    fullTextPreview = "Some there are, my son Rheginos, who want to learn many things. They have this goal when they are occupied with questions...",
                    importance = TextImportance.RECOMMENDED,
                    guideComment = "Resurrection isn't waiting for you to die. It's waiting for you to wake up. Right now.",
                    textUrl = "https://gnosis.org/naghamm/res.html",
                ),
            ),
        ),

        // ── 4. HERMETIC ─────────────────────────────────
        TextTradition(
            id = "trad_hermetic",
            name = "Hermetic Tradition",
            subtitle = "The Alexandria bridge",
            icon = "⚗️", color = ApertureColors.Gold,
            period = "1st-3rd Century CE",
            description = "The Hermetic texts emerged from the same Alexandrian melting pot as Gnosticism. Attributed to Hermes Trismegistus, they synthesize Egyptian, Greek, and early Christian wisdom into a coherent map of reality.",
            significance = "The bridge between Egyptian mystery schools and Western esotericism. 'As above, so below' comes from here.",
            guideComment = "Hermeticism is where Egypt, Greece, and Christianity had a secret meeting. The minutes survived.",
            texts = listOf(
                SacredText(
                    id = "herm_corpus", name = "Corpus Hermeticum",
                    period = "1st-3rd Century CE", icon = "📜", color = ApertureColors.Gold,
                    summary = "17 treatises on the nature of reality, mind, and the divine. The foundation of Western esotericism.",
                    keyTeachings = listOf("As above, so below", "Mind is the creator of reality", "The All is mental — the universe is consciousness"),
                    whatTheyBuried = "That consciousness creates reality. That you are a miniature universe. That 'God' is within and without simultaneously.",
                    fullTextPreview = "Once, when thought came to me of the things that are and my thinking soared high...",
                    importance = TextImportance.ESSENTIAL,
                    guideComment = "'As above, so below.' Three words that explain everything. They built entire religions to hide this.",
                    textUrl = "https://gnosis.org/library/hermet.htm",
                ),
            ),
        ),

        // ── 5. ENOCHIAN ─────────────────────────────────
        TextTradition(
            id = "trad_enochian",
            name = "Enochian Literature",
            subtitle = "The books they almost kept",
            icon = "👼", color = ApertureColors.Blue,
            period = "3rd Century BCE - 1st Century CE",
            description = "The Book of Enoch was widely read by early Christians and is still canon in the Ethiopian Church. It describes the Watchers (fallen angels), the corruption of humanity, and cosmic secrets.",
            significance = "Jude quotes Enoch in the New Testament. It was canon, then it wasn't. The decision was political, not theological.",
            guideComment = "Enoch is still in the Ethiopian Bible. Different continent, different politics, different canon. Makes you think.",
            texts = listOf(
                SacredText(
                    id = "en_1enoch", name = "1 Enoch (Book of the Watchers)",
                    period = "3rd Century BCE", icon = "👁️", color = ApertureColors.Blue,
                    summary = "The Watchers descend, teach forbidden knowledge to humanity, and corrupt the world. Enoch ascends through the heavens.",
                    keyTeachings = listOf("Fallen beings taught humanity weapons and cosmetics", "The heavens have multiple levels", "Some knowledge was deliberately given too early"),
                    whatTheyBuried = "That the corruption of humanity might have come from above, not from human sin. Changes the entire narrative of blame.",
                    fullTextPreview = "The words of the blessing of Enoch, wherewith he blessed the elect and righteous...",
                    importance = TextImportance.IMPORTANT,
                    guideComment = "Jude 1:14 quotes Enoch directly. It's in the Bible. They just removed the source material.",
                ),
            ),
        ),

        // ── 6. SUMERIAN ─────────────────────────────────
        TextTradition(
            id = "trad_sumerian",
            name = "Sumerian & Mesopotamian",
            subtitle = "Before the Bible existed",
            icon = "🏛️", color = ApertureColors.Orange,
            period = "3000-500 BCE",
            description = "The oldest written stories in human history. The flood narrative, the creation of humans, the descent to the underworld — all appeared here thousands of years before Genesis.",
            significance = "The Bible didn't invent these stories. It inherited them. Understanding the originals changes everything about how you read the 'copies.'",
            guideComment = "Genesis is a remix. The original tracks are Sumerian. Once you hear the originals, you can't unhear them.",
            texts = listOf(
                SacredText(
                    id = "sum_gilgamesh", name = "Epic of Gilgamesh",
                    period = "2100-1200 BCE", icon = "🗡️", color = ApertureColors.Orange,
                    summary = "The world's oldest literary work. Contains the original flood narrative, the quest for immortality, and the nature of consciousness.",
                    keyTeachings = listOf("The flood story predates Noah by 1000+ years", "Immortality is earned through legacy, not prayer", "The gods created humanity to serve them"),
                    whatTheyBuried = "That the Genesis flood story was borrowed. That the 'original' isn't original.",
                    fullTextPreview = "He who saw the Deep, the country's foundation, who knew the proper ways, was wise in all matters...",
                    importance = TextImportance.IMPORTANT,
                    guideComment = "Noah's flood? Utnapishtim did it first. By about a thousand years. Awkward.",
                ),
                SacredText(
                    id = "sum_inanna", name = "Descent of Inanna",
                    period = "1900-1600 BCE", icon = "🌙", color = ApertureColors.Violet,
                    summary = "The goddess Inanna descends through 7 gates to the underworld, dying and rising again. The original death-and-resurrection pattern.",
                    keyTeachings = listOf("7 gates = 7 layers of identity stripped", "Death and resurrection as consciousness technology", "The feminine divine descends and ascends"),
                    whatTheyBuried = "The death-and-resurrection pattern existed 2000 years before Jesus. It's a consciousness technology, not a one-time historical event.",
                    fullTextPreview = "From the Great Above she opened her ear to the Great Below. From the Great Above the goddess opened her ear to the Great Below...",
                    importance = TextImportance.RECOMMENDED,
                    guideComment = "Inanna died and rose 2000 years before Jesus. Same pattern. Same technology. Different name.",
                ),
            ),
        ),

        // ── 7. MANDAEAN ─────────────────────────────────
        TextTradition(
            id = "trad_mandaean",
            name = "Mandaean Texts",
            subtitle = "The living Gnostic tradition",
            icon = "💧", color = ApertureColors.Cyan,
            period = "1st Century CE - Present",
            description = "The Mandaeans are the ONLY surviving Gnostic religion. Still practiced today in Iraq and Iran. They revere John the Baptist (not Jesus) and have maintained continuous Gnostic practice for 2000 years.",
            significance = "Living proof that Gnosticism wasn't a 'heresy' — it was a legitimate tradition that survived where it wasn't persecuted by Rome.",
            guideComment = "There are people alive TODAY practicing Gnostic religion. 2000 years of unbroken tradition. They just weren't under Rome's boot.",
            texts = listOf(
                SacredText(
                    id = "man_ginza", name = "Ginza Rabba",
                    alternateNames = listOf("Great Treasure", "Book of Adam"),
                    period = "2nd-3rd Century CE (compiled)", icon = "💧", color = ApertureColors.Cyan,
                    summary = "The primary scripture of the Mandaean religion. Contains creation myths, ethical teachings, and the journey of the soul.",
                    keyTeachings = listOf("John the Baptist as primary prophet (not Jesus)", "Baptism as continual practice", "The soul's journey through the realms"),
                    whatTheyBuried = "That an entire religion exists that reveres John over Jesus. That Gnosticism didn't die — it was just driven underground.",
                    fullTextPreview = "In the name of the Great Life, the sublime light be praised...",
                    importance = TextImportance.RECOMMENDED,
                    guideComment = "An entire living religion that says John was the one. Still here. Still practicing. Still ignored by mainstream scholarship.",
                    textUrl = "https://gnosis.org/library/ginza.htm",
                ),
            ),
        ),
    )
}
