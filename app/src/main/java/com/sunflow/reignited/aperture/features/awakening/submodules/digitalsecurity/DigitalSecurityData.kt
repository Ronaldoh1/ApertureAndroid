package com.sunflow.reignited.aperture.features.awakening.submodules.digitalsecurity
data class SecurityTool(val name: String, val category: String, val description: String, val url: String, val freeVersion: Boolean)
object DigitalSecurityData {
    val tools = listOf(
        SecurityTool("Signal", "Messaging", "End-to-end encrypted messaging", "signal.org", true),
        SecurityTool("ProtonMail", "Email", "Encrypted email from Switzerland", "proton.me", true),
        SecurityTool("Mullvad VPN", "VPN", "No-log VPN, accepts cash", "mullvad.net", false),
        SecurityTool("Tor Browser", "Browsing", "Anonymous web browsing", "torproject.org", true),
        SecurityTool("Bitwarden", "Passwords", "Open-source password manager", "bitwarden.com", true),
        SecurityTool("GrapheneOS", "Phone OS", "De-Googled Android for Pixel phones", "grapheneos.org", true)
    )
}