package com.sunflow.reignited.aperture.features.cosmos.entity

data class MoneyTrail(val title: String, val subtitle: String, val description: String, val keyFacts: List<String>, val emoji: String)

/**
 * Follow The Money — mirrors iOS FollowTheMoneyEntity.
 * Financial control mechanisms and institutional money trails.
 */
object FollowTheMoneyData {
    val trails = listOf(
        MoneyTrail("The Federal Reserve", "Not Federal, No Reserves", "Created in 1913 by private banking families who met in secret on Jekyll Island. The Fed is a PRIVATE institution that controls America\'s money supply. Not audited. Not accountable.", listOf("Created at Jekyll Island, 1913", "Owned by private banks, not the government", "Has never been fully audited", "Prints money from nothing, charges interest"), "\uD83C\uDFE6"),
        MoneyTrail("The Vatican Bank", "God\'s Banker", "The Institute for the Works of Religion handles billions with zero transparency. Implicated in money laundering scandals for decades.", listOf("\$8+ billion in assets", "Implicated in Banco Ambrosiano scandal", "Roberto Calvi found hanging under Blackfriars Bridge", "Zero external oversight for centuries"), "\u26EA"),
        MoneyTrail("The Tithe System", "10% Forever", "Every Sunday, billions flow upward. The tithe was originally an agricultural tax in ancient Israel. It was never meant to fund golden cathedrals.", listOf("US churches receive \$50+ billion/year in tithes", "Tax-exempt status means zero public accountability", "Mega-church pastors own private jets", "Original tithe = agricultural, not monetary"), "\uD83D\uDCB0"),
        MoneyTrail("Big Pharma", "Profit Over Healing", "The pharmaceutical industry spends more on marketing than research. They don\'t profit from cures — they profit from treatments.", listOf("\$1.3 trillion global industry", "More spent on marketing than R&D", "Flexner Report (1910) eliminated natural medicine", "Patent system prevents cheap alternatives"), "\uD83D\uDC8A"),
        MoneyTrail("The Education Debt Trap", "Learn to Earn (for them)", "Student debt in America exceeds \$1.7 trillion. The General Education Board (1902) explicitly stated its goal: create workers, not thinkers.", listOf("\$1.7+ trillion in US student debt", "General Education Board funded by Rockefeller", "\'We shall not try to make these people philosophers\' — GEB", "Degrees required for jobs that don\'t need them"), "\uD83C\uDF93"),
    )
}
