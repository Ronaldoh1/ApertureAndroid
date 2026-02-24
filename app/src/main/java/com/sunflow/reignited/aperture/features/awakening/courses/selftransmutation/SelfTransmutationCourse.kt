package com.sunflow.reignited.aperture.features.awakening.courses.selftransmutation
import com.sunflow.reignited.aperture.features.awakening.courses.generic.*
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors

fun selfTransmutationCourse() = GenericCourseData(
    id = "self_transmutation", title = "Self-Transmutation", subtitle = "The Alchemy of Consciousness",
    icon = "\u2697\uFE0F", accentColor = ApertureColors.Cyan,
    lessons = listOf(
        GenericLesson("Solve et Coagula", "Dissolve and recombine", "The alchemists encoded consciousness transformation.\n\nSOLVE: Break down conditioned beliefs, dissolve ego, face shadow.\nCOAGULA: Rebuild from authentic foundation, integrate, forge new identity.\n\nTHE 4 STAGES:\n1. NIGREDO (Blackening): Dark night. Everything falls apart.\n2. ALBEDO (Whitening): Purification. Clarity from chaos.\n3. CITRINITAS (Yellowing): Dawn. Wisdom integrates.\n4. RUBEDO (Reddening): Philosopher's Stone. Complete transformation.", "Alchemy encoded consciousness transformation \u2014 the 4 stages."),
        GenericLesson("The Chemical Wedding", "Union of opposites", "MASCULINE + FEMININE: Logic and intuition.\nCONSCIOUS + UNCONSCIOUS: Jung's individuation.\nSPIRIT + MATTER: Divine spark in physical form.\nLIGHT + SHADOW: Not destroying but integrating.\n\nThe Philosopher's Stone is not a substance. It is the state of complete integration. You do not FIND the stone. You BECOME it.", "The Chemical Wedding is integration of all opposites within."),
        GenericLesson("Jesus as Master Alchemist", "The alchemical process demonstrated", "BAPTISM = First solve (dissolution of old self)\n40 DAYS IN DESERT = Nigredo (facing temptation)\nMIRACLES = Higher frequency demonstrations\nCRUCIFIXION = Ultimate solve (dissolution of physical form)\nRESURRECTION = Ultimate coagula (reconstitution at higher level)\nASCENSION = Completed work\n\nJesus said: 'You will do even greater things.' (John 14:12)", "Jesus demonstrated the alchemical process \u2014 crucifixion is solve, resurrection is coagula."),
        GenericLesson("Your Transmutation Practice", "Daily alchemy", "DAILY NIGREDO (5 min morning): Sit with discomfort. WITNESS it.\nDAILY ALBEDO (throughout day): What is authentic? What is conditioned?\nDAILY CITRINITAS (evening): What wisdom emerged? What pattern recognized?\nDAILY RUBEDO (integration): Act from your whole being.\n\nAwareness + Acceptance + Action = Transformation\n\nThis is the Great Work. Start now.", "Daily alchemy: Nigredo, Albedo, Citrinitas, Rubedo.")
    ),
    quiz = listOf(
        CourseQuizQuestion("'Solve et Coagula' means:", listOf("Solve the problem","Dissolve and recombine","Solve and calculate","Find the solution"), 1, "Dissolve old patterns, rebuild at higher level."),
        CourseQuizQuestion("What is Nigredo?", listOf("A type of gold","The dark night \u2014 dissolution of old identity","Meditation","A disease"), 1, "Nigredo is the necessary darkness."),
        CourseQuizQuestion("The crucifixion in alchemy represents:", listOf("God's punishment","The ultimate dissolution (solve)","Historical event only","End of consciousness"), 1, "Crucifixion = ultimate solve.")
    )
)
