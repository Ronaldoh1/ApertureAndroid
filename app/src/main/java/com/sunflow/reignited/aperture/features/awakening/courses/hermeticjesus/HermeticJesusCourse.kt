package com.sunflow.reignited.aperture.features.awakening.courses.hermeticjesus
import com.sunflow.reignited.aperture.features.awakening.courses.generic.*
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors

fun hermeticJesusCourse() = GenericCourseData(
    id = "hermetic_jesus", title = "The Hermetic Jesus", subtitle = "Christ as Consciousness Teacher",
    icon = "\uD83D\uDD3A", accentColor = ApertureColors.Violet,
    lessons = listOf(
        GenericLesson("Jesus the Hermeticist", "The Egyptian connection", "Where was Jesus for 18 years? Bible is silent from age 12 to 30.\n\nAlexandria, Egypt was the intellectual center \u2014 home to the Great Library and Hermetic tradition.\n\nJesus's teachings align with Hermetic principles:\n'The Kingdom is within you' (Luke 17:21) = MENTALISM\n'As you sow, so shall you reap' = CAUSE AND EFFECT\n'Judge not, lest ye be judged' = CORRESPONDENCE\nFaith moving mountains = VIBRATION\n\nHe was democratizing esoteric knowledge.", "Jesus's teachings align perfectly with Hermetic principles."),
        GenericLesson("Miracles as Technology", "Consciousness physics", "WATER TO WINE: Hermetic VIBRATION.\nHEALING: Hermetic MENTALISM. Every placebo study confirms this.\nWALKING ON WATER: MENTALISM + VIBRATION.\nMULTIPLYING LOAVES: Consciousness outside scarcity.\n\nJesus said: 'You will do even greater things.' (John 14:12)\n\nThe church turned this into worship. Jesus intended instruction.", "Miracles demonstrate consciousness physics \u2014 instruction, not worship."),
        GenericLesson("Parables as Hermetic Code", "Hidden teachings in plain sight", "MUSTARD SEED: The divine spark (smallest seed) contains cosmic consciousness (largest plant).\n\nPEARL OF GREAT PRICE: When you recognize gnosis, everything else is secondary.\n\nTHE TALENTS: The divine spark must be USED and DEVELOPED. Bury it in distraction, you lose access.", "Parables encode Hermetic teaching in plain sight."),
        GenericLesson("Christ Consciousness vs Christianity", "The teaching vs the institution", "CHRIST CONSCIOUSNESS:\n\u2022 Available to everyone\n\u2022 Direct experience (gnosis)\n\u2022 Kingdom within\n\u2022 You will do greater things\n\u2022 No intermediary\n\u2022 Love is the frequency\n\nCHRISTIANITY (institution):\n\u2022 Only through Jesus/church\n\u2022 Faith (belief without evidence)\n\u2022 Kingdom in heaven after death\n\u2022 Only Jesus could do this\n\u2022 You need a priest\n\u2022 Fear is the frequency\n\nOne is technology. The other hijacked it.", "Christ consciousness is technology; institutional Christianity opposes it.")
    ),
    quiz = listOf(
        CourseQuizQuestion("Where might Jesus have spent his 'missing years'?", listOf("Rome","Egypt, in mystery schools","Heaven","India only"), 1, "Multiple traditions place Jesus in Alexandria."),
        CourseQuizQuestion("'You will do greater things' means:", listOf("Only he could do miracles","Awakened consciousness can do what he demonstrated","Worship harder","Build bigger churches"), 1, "Jesus gave instruction, not demands for worship."),
        CourseQuizQuestion("Christ consciousness vs Christianity:", listOf("They are the same","Christ consciousness is technology; Christianity hijacked it","Christianity came first","Neither is real"), 1, "One is technology, the other is a control system.")
    )
)
