package com.sunflow.reignited.aperture.features.awakening.courses.demiurge
import com.sunflow.reignited.aperture.features.awakening.courses.generic.*
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors

fun demiurgeCourse() = GenericCourseData(
    id = "demiurge", title = "The Demiurge", subtitle = "The False Creator God",
    icon = "\uD83C\uDFAD", accentColor = ApertureColors.Red,
    lessons = listOf(
        GenericLesson("The Gnostic Cosmology", "The hierarchy they never taught", "THE HIERARCHY:\n1. THE MONAD (The One, Source) \u2014 Pure consciousness\n2. THE PLEROMA \u2014 Spiritual fullness\n3. AEONS \u2014 Divine emanations\n4. SOPHIA (Wisdom) \u2014 Aeon whose fall creates the material world\n5. THE DEMIURGE (Yaldabaoth) \u2014 Born from Sophia's error. THINKS he is supreme.\n6. ARCHONS \u2014 The Demiurge's rulers\n7. THE MATERIAL WORLD \u2014 Created by an ignorant god\n\nThe God of the Old Testament \u2014 jealous, wrathful, demanding worship \u2014 is not the true God. He is the Demiurge.", "The Gnostic hierarchy reveals the Biblical God as the Demiurge."),
        GenericLesson("Yaldabaoth: The Blind God", "How the Demiurge was created", "Sophia attempts to emanate without her partner. The result is Yaldabaoth: born from divine energy but without full divine awareness.\n\nYaldabaoth declares: 'I am God and there is no other God beside me.'\n\nSound familiar? 'I am the LORD thy God. Thou shalt have no other gods before me.'\n\nA truly supreme being would not NEED to demand worship or fear competition. The Monad does not demand. It simply IS.", "A truly supreme God would not need to demand worship."),
        GenericLesson("The Archons", "Guards of the prison", "The Demiurge creates Archons \u2014 rulers of the material realm:\n\u2022 Religion that keeps you looking outside for God\n\u2022 Government that keeps you dependent\n\u2022 Education that keeps you inside the box\n\u2022 Media that shapes perception\n\u2022 Finance that keeps you in debt\n\nArchons cannot CREATE \u2014 they can only imitate and distort.\n\nGNOSIS (direct knowing) is the key that unlocks the prison.", "Archons represent any system keeping you from your divine nature."),
        GenericLesson("Sophia's Redemption", "The divine feminine reclaims", "Sophia embeds a divine spark in humanity \u2014 a piece of the Pleroma's light hidden within the material prison.\n\nThis is the part of you that feels something is wrong. The part that questions authority. The part that knows there is more.\n\nSOPHIA'S PLAN:\n1. Embed divine sparks in consciousness\n2. Send messengers to remind sparks\n3. Sparks awaken through gnosis\n4. Awakened sparks ascend\n5. Return to the Pleroma", "Sophia embedded divine sparks as the escape key from the prison."),
        GenericLesson("The Dragon Ball Connection", "Goku, Zeno, and the Gnostic map", "ZENO (Omni-King) = THE MONAD\nGRAND PRIEST = FIRST EMANATION\nANGELS (Whis, Vados) = AEONS\nGODS OF DESTRUCTION (Beerus) = ARCHONS\nGOKU'S JOURNEY = GNOSIS\n\nUltra Instinct = Pure gnosis. The body moves without the mind interfering. Direct knowing, not thinking.\n\nAkira Toriyama encoded spiritual truth in a martial arts anime.", "Dragon Ball Super maps perfectly to Gnostic cosmology.")
    ),
    quiz = listOf(
        CourseQuizQuestion("Who is the Monad?", listOf("The God of the Bible","The true ultimate source above all","An angel","A prophet"), 1, "The Monad is the absolute source."),
        CourseQuizQuestion("Why does the Demiurge say 'I am God and no other'?", listOf("It is true","To test humanity","He cannot perceive the Monad above him","Out of love"), 2, "Yaldabaoth is blind to higher reality."),
        CourseQuizQuestion("What is gnosis?", listOf("Blind faith","Church membership","Direct experiential knowing","Reading scripture"), 2, "Gnosis is direct knowing."),
        CourseQuizQuestion("In Dragon Ball Super, who maps to the Monad?", listOf("Goku","Beerus","Zeno","Frieza"), 2, "Zeno is the supreme being above all.")
    )
)
