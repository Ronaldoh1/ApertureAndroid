package com.sunflow.reignited.aperture.core.keychain

import android.content.Context
import android.content.SharedPreferences

object SecureStorage {
    private const val PREFS_NAME = "aperture_secure_storage"

    private fun getPrefs(context: Context): SharedPreferences =
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun save(context: Context, key: String, value: String) {
        getPrefs(context).edit().putString(key, value).apply()
    }

    fun get(context: Context, key: String): String? =
        getPrefs(context).getString(key, null)

    fun delete(context: Context, key: String) {
        getPrefs(context).edit().remove(key).apply()
    }
}
