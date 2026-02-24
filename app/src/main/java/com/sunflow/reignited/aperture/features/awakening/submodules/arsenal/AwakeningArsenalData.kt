package com.sunflow.reignited.aperture.features.awakening.submodules.arsenal
data class ArsenalMethod(val id: String, val name: String, val tradition: String, val description: String, val duration: String, val difficulty: String)
data class ArsenalTradition(val name: String, val emoji: String, val methods: List<ArsenalMethod>)
object AwakeningArsenalData {
    val traditions = listOf(
        ArsenalTradition("Buddhist", "\u2638\uFE0F", listOf(ArsenalMethod("vipassana", "Vipassana", "Buddhist", "Insight meditation observing sensations", "20-60 min", "Beginner"), ArsenalMethod("metta", "Metta Bhavana", "Buddhist", "Loving-kindness meditation", "15-30 min", "Beginner"))),
        ArsenalTradition("Hindu", "\uD83D\uDD49\uFE0F", listOf(ArsenalMethod("kundalini", "Kundalini Yoga", "Hindu", "Awakening the serpent energy through chakras", "30-90 min", "Advanced"), ArsenalMethod("japa", "Japa Meditation", "Hindu", "Repetitive mantra chanting", "15-45 min", "Beginner"))),
        ArsenalTradition("Gnostic", "\u2721\uFE0F", listOf(ArsenalMethod("gnosis", "Direct Gnosis", "Gnostic", "Seeking direct experiential knowledge of the divine", "Variable", "Advanced"), ArsenalMethod("contemplation", "Gnostic Contemplation", "Gnostic", "Reflecting on the nature of the Demiurge and Monad", "20-40 min", "Intermediate"))),
        ArsenalTradition("Indigenous", "\uD83C\uDF3F", listOf(ArsenalMethod("vision_quest", "Vision Quest", "Indigenous", "Extended solitary communion with nature", "1-4 days", "Advanced"), ArsenalMethod("drum_journey", "Drum Journey", "Indigenous", "Shamanic drumming for altered states", "30-60 min", "Intermediate")))
    )
}