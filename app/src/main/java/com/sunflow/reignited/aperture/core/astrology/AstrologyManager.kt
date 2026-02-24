package com.sunflow.reignited.aperture.core.astrology
data class ZodiacSign(val name: String, val symbol: String, val element: String, val dates: String)
object AstrologyManager {
    val signs = listOf(
        ZodiacSign("Aries", "\u2648", "Fire", "Mar 21 - Apr 19"), ZodiacSign("Taurus", "\u2649", "Earth", "Apr 20 - May 20"),
        ZodiacSign("Gemini", "\u264A", "Air", "May 21 - Jun 20"), ZodiacSign("Cancer", "\u264B", "Water", "Jun 21 - Jul 22"),
        ZodiacSign("Leo", "\u264C", "Fire", "Jul 23 - Aug 22"), ZodiacSign("Virgo", "\u264D", "Earth", "Aug 23 - Sep 22"),
        ZodiacSign("Libra", "\u264E", "Air", "Sep 23 - Oct 22"), ZodiacSign("Scorpio", "\u264F", "Water", "Oct 23 - Nov 21"),
        ZodiacSign("Sagittarius", "\u2650", "Fire", "Nov 22 - Dec 21"), ZodiacSign("Capricorn", "\u2651", "Earth", "Dec 22 - Jan 19"),
        ZodiacSign("Aquarius", "\u2652", "Air", "Jan 20 - Feb 18"), ZodiacSign("Pisces", "\u2653", "Water", "Feb 19 - Mar 20")
    )
}