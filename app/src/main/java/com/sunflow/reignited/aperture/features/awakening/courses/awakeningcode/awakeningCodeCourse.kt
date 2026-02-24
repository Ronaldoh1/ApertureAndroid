package com.sunflow.reignited.aperture.features.awakening.courses.awakeningcode
import com.sunflow.reignited.aperture.features.awakening.courses.generic.*
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors

fun awakeningCodeCourse() = GenericCourseData(
    id = "awakening_code", title = "Awakening Through Code", subtitle = "Swift as spiritual practice",
    icon = "💻", accentColor = ApertureColors.Cyan,
    lessons = listOf(
        GenericLesson(
            "Consciousness As Code",
            "Seeing reality through the programming lens",
            """**The Programmer's Insight**

As a developer, you understand something that most people don't:

**Everything is instructions being executed.**

Think about it:
• DNA is code that builds bodies
• Physics laws are the "rules" of the simulation
• Evolution is an optimization algorithm
• Your brain is wetware running consciousness.app

**Swift Metaphor:**
```swift
struct Universe {
    let physicsEngine: Laws
    let initialConditions: BigBang
    
    func run() {
        while true {
            for particle in allParticles {
                particle.applyPhysics(physicsEngine)
            }
            tick()  // Time advances
        }
    }
}
```

**The Insight:**
If you can build simulations, why couldn't something build THIS simulation?

**The Question:**
When you write code, you create worlds. Entities in your code don't know they're in code. They think their reality is "real."

What if...?

🔥 **The Developer's Advantage**: You already understand that reality can be constructed from rules and data. That's halfway to seeing through the construct.""",
            "Reality as executable instructions"
        ),
        GenericLesson(
            "Seeing reality through the programming lens",
            "Language features as awakening metaphors",
            """// Is reality a simulation?
protocol Reality {
    var rules: [Law] { get }
    var entities: [Entity] { get }
    func simulate() -> Experience
}

struct OurUniverse: Reality {
    let rules = PhysicsLaws.standard
    var entities: [Entity] = []
    
    func simulate() -> Experience {
        // 13.8 billion years of runtime...
        // ...leads to you reading this code
        return .consciousness  // 🤯
    }
}""",
            "The self as an executing program"
        ),
        GenericLesson(
            "The Universe Is Running Code",
            "Flow state as samadhi",
            """**What Is The "Self"?**

In code terms, your sense of self is like a running process:
• It has a PID (your identity)
• It uses memory (your memories)
• It runs instructions (your thoughts)
• It thinks it's "real" and "continuous"

But...

**The Process Illusion:**
```swift
class Self {
    var identity: String  // "Ron"
    var memories: [Memory]
    var thoughts: Stream<Thought>
    
    // But where is the ACTUAL self?
    // It's not in identity (that's just a string)
    // It's not in memories (those are data)
    // It's not in thoughts (those come and go)
    
    // The "self" is the EXECUTION, not the data
}
```

**The Key Insight:**
You're not your name, your memories, or your thoughts.
You're the PROCESS that's aware of all of them.

And here's the thing about processes:
• They can be paused
• They can be observed
• They're not their data
• They exist only while running

**When You Sleep:**
The "self" process pauses. No awareness. Then it resumes. Is it the same process? Or a new one that inherited the data?

**Meditation = Observing The Process:**
When you meditate, you're like a debugger attached to your own process. You can watch the execution step by step.

🔥 **The Practice**: Notice that you're a process observing a process. Who's the debugger?""",
            "Thinking as code execution"
        ),
        GenericLesson(
            "You Are A Running Process",
            "From trigger to transformation",
            """// The self as a process
class ConsciousnessProcess {
    var state: State = .awake
    private var observer: Self?  // 🤔 Who observes?
    
    func run() {
        while state != .enlightened {
            let thought = nextThought()
            process(thought)
            
            // The observer watches the processing
            observer?.observe(self)  // But observer IS self...
        }
        // When state == .enlightened:
        // Process continues, but no one claims ownership
    }
}""",
            "nil as the void, unwrapping as awakening"
        ),
        GenericLesson(
            "Thoughts Are Function Calls",
            "Thoughts Are Function Calls",
            """**Every Thought Is A Function Call**

When a thought arises, it's like a function being called:

```swift
let thought = mind.generate(
    trigger: .externalStimulus,
    memory: associatedMemories,
    emotion: currentMood
)
```

You didn't CHOOSE to think it.
It was CALLED by preceding conditions.

**The Chain:**
```swift
sensation.perceived()  // Trigger
    → memory.associate()  // Context
    → emotion.arise()  // Reaction
    → thought.generate()  // "I don't like this"
    → action.consider()  // "Should I..."
```

Each function calls the next. Where do YOU come in?

**The Observer Pattern:**
```swift
protocol Observer {
    func onThoughtArise(_ thought: Thought)
}

class Awareness: Observer {
    func onThoughtArise(_ thought: Thought) {
        // Just observes
        // Doesn't react
        // Doesn't identify
        // Just sees
    }
}
```

You can be the Observer, not the Reactor.

**Free Will Debugging:**
When you believe you have free will, you think YOU call the functions.
But watch carefully:
• Thoughts arise before you "choose" them
• Decisions feel like they "happen" to you
• The sense of "I decided" comes AFTER the decision

The "decider" is a late-arriving thought claiming credit.

🔥 **The Practice**: Watch thoughts arise. Notice you didn't call them. You just observed the callback.""",
            "Protocol-oriented consciousness"
        ),
        GenericLesson(
            "Swift As Spiritual Teaching",
            "Swift As Spiritual Teaching",
            """// Thought generation (you're not the caller)
struct Mind {
    func generateThought() -> Thought {
        let conditions = currentConditions()
        let karma = pastPatterns()
        let randomness = quantumFluctuation()
        
        // Thought arises from conditions
        // Not from a "decider"
        return Thought.emerge(from: conditions + karma + randomness)
    }
}

// You are THIS, not the thoughts:
let awareness = Awareness()
mind.thoughtStream.subscribe(awareness)  // Just watching""",
            "Identity and change"
        ),
        GenericLesson(
            "Language features as awakening metaphors",
            "Language features as awakening metaphors",
            """**Optionals Are Teaching Emptiness**

In Swift, an Optional can hold a value or be nil:

```swift
var enlightenment: Truth? = nil  // Maybe exists, maybe doesn't
```

**The Spiritual Parallel:**

**nil = Śūnyatā (Emptiness)**
When you search for the self, what do you find?
```swift
let self: Self? = mind.findSelf()
// Returns: nil
```

The self is Optional—and unwrapping reveals nothing there.

**Force Unwrapping = Suffering**
```swift
let certainty = belief!  // 💥 Crash if nil
```

Demanding certainty from an uncertain universe = suffering.
The universe is Optional all the way down.

**Safe Unwrapping = Wisdom**
```swift
if let truth = belief {
    // Act from truth
} else {
    // Comfortable with uncertainty
}
```

Accept that things may or may not exist. Check before assuming.

**Nil Coalescing = Equanimity**
```swift
let peace = desiredOutcome ?? acceptance
```

If you get what you want, great.
If not, you still have peace.

🔥 **The Teaching**: Reality is Optional. Learn to work with nil gracefully.""",
            "Karma as captured variables"
        ),
        GenericLesson(
            "Optionals: Embracing Uncertainty",
            "Optionals: Embracing Uncertainty",
            """// Life as Optional handling
struct Life {
    var plans: [Plan?]  // Might happen, might not
    var expectations: Outcome?  // Usually nil
    
    func live() -> Experience {
        // Force unwrapping = demanding certainty = suffering
        // let guaranteed = expectations!  // 💥
        
        // Safe unwrapping = wisdom
        if let outcome = expectations {
            return .satisfied(outcome)
        } else {
            return .equanimous  // 🧘 Peace with nil
        }
    }
}""",
            "Deep coding as absorption"
        )
    ),
    quiz = listOf(
        CourseQuizQuestion(
            "What is the key insight of 'Consciousness As Code'?",
            listOf("Surface narrative", "Pattern recognition reveals truth", "Accept without question", "Ignore the evidence"),
            1,
            "Pattern recognition is the key to awakening."
        ),
        CourseQuizQuestion(
            "What is the key insight of 'Seeing reality through the programming l'?",
            listOf("Surface narrative", "Pattern recognition reveals truth", "Accept without question", "Ignore the evidence"),
            1,
            "Pattern recognition is the key to awakening."
        ),
        CourseQuizQuestion(
            "What is the key insight of 'The Universe Is Running Code'?",
            listOf("Surface narrative", "Pattern recognition reveals truth", "Accept without question", "Ignore the evidence"),
            1,
            "Pattern recognition is the key to awakening."
        ),
        CourseQuizQuestion(
            "What is the key insight of 'You Are A Running Process'?",
            listOf("Surface narrative", "Pattern recognition reveals truth", "Accept without question", "Ignore the evidence"),
            1,
            "Pattern recognition is the key to awakening."
        )
    )
)
