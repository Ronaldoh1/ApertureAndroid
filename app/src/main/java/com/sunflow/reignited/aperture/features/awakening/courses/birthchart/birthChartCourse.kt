package com.sunflow.reignited.aperture.features.awakening.courses.birthchart
import com.sunflow.reignited.aperture.features.awakening.courses.generic.*
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors

fun birthChartCourse() = GenericCourseData(
    id = "birth_chart", title = "Birth Chart", subtitle = "Your cosmic blueprint + calculator",
    icon = "🌟", accentColor = ApertureColors.Violet,
    lessons = listOf(
        GenericLesson(
            "What Is A Birth Chart?",
            "The cosmic snapshot of your birth",
            """**The Birth Chart Defined**

A birth chart (natal chart) is a map of where all the planets were at the EXACT moment you were born, as seen from your birth LOCATION.

It's like a cosmic photograph of the sky at your first breath.

**What You Need**
To calculate an accurate chart:
1. Birth DATE (month, day, year)
2. Birth TIME (as exact as possible)
3. Birth LOCATION (city, country)

Time and location matter because:
• The Ascendant (rising sign) changes every 2 hours
• The Moon changes signs every 2.5 days
• House positions depend on exact time and location

**What The Chart Shows**
• **Planets**: Different energies/drives in your psyche
• **Signs**: How those energies express
• **Houses**: In what life areas they manifest
• **Aspects**: How the energies interact with each other

**Not Fortune-Telling**
Astrology isn't about predicting specific events. It's a symbolic language for understanding psychological patterns, tendencies, and potentials.

Think of it as a user manual for your psyche—not a script for your life.

🔥 **Key Insight**: The chart shows tendencies, not destiny. You have free will within your cosmic pattern.""",
            "What Is A Birth Chart?"
        ),
        GenericLesson(
            "The cosmic snapshot of your birth",
            "Cosmic forces within you",
            """**Sun, Moon, and Rising: Your Core**

Most people only know their Sun sign. But you need all three for a basic picture.

**Sun Sign** ☉
• Your core identity, ego, conscious self
• What you're becoming, your life purpose
• "What sign are you?" = Sun sign
• Represents: The father, authority, vitality

**Moon Sign** ☽
• Your emotional nature, instincts, needs
• How you feel, react, nurture
• Your inner child, unconscious patterns
• Represents: The mother, emotions, intuition

**Rising Sign (Ascendant)** ⬆
• Your mask, first impression, appearance
• How others see you before they know you
• Your approach to new situations
• Represents: The persona, physical body, beginnings

**Example**
Sun in Leo: Core drive to shine, create, be recognized
Moon in Cancer: Emotional need for security, nurturing
Rising in Aries: Comes across as bold, direct, energetic

Same person might feel like a confident performer (Leo) who needs emotional safety (Cancer) and appears aggressive (Aries).

🔥 **Why This Matters**: "I'm a Scorpio but I don't relate" probably means your Moon or Rising tells a different story. The Sun is only part of you.""",
            "The cosmic snapshot of your birth"
        ),
        GenericLesson(
            "Your Cosmic Fingerprint",
            "How planets talk to each other",
            """**Life Areas**

The chart is divided into 12 houses, each governing a life domain:

**1st House** - Self, identity, appearance, beginnings
**2nd House** - Money, possessions, values, self-worth
**3rd House** - Communication, siblings, short trips, learning
**4th House** - Home, family, roots, private self
**5th House** - Creativity, romance, children, fun
**6th House** - Health, daily work, service, routines
**7th House** - Partnerships, marriage, contracts, open enemies
**8th House** - Death, transformation, shared resources, sex, occult
**9th House** - Travel, philosophy, higher education, publishing
**10th House** - Career, reputation, public image, authority
**11th House** - Friends, groups, hopes, humanitarian causes
**12th House** - Unconscious, isolation, spirituality, hidden enemies

**How It Works**
Planets in a house activate that life area. Saturn in 7th? Partnerships require work. Venus in 10th? Career involves beauty or diplomacy.

**Empty Houses**
Empty houses aren't "missing" anything. They're simply not where your main action is. Look to the ruling planet for clues.

🔥 **Application**: Find where your planets cluster. That's where your life energy concentrates.""",
            "Your Cosmic Fingerprint"
        ),
        GenericLesson(
            "The Three Big Ones",
            "The Three Big Ones",
            """**Fast-Moving Planets (Personal)**

These planets move quickly and represent individual traits:

**Sun** ☉
• Core identity, purpose, vitality
• Rules Leo
• Cycle: 1 year through zodiac
• In your chart: Where you shine

**Moon** ☽
• Emotions, instincts, needs
• Rules Cancer
• Cycle: 28 days
• In your chart: What you need to feel safe

**Mercury** ☿
• Mind, communication, learning
• Rules Gemini & Virgo
• Cycle: ~88 days
• In your chart: How you think and communicate

**Venus** ♀
• Love, beauty, values, pleasure
• Rules Taurus & Libra
• Cycle: ~225 days
• In your chart: What you love, how you attract

**Mars** ♂
• Action, desire, aggression, drive
• Rules Aries (& traditionally Scorpio)
• Cycle: ~2 years
• In your chart: How you fight and pursue

🔥 **Note**: These planets shape your personality directly. Everyone born the same week has similar Mercury/Venus/Mars positions—but different Moon and definitely different Rising.""",
            "The Three Big Ones"
        ),
        GenericLesson(
            "The 12 Houses",
            "The 12 Houses",
            """**Slow-Moving Planets (Generational)**

These planets move slowly and represent generational/collective themes:

**Jupiter** ♃
• Expansion, luck, philosophy, abundance
• Rules Sagittarius (& traditionally Pisces)
• Cycle: ~12 years
• In your chart: Where you grow and have luck

**Saturn** ♄
• Structure, limitation, karma, mastery
• Rules Capricorn (& traditionally Aquarius)
• Cycle: ~29 years
• In your chart: Where you face challenges and must mature

**Uranus** ♅
• Revolution, freedom, awakening, technology
• Rules Aquarius
• Cycle: ~84 years
• In your chart: Where you're unconventional, rebel

**Neptune** ♆
• Dreams, illusion, spirituality, dissolution
• Rules Pisces
• Cycle: ~165 years
• In your chart: Where you're idealistic or confused

**Pluto** ♇
• Transformation, power, death/rebirth, shadow
• Rules Scorpio
• Cycle: ~248 years
• In your chart: Where you undergo deep transformation

🔥 **Generational Markers**: Everyone born within a few years shares Uranus, Neptune, Pluto positions. These define generations: Pluto in Scorpio (1983-1995) are the "transformation generation."""",
            "The 12 Houses"
        ),
        GenericLesson(
            "The Planets",
            "The Planets",
            """**Zodiac Signs = HOW Planets Express**

Each sign is an archetype with distinct qualities:

**Fire Signs** (initiative, spirit)
• **Aries** ♈: Pioneer, warrior, leader
• **Leo** ♌: Performer, creator, king
• **Sagittarius** ♐: Explorer, philosopher, archer

**Earth Signs** (manifestation, material)
• **Taurus** ♉: Builder, sensualist, stabilizer
• **Virgo** ♍: Analyst, healer, perfectionist
• **Capricorn** ♑: Achiever, authority, master

**Air Signs** (intellect, connection)
• **Gemini** ♊: Communicator, trickster, twin
• **Libra** ♎: Harmonizer, diplomat, artist
• **Aquarius** ♒: Innovator, humanitarian, rebel

**Water Signs** (emotion, intuition)
• **Cancer** ♋: Nurturer, protector, mother
• **Scorpio** ♏: Transformer, detective, phoenix
• **Pisces** ♓: Mystic, healer, dreamer

**Modalities**
• Cardinal (Aries, Cancer, Libra, Cap): Initiates
• Fixed (Taurus, Leo, Scorpio, Aquarius): Sustains
• Mutable (Gemini, Virgo, Sag, Pisces): Adapts

🔥 **Application**: Mars in Aries = direct aggression. Mars in Pisces = passive aggression or spiritual warrior. Same planet, different expression.""",
            "The Planets"
        ),
        GenericLesson(
            "Cosmic forces within you",
            "Cosmic forces within you",
            """**Aspects = Planetary Conversations**

When planets form specific angles, they interact:

**Conjunction (0°)** ☌
• Planets merge, intensify each other
• Can be harmonious or tense depending on planets
• Example: Sun conjunct Moon = integrated personality

**Opposition (180°)** ☍
• Tension, awareness, projection
• Need to balance both sides
• Example: Mars opposite Saturn = drive vs restriction

**Trine (120°)** △
• Flow, ease, natural talent
• Can be taken for granted
• Example: Venus trine Jupiter = luck in love

**Square (90°)** □
• Friction, challenge, growth
• Requires effort, builds strength
• Example: Moon square Pluto = emotional intensity

**Sextile (60°)** ⚹
• Opportunity, mild harmony
• Requires action to activate
• Example: Mercury sextile Uranus = innovative thinking

**Orbs**
Aspects don't have to be exact. An "orb" of a few degrees still counts. Tighter orbs = stronger effects.

🔥 **Squares aren't bad**: They're where you grow. A chart with all trines might have ease but lacks drive to develop.""",
            "Cosmic forces within you"
        ),
        GenericLesson(
            "The Personal Planets",
            "The Personal Planets",
            """**The Art of Synthesis**

Reading a chart isn't just listing planets. It's seeing the whole pattern.

**Step 1: Get The Big Picture**
• Element balance (Fire/Earth/Air/Water)
• Modality balance (Cardinal/Fixed/Mutable)
• Hemisphere emphasis (upper/lower, left/right)
• Chart shape patterns

**Step 2: The Core Trinity**
• Sun sign, house, aspects
• Moon sign, house, aspects
• Rising sign, ruler, aspects

**Step 3: Find Standouts**
• Stelliums (3+ planets in one sign/house)
• Planets on angles (Ascendant, Midheaven)
• The most aspected planet
• Unaspected planets ("wild cards")

**Step 4: Tell The Story**
Weave it together. A Cancer Sun in the 10th house with Moon in Capricorn in the 4th suggests a career/home reversal—nurturing professionally, structured privately.

**Step 5: Current Transits**
Where are the planets NOW relative to your birth chart? This shows current themes.

🔥 **Remember**: The chart is a map, not a cage. It shows tendencies you can work with or against. Awareness is freedom.""",
            "The Personal Planets"
        )
    ),
    quiz = listOf(
        CourseQuizQuestion(
            "What is the key insight of 'What Is A Birth Chart?'?",
            listOf("Surface narrative", "Pattern recognition reveals truth", "Accept without question", "Ignore the evidence"),
            1,
            "Pattern recognition is the key to awakening."
        ),
        CourseQuizQuestion(
            "What is the key insight of 'The cosmic snapshot of your birth'?",
            listOf("Surface narrative", "Pattern recognition reveals truth", "Accept without question", "Ignore the evidence"),
            1,
            "Pattern recognition is the key to awakening."
        ),
        CourseQuizQuestion(
            "What is the key insight of 'Your Cosmic Fingerprint'?",
            listOf("Surface narrative", "Pattern recognition reveals truth", "Accept without question", "Ignore the evidence"),
            1,
            "Pattern recognition is the key to awakening."
        ),
        CourseQuizQuestion(
            "What is the key insight of 'The Three Big Ones'?",
            listOf("Surface narrative", "Pattern recognition reveals truth", "Accept without question", "Ignore the evidence"),
            1,
            "Pattern recognition is the key to awakening."
        )
    )
)
