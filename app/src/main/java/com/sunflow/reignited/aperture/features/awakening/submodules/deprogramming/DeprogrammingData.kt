package com.sunflow.reignited.aperture.features.awakening.submodules.deprogramming
data class BlindSpot(val side: String, val title: String, val description: String, val evidence: String)
object DeprogrammingData {
    val blindSpots = listOf(
        BlindSpot("Democrat", "Corporate Capture", "Progressive policies often serve corporate interests", "Pharma lobbying shaped ACA; Big Tech funds both sides"),
        BlindSpot("Democrat", "Censorship Creep", "Protecting speech becomes controlling speech", "Social media censorship expanded under progressive pressure"),
        BlindSpot("Republican", "Billionaire Worship", "Free market rhetoric masks rigged markets", "Tax cuts primarily benefit top 0.1%%; deregulation enables monopolies"),
        BlindSpot("Republican", "War Machine", "National defense means endless military spending", "$800B+ annual defense budget; military-industrial complex profits"),
        BlindSpot("Both", "Divide & Conquer", "Left vs Right keeps you from looking UP", "Same donors fund both parties; same policies continue regardless of party"),
        BlindSpot("Both", "Media Manipulation", "Your news feed is a psyop", "6 corporations own 90%% of media; algorithms maximize outrage")
    )
}