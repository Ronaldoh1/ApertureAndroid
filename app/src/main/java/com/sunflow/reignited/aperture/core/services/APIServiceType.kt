package com.sunflow.reignited.aperture.core.services
interface APIServiceType { suspend fun get(endpoint: String): String; suspend fun post(endpoint: String, body: String): String }