package com.sunflow.reignited.aperture.features.awakening.courses.templeacoustics
import com.sunflow.reignited.aperture.features.awakening.courses.generic.*
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors

fun templeAcousticsCourse() = GenericCourseData(
    id = "temple_acoustics", title = "Temple Acoustics", subtitle = "Sound Architecture of the Sacred",
    icon = "\uD83D\uDD0A", accentColor = ApertureColors.Orange,
    lessons = listOf(
        GenericLesson("The 111 Hz Phenomenon", "Frequency encoded in stone", "2008: Researchers found the Hal Saflieni Hypogeum in Malta resonates at exactly 111 Hz. At 111 Hz, the prefrontal cortex deactivates and the brain shifts into deep meditation.\n\nHal Saflieni (Malta): 111 Hz\nNewgrange (Ireland): 110-112 Hz\nGreat Pyramid (Egypt): 111 Hz range\n\nDifferent cultures, different continents, same frequency.", "Ancient temples worldwide converge on 111 Hz."),
        GenericLesson("The Solfeggio Scale", "Sacred frequencies", "174 Hz \u2014 Pain reduction\n285 Hz \u2014 Cellular regeneration\n396 Hz \u2014 Liberation from fear (Root)\n417 Hz \u2014 Facilitating change (Sacral)\n528 Hz \u2014 'The Love Frequency' (Solar plexus)\n639 Hz \u2014 Harmonizing relationships (Heart)\n741 Hz \u2014 Awakening intuition (Throat)\n852 Hz \u2014 Spiritual order (Third eye)\n963 Hz \u2014 Divine connection (Crown)\n\nEach reduces to 3, 6, or 9. Tesla: 'If you knew the magnificence of 3, 6, and 9...'", "The Solfeggio frequencies align with energy centers."),
        GenericLesson("Sacred Architecture as Sound Tech", "How geometry creates resonance", "THE GREAT PYRAMID: Dimensions create harmonic ratios. Sarcophagus resonates ~438 Hz.\nNEWGRANGE: 5,000-year-old tomb. Resonates 110-112 Hz.\nTHE HYPOGEUM: 'Oracle Room' niche amplifies the voice.\nGOTHIC CATHEDRALS: Vaulted ceilings for natural reverberation.\n\nSacred buildings were acoustic instruments.", "Ancient sacred buildings were acoustic instruments."),
        GenericLesson("Om, Schumann, and Earth's Heartbeat", "The frequency that connects everything", "SCHUMANN RESONANCE: Earth's electromagnetic cavity resonates at 7.83 Hz \u2014 alpha brainwaves.\n\nOM: Fundamental frequency ~136 Hz \u2014 32nd octave of Earth's year.\n\nCYMATICS: Different frequencies create distinct geometric patterns in water. Sacred frequencies create sacred geometry.\n\nYour body is 60% water. Sound restructures the water in your body.", "The Schumann Resonance is Earth's heartbeat \u2014 Om tunes you to it.")
    ),
    quiz = listOf(
        CourseQuizQuestion("What frequency do ancient temples converge on?", listOf("440 Hz","111 Hz","60 Hz","1000 Hz"), 1, "Different cultures, same 111 Hz resonance."),
        CourseQuizQuestion("What is 528 Hz known as?", listOf("Fear frequency","Love frequency","Silence frequency","Chaos frequency"), 1, "528 Hz is the 'Love frequency.'"),
        CourseQuizQuestion("What is the Schumann Resonance?", listOf("Musical scale","Earth's electromagnetic heartbeat at 7.83 Hz","A drum","Meditation technique"), 1, "Earth's electromagnetic pulse at 7.83 Hz.")
    )
)
