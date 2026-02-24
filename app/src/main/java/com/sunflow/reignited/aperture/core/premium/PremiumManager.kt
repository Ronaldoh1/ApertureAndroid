package com.sunflow.reignited.aperture.core.premium

object PremiumManager {
    var isPremium: Boolean = false
    fun checkAccess(feature: String): Boolean = isPremium || feature in freeFeatures
    private val freeFeatures = setOf("courses", "timeline", "cosmos", "awakening", "second_brain", "psyop_scanner")
}
