package com.sunflow.reignited.aperture.core.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.sunflow.reignited.aperture.core.error.AppError
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "aperture_storage")

/**
 * Storage service interface — mirrors iOS StorageServiceType.
 */
interface StorageService {
    suspend fun <T> save(key: String, value: T, serializer: (T) -> String)
    suspend fun <T> load(key: String, deserializer: (String) -> T): T?
    suspend fun remove(key: String)
    suspend fun clear()
    fun exists(key: String): Boolean
}

/**
 * DataStore-backed implementation — mirrors iOS StorageService (UserDefaults).
 */
class StorageServiceImpl(private val context: Context) : StorageService {

    private val json = Json { ignoreUnknownKeys = true; encodeDefaults = true }

    override suspend fun <T> save(key: String, value: T, serializer: (T) -> String) {
        val prefKey = stringPreferencesKey(key)
        context.dataStore.edit { prefs ->
            prefs[prefKey] = serializer(value)
        }
    }

    override suspend fun <T> load(key: String, deserializer: (String) -> T): T? {
        val prefKey = stringPreferencesKey(key)
        return context.dataStore.data.map { prefs ->
            prefs[prefKey]?.let { deserializer(it) }
        }.first()
    }

    override suspend fun remove(key: String) {
        val prefKey = stringPreferencesKey(key)
        context.dataStore.edit { prefs ->
            prefs.remove(prefKey)
        }
    }

    override suspend fun clear() {
        context.dataStore.edit { it.clear() }
    }

    override fun exists(key: String): Boolean {
        // Sync check not ideal for DataStore; prefer suspend load().
        return false
    }
}

/**
 * Convenience inline extensions for Kotlinx Serialization types.
 */
suspend inline fun <reified T> StorageService.saveJson(key: String, value: T) {
    val json = Json { encodeDefaults = true }
    save(key, value) { json.encodeToString(it) }
}

suspend inline fun <reified T> StorageService.loadJson(key: String): T? {
    val json = Json { ignoreUnknownKeys = true }
    return load(key) { json.decodeFromString<T>(it) }
}
