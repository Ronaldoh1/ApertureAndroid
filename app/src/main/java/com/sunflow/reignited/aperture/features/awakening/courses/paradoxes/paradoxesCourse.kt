package com.sunflow.reignited.aperture.features.awakening.courses.paradoxes
import com.sunflow.reignited.aperture.features.awakening.courses.generic.*
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors

fun paradoxesCourse() = GenericCourseData(
    id = "paradoxes", title = "Reality Paradoxes", subtitle = "When logic meets its limits",
    icon = "♾️", accentColor = ApertureColors.Violet,
    lessons = listOf(
        GenericLesson(
            "The Grandfather Paradox",
            "The Grandfather Paradox",
            """**The Problem**
1. You travel back in time
2. You prevent your grandfather from meeting your grandmother
3. Your parent is never born
4. You are never born
5. You never travel back in time
6. Your grandfather DOES meet your grandmother
7. You ARE born
8. You travel back... (infinite loop)

**Possible Resolutions**

• **Novikov Self-Consistency**: The universe prevents paradoxes. Your attempt to kill your grandfather will always fail. Events conspire to maintain consistency.

• **Many-Worlds**: Killing your grandfather creates a branch. The "original you" came from a timeline where he lived. You continue in the new branch—but there's no paradox because there are two timelines.

• **Time is Immutable**: You can't change the past because you ALREADY didn't. Whatever you do in the past was always part of history.

🔥 **The Teaching**: Causality might be more flexible than we imagine. Or time travel might be impossible. Either way, our assumptions about cause-effect are challenged.""",
            "The Grandfather Paradox"
        ),
        GenericLesson(
            "The Bootstrap Paradox",
            "The Bootstrap Paradox",
            """**The Setup**
1. A future scientist discovers a mathematical theorem
2. They travel back in time and give it to their younger self
3. Young self grows up, "discovers" the theorem, travels back to give it to younger self
4. Question: Who INVENTED the theorem? No one. It exists in a causal loop.

**Real Example in Fiction**
In *Interstellar*, future humans create the tesseract that allows Cooper to send the data that allows humans to survive and become the future humans who create the tesseract.

**Why This Breaks Brains**
We assume every effect has a prior cause. The bootstrap paradox shows information or objects that are their OWN cause—they exist without origin.

**Possible Resolutions**
• **Information has no author**: Some patterns exist mathematically and get "discovered" rather than invented. The causal loop just accesses a platonic truth.
• **Closed timelike curves**: In certain spacetime geometries, effect-before-cause is consistent, not paradoxical.

🔥 **The Teaching**: Origins may be illusory. Some things might just BE, without beginning or cause.""",
            "The Bootstrap Paradox"
        ),
        GenericLesson(
            "Fermi's Paradox",
            "Fermi's Paradox",
            """**The Numbers**
• 200-400 billion stars in our galaxy
• Billions of galaxies in the observable universe
• The universe is 13.8 billion years old
• Life on Earth took ~4 billion years to produce technology

Even conservative estimates suggest intelligent civilizations should be EVERYWHERE. Space should be teeming with signals, artifacts, visitors.

**Yet: Silence.**

**Possible Explanations**

1. **We're Early**: We're among the first technological civilizations. Others haven't emerged yet.

2. **Great Filter**: Something prevents civilizations from becoming space-faring. Either behind us (life is rare) or ahead (civilizations destroy themselves).

3. **Zoo Hypothesis**: They're watching us but not interfering. Earth is a nature preserve.

4. **Dark Forest Theory**: Civilizations hide because revealing yourself gets you destroyed by paranoid aliens.

5. **Simulation**: We're in a simulation without other civilizations rendered.

6. **They're Already Here**: UFO phenomena. But why no clear contact?

7. **Different Dimensions**: Advanced civilizations leave 3D space for higher dimensions.

🔥 **The Teaching**: Either we're alone (terrifying) or we're not (terrifying). The silence is data. What does it mean?""",
            "Fermi's Paradox"
        ),
        GenericLesson(
            "The Twin Paradox",
            "The Twin Paradox",
            """**The Setup**
• Twin A stays on Earth
• Twin B travels to a distant star at 0.99c (99% speed of light) and returns
• For Twin B: 2 years pass
• For Twin A: 14 years pass

Twin B is now YOUNGER than their twin. Not perception—actual biological aging difference.

**Why It's Paradoxical**
Relativity says motion is relative. From Twin B's perspective, Earth moved away and returned. Shouldn't Twin A be younger?

**Resolution**
The situation isn't symmetric. Twin B ACCELERATED—turned around. Acceleration is absolute, not relative. The accelerating twin ages less.

**This Is Real**
GPS satellites experience time dilation. Without corrections, GPS would drift by kilometers per day. Astronauts age microscopically slower.

🔥 **The Teaching**: Time is not absolute. Your experience of time depends on your motion through space. Reality is stranger than common sense suggests.""",
            "The Twin Paradox"
        ),
        GenericLesson(
            "Schrödinger's Cat",
            "Schrödinger's Cat",
            """**The Thought Experiment**
• A cat is in a sealed box
• A radioactive atom has 50% chance of decaying in one hour
• If it decays, it triggers poison that kills the cat
• Quantum mechanics says the atom is in superposition (decayed AND not decayed)
• Is the cat alive AND dead until we open the box?

**The Point**
Schrödinger designed this to show quantum mechanics leads to absurd conclusions when applied to macro objects. But does it?

**Decoherence**
Interactions with the environment cause rapid "collapse" of superposition. The cat's own atoms act as "observers." Macro superposition is nearly impossible to maintain.

**But Still...**
When DOES collapse happen? What counts as observation? A measuring device? A conscious observer? The air molecules?

🔥 **The Teaching**: At what point does possibility become actuality? The boundary between quantum weirdness and classical reality remains unclear. The cat represents the mystery of manifestation itself.""",
            "Schrödinger's Cat"
        ),
        GenericLesson(
            "Quantum Zeno Effect",
            "Quantum Zeno Effect",
            """**The Effect**
If you measure a quantum system frequently enough, you can prevent it from evolving. An unstable atom observed constantly will never decay.

This is experimentally verified.

**Why It Works**
Each measurement "resets" the wave function to its initial state. If you measure before it has time to evolve significantly, you keep collapsing it back.

**The Paradox**
• Does watching something hard enough stop it from happening?
• At what observation frequency does "Zeno freezing" occur?
• Does the universe need periods of "not being observed" to evolve?

**Real Applications**
Quantum computing uses this effect to protect quantum states from decoherence.

🔥 **The Teaching**: Attention itself may be a form of power. What you observe, you influence. Focus might literally stabilize reality.""",
            "Quantum Zeno Effect"
        ),
        GenericLesson(
            "The Liar's Paradox",
            "The Liar's Paradox",
            """**The Problem**
"This statement is false."

• If it's TRUE, then what it says is correct—so it's FALSE.
• If it's FALSE, then what it says is wrong—so it's TRUE.
• It can't be either without being both. It can't be both without being neither.

**Self-Reference Creates Loops**
The paradox arises from self-reference. The statement talks about itself. This creates a strange loop with no stable state.

**Historical Impact**
This simple paradox caused a crisis in mathematics. Bertrand Russell showed it undermines naive set theory. Kurt Gödel used related ideas to prove mathematics is inherently incomplete.

**Gödel's Incompleteness**
Any consistent mathematical system complex enough to include arithmetic contains true statements that cannot be proven within the system. Logic has inherent limits.

🔥 **The Teaching**: Language can construct sentences that have no truth value. Reality may contain statements that are neither true nor false. Some questions might be meaningless, not unanswerable.""",
            "The Liar's Paradox"
        ),
        GenericLesson(
            "Ship of Theseus",
            "Ship of Theseus",
            """**The Scenario**
Theseus has a ship. Over time, every plank, nail, and rope is replaced. Is the final ship the "same" ship as the original?

**Making It Worse**
What if someone collects all the old parts and rebuilds the original? Now there are TWO ships. Which is "really" the Ship of Theseus?

**Why This Matters for YOU**
Your body replaces almost all its atoms every 7 years. Your memories change with each recall. Your personality evolves. Your beliefs shift.

Are you the "same person" you were at age 5? What makes you YOU?

**Possible Answers**
• **Continuity**: Identity is about continuity of form/function, not specific parts.
• **Pattern**: You're a pattern that persists while components change.
• **No Self**: There is no persistent "self"—just a narrative we tell.
• **Illusion**: Identity is a useful fiction, not a truth.

🔥 **The Teaching**: The "you" that fears death may not exist in the way you think. What dies if "you" are already constantly changing?""",
            "Ship of Theseus"
        )
    ),
    quiz = listOf(
        CourseQuizQuestion(
            "What is the key insight of 'The Grandfather Paradox'?",
            listOf("Surface narrative", "Pattern recognition reveals truth", "Accept without question", "Ignore the evidence"),
            1,
            "Pattern recognition is the key to awakening."
        ),
        CourseQuizQuestion(
            "What is the key insight of 'The Bootstrap Paradox'?",
            listOf("Surface narrative", "Pattern recognition reveals truth", "Accept without question", "Ignore the evidence"),
            1,
            "Pattern recognition is the key to awakening."
        ),
        CourseQuizQuestion(
            "What is the key insight of 'Fermi's Paradox'?",
            listOf("Surface narrative", "Pattern recognition reveals truth", "Accept without question", "Ignore the evidence"),
            1,
            "Pattern recognition is the key to awakening."
        ),
        CourseQuizQuestion(
            "What is the key insight of 'The Twin Paradox'?",
            listOf("Surface narrative", "Pattern recognition reveals truth", "Accept without question", "Ignore the evidence"),
            1,
            "Pattern recognition is the key to awakening."
        )
    )
)
