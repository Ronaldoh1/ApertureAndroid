package com.sunflow.reignited.aperture.core.error

import java.util.UUID

/**
 * UI-safe error wrapper — mirrors iOS PresenterError.
 * Identifiable for use with Compose state (alert dialogs, etc.).
 */
data class PresenterError(
    val id: String = UUID.randomUUID().toString(),
    val message: String,
) {
    constructor(underlying: Throwable) : this(
        message = underlying.localizedMessage ?: underlying.message ?: "An unknown error occurred"
    )
}
