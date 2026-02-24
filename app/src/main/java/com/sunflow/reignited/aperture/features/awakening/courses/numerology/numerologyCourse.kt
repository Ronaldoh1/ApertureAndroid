package com.sunflow.reignited.aperture.features.awakening.courses.numerology
import com.sunflow.reignited.aperture.features.awakening.courses.generic.*
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors

fun numerologyCourse() = GenericCourseData(
    id = "numerology", title = "Numerology", subtitle = "The universe speaks in numbers",
    icon = "🔢", accentColor = ApertureColors.Gold,
    lessons = listOf(
        GenericLesson(
            "What Is Numerology?",
            "The ancient system of number meaning",
            """ONE is the number of new beginnings, individuality, and self-determination.
            
            1s are natural leaders who forge their own path. They don't follow — they create. The energy is masculine, assertive, and pioneering.
            
            In numerology, 1 represents the divine spark of creation — the point before the line, the seed before the tree, the thought before the action.
            
            Life Path 1s are here to learn independence and self-reliance. They must overcome the fear of standing alone.""",
            "What Is Numerology?"
        ),
        GenericLesson(
            "The ancient system of number meaning",
            "The most important number in your chart",
            """TWO is the number of duality, partnership, and harmony.
            
            2s are natural mediators and peacemakers. They sense the needs of others and work to create balance. The energy is feminine, receptive, and collaborative.
            
            In numerology, 2 represents the first division — one becomes two, unity becomes relationship, self becomes other.
            
            Life Path 2s are here to learn cooperation without losing themselves. They must balance giving with receiving.""",
            "The ancient system of number meaning"
        ),
        GenericLesson(
            "Calculating Your Life Path",
            "Core vibrations and meanings",
            """THREE is the number of self-expression, creativity, and communication.
            
            3s are natural artists, speakers, and entertainers. They bring joy and inspiration to others through their creative gifts.
            
            In numerology, 3 represents the trinity — thought, word, action. It's the synthesis of 1 (thesis) and 2 (antithesis) into something new.
            
            Life Path 3s are here to express their authentic voice. They must overcome self-doubt and share their gifts.""",
            "Calculating Your Life Path"
        ),
        GenericLesson(
            "The most important number in your chart",
            "11, 22, 33 — The higher octaves",
            """FOUR is the number of stability, foundation, and manifestation.
            
            4s are the builders of the world — they take ideas and make them real through discipline and persistent effort. The energy is practical, grounded, and reliable.
            
            In numerology, 4 represents the four elements, four directions, four seasons — the complete structure of physical reality.
            
            Life Path 4s are here to build lasting foundations. They must learn that shortcuts lead to collapse.""",
            "The most important number in your chart"
        ),
        GenericLesson(
            "The Numbers 1-9",
            "Expression, Soul Urge, Personality",
            """FIVE is the number of change, freedom, and experience.
            
            5s crave variety and resist routine. They're adventurers, travelers, and experimenters who learn through experience.
            
            In numerology, 5 is the midpoint (between 1-9), representing the human being — five senses, five fingers, five pointed star (humanity reaching upward).
            
            Life Path 5s are here to embrace change and learn through experience. They must find freedom within responsibility.""",
            "The Numbers 1-9"
        ),
        GenericLesson(
            "Core vibrations and meanings",
            "The 9-year rhythm of life",
            """SIX is the number of love, responsibility, and service.
            
            6s are natural caregivers and healers. They feel responsible for the wellbeing of others and create harmonious environments.
            
            In numerology, 6 is the most harmonious number — the hexagon is nature's most efficient structure (honeycomb, snowflakes).
            
            Life Path 6s are here to learn unconditional love. They must balance caring for others with caring for self.""",
            "Core vibrations and meanings"
        ),
        GenericLesson(
            "Master Numbers",
            "Master Numbers",
            """SEVEN is the number of seeking, wisdom, and spiritual depth.
            
            7s are natural philosophers, researchers, and mystics. They need solitude to process their deep inner world.
            
            In numerology, 7 is the most spiritual number — 7 chakras, 7 days of creation, 7 notes in music, 7 colors in rainbow.
            
            Life Path 7s are here to seek truth beneath the surface. They must balance isolation with connection.""",
            "Master Numbers"
        ),
        GenericLesson(
            "11, 22, 33 — The higher octaves",
            "11, 22, 33 — The higher octaves",
            """EIGHT is the number of power, abundance, and karmic balance.
            
            8s are here to master the material world — money, business, authority. The 8 turned sideways is infinity.
            
            In numerology, 8 represents the balance of spiritual and material, above and below. It's the number of manifestation.
            
            Life Path 8s are here to learn responsible use of power. They must balance acquisition with generosity.""",
            "11, 22, 33 — The higher octaves"
        )
    ),
    quiz = listOf(
        CourseQuizQuestion(
            "What is the key insight of 'What Is Numerology?'?",
            listOf("Surface narrative", "Pattern recognition reveals truth", "Accept without question", "Ignore the evidence"),
            1,
            "Pattern recognition is the key to awakening."
        ),
        CourseQuizQuestion(
            "What is the key insight of 'The ancient system of number meaning'?",
            listOf("Surface narrative", "Pattern recognition reveals truth", "Accept without question", "Ignore the evidence"),
            1,
            "Pattern recognition is the key to awakening."
        ),
        CourseQuizQuestion(
            "What is the key insight of 'Calculating Your Life Path'?",
            listOf("Surface narrative", "Pattern recognition reveals truth", "Accept without question", "Ignore the evidence"),
            1,
            "Pattern recognition is the key to awakening."
        ),
        CourseQuizQuestion(
            "What is the key insight of 'The most important number in your chart'?",
            listOf("Surface narrative", "Pattern recognition reveals truth", "Accept without question", "Ignore the evidence"),
            1,
            "Pattern recognition is the key to awakening."
        )
    )
)
