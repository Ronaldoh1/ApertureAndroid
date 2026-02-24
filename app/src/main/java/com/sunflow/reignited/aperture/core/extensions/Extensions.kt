package com.sunflow.reignited.aperture.core.extensions
import java.text.SimpleDateFormat; import java.util.*
fun Long.toFormattedDate(): String = SimpleDateFormat("MMM dd, yyyy", Locale.US).format(Date(this))
fun String.truncate(maxLength: Int): String = if (length <= maxLength) this else take(maxLength - 3) + "..."