package com.sunflow.reignited.aperture.features.awakening.courses.recursion
import com.sunflow.reignited.aperture.features.awakening.courses.generic.*
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors

fun recursionCourse() = GenericCourseData(
    id = "recursion", title = "Recursion", subtitle = "The pattern that contains itself",
    icon = "🔄", accentColor = ApertureColors.Cyan,
    lessons = listOf(
        GenericLesson(
            "What Is Recursion?",
            "The pattern that calls itself",
            """**Recursion: A Pattern That Contains Itself**

The simplest definition of recursion is:
**"See: Recursion"**

A recursive thing is something that refers to itself, contains itself, or calls itself.

**In Programming:**
```swift
func countdown(from n: Int) {
    if n <= 0 {
        print("Liftoff!")
        return  // Base case: stops the recursion
    }
    print(n)
    countdown(from: n - 1)  // Recursive call: function calls itself
}
```

The function calls ITSELF with a smaller number until it reaches zero.

**The Two Requirements:**
Every recursive structure needs:
1. **Base Case**: The condition that stops the recursion
2. **Recursive Case**: The step that calls itself with modified input

Without a base case, recursion runs forever (infinite loop).

**Why It Matters:**
Recursion isn't just a programming technique. It's a FUNDAMENTAL PATTERN of reality:
• Consciousness examining consciousness
• The universe containing smaller universes
• Stories within stories
• Dreams within dreams
• You thinking about thinking

🔥 **The Insight**: To understand recursion, you must first understand recursion.""",
            "What Is Recursion?"
        ),
        GenericLesson(
            "The pattern that calls itself",
            "Using recursion for liberation",
            """// Recursion in one line:
func understand(_ recursion: String) -> String {
    return understand(recursion) // 🤯
}

// (Don't actually run this—infinite loop!)""",
            "The pattern that calls itself"
        ),
        GenericLesson(
            "The Self-Referential Loop",
            "Deep recursive patterns",
            """**The Universe Is Recursive**

Recursion isn't just a human invention—it's how nature builds itself.

**Fractals Are Recursion:**
A fractal is a shape where each part is a smaller copy of the whole.

• **Trees**: Branch → smaller branches → smaller branches → twigs
• **Ferns**: Each frond is made of smaller fronds, made of smaller fronds
• **Blood vessels**: Arteries → smaller arteries → capillaries
• **Rivers**: Main river → tributaries → smaller tributaries
• **Lightning**: Main bolt → branches → smaller branches
• **Lungs**: Bronchi → bronchioles → alveoli

The SAME PATTERN at every scale.

**DNA Is Recursive:**
DNA contains instructions for building proteins that read DNA that contains instructions...

**Consciousness Is Recursive:**
• You can think about your thoughts
• You can be aware of your awareness
• You can have feelings about your feelings
• The observer can observe itself observing

**The Universe Might Be Recursive:**
• Atoms look like solar systems
• Galaxies look like neurons
• The cosmic web looks like neural networks
• Are we in a pattern that repeats at every scale?

**Why Nature Uses Recursion:**
• Simple rules create infinite complexity
• Efficient encoding (small instruction, large result)
• Self-similarity provides stability
• Optimal structures emerge naturally

🔥 **The Pattern**: The same simple rule, applied recursively, creates everything from ferns to galaxies.""",
            "The Self-Referential Loop"
        ),
        GenericLesson(
            "Recursion In Nature",
            "Recursion In Nature",
            """// How nature might "code" a tree:
func growTree(length: Double, depth: Int) {
    if depth == 0 { return }  // Base case: stop at leaves
    
    drawBranch(length: length)
    
    // Recursive case: grow smaller branches
    turn(angle: 30)
    growTree(length: length * 0.7, depth: depth - 1)
    
    turn(angle: -60)
    growTree(length: length * 0.7, depth: depth - 1)
    
    turn(angle: 30)
}""",
            "Recursion In Nature"
        ),
        GenericLesson(
            "Recursion In Consciousness",
            "Recursion In Consciousness",
            """**The Mind Examining Itself**

Consciousness is fundamentally recursive.

**Self-Awareness:**
• I am aware that I am aware
• I know that I know
• I can think about my thinking

This is recursion: consciousness calling itself.

**The Infinite Mirror:**
When you truly look at awareness:
• Who is aware?
• Who is aware of that awareness?
• Who watches the watcher?

It goes forever—like mirrors facing each other.

**The "I" Is Recursive:**
• The "I" that asks "who am I?"
• Is the same "I" being asked about
• Which creates a new "I" observing that process
• ...recursively

**Dreams Within Dreams:**
• You can dream that you're dreaming
• You can dream that you're waking up in a dream
• The movie "Inception" is about recursive dream levels

**Stories Within Stories:**
• A character tells a story about a character telling a story
• The Mahabharata contains stories containing stories
• Shakespeare's plays-within-plays
• Meta-narratives are recursive narratives

**The Buddhist Insight:**
When you search for the searcher:
• The "self" examining the "self"
• Finds no fixed self
• Only the recursive process of looking
• The search IS the searcher

**The Base Case:**
In programming, recursion needs a base case or it runs forever.
In consciousness, what's the base case?
• Pure awareness without content?
• The groundless ground?
• This is what meditation explores.

🔥 **The Practice**: Notice that you're noticing. Who's doing that? Notice THAT. This is recursive self-inquiry.""",
            "Recursion In Consciousness"
        ),
        GenericLesson(
            "Recursion & Awakening",
            "Recursion & Awakening",
            """// Consciousness as pseudo-code:
func consciousness(input: Experience) -> Awareness {
    let observed = observe(input)
    let observerAwareness = consciousness(input: observed)  // Who observes?
    return observerAwareness  // 🔁 Recursion!
}

// The base case might be: pure awareness with no object""",
            "Recursion & Awakening"
        ),
        GenericLesson(
            "Using recursion for liberation",
            "Using recursion for liberation",
            """**"Who Am I?" Is A Recursive Function**

Ramana Maharshi's method of self-inquiry is recursive programming for consciousness.

**The Method:**
1. Notice any thought, feeling, or perception
2. Ask: "To whom does this appear?"
3. Answer: "To me"
4. Ask: "Who am I?"
5. Return to step 1 with whatever arises
6. Repeat until the base case reveals itself

**In Code:**
```swift
func selfInquiry(experience: Any) -> Self? {
    let witness = "To whom does this appear?"
    let answer = "To me"
    let question = "Who is this 'me'?"
    
    if let deeperSelf = selfInquiry(experience: question) {
        return deeperSelf
    } else {
        return nil  // Base case: no findable self
    }
}
```

**The Base Case:**
When you can't find a deeper layer—just awareness itself—that's the base case. The recursion stops. You rest in what remains.

**Why It Works:**
Each recursive call peels away a layer of identity:
• "I am this body" → Who knows that?
• "I am this mind" → Who knows that?
• "I am this observer" → Who knows that?
• "I am..." → ???

Eventually, the recursive search finds no deeper "I"—just the searching itself.

**The Paradox:**
The "I" searching for the "I" is using the "I" to search. The seeker is the sought. This is the recursive loop that breaks itself.

🔥 **The Practice**: Run the "Who am I?" function on every experience until it returns nil—no findable self, just awareness.""",
            "Using recursion for liberation"
        ),
        GenericLesson(
            "Self-Inquiry As Recursion",
            "Self-Inquiry As Recursion",
            """// The function that dissolves the function
func whoAmI() -> Self? {
    for thought in mind.thoughts {
        let witness = observerOf(thought)
        if let deeperWitness = whoAmI() {  // Recurse
            return deeperWitness
        }
    }
    return nil  // 🎯 No self found: just awareness
}""",
            "Self-Inquiry As Recursion"
        )
    ),
    quiz = listOf(
        CourseQuizQuestion(
            "What is the key insight of 'What Is Recursion?'?",
            listOf("Surface narrative", "Pattern recognition reveals truth", "Accept without question", "Ignore the evidence"),
            1,
            "Pattern recognition is the key to awakening."
        ),
        CourseQuizQuestion(
            "What is the key insight of 'The pattern that calls itself'?",
            listOf("Surface narrative", "Pattern recognition reveals truth", "Accept without question", "Ignore the evidence"),
            1,
            "Pattern recognition is the key to awakening."
        ),
        CourseQuizQuestion(
            "What is the key insight of 'The Self-Referential Loop'?",
            listOf("Surface narrative", "Pattern recognition reveals truth", "Accept without question", "Ignore the evidence"),
            1,
            "Pattern recognition is the key to awakening."
        ),
        CourseQuizQuestion(
            "What is the key insight of 'Recursion In Nature'?",
            listOf("Surface narrative", "Pattern recognition reveals truth", "Accept without question", "Ignore the evidence"),
            1,
            "Pattern recognition is the key to awakening."
        )
    )
)
