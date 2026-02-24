package com.sunflow.reignited.aperture.core.logging

import timber.log.Timber

/**
 * App logger — mirrors iOS AppLogger (Timber = SwiftyBeaver equivalent).
 *
 * Init in Application.onCreate():
 *   if (BuildConfig.DEBUG) Timber.plant(Timber.DebugTree())
 */
object AppLogger {

    fun debug(message: String, category: String = "General", metadata: Map<String, String>? = null) {
        Timber.tag(category).d(format(message, metadata))
    }

    fun info(message: String, category: String = "General", metadata: Map<String, String>? = null) {
        Timber.tag(category).i(format(message, metadata))
    }

    fun warning(message: String, category: String = "General", metadata: Map<String, String>? = null) {
        Timber.tag(category).w(format(message, metadata))
    }

    fun error(message: String, category: String = "General", metadata: Map<String, String>? = null) {
        Timber.tag(category).e(format(message, metadata))
    }

    fun error(throwable: Throwable, message: String, category: String = "General") {
        Timber.tag(category).e(throwable, message)
    }

    private fun format(message: String, metadata: Map<String, String>?): String {
        if (metadata.isNullOrEmpty()) return message
        val meta = metadata.entries.sortedBy { it.key }.joinToString(" ") { "${it.key}=${it.value}" }
        return "$message | $meta"
    }
}
