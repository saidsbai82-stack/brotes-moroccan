package com.example.data.local

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.brotesDataStore by preferencesDataStore(name = "brotes_prefs")

class PreferencesManager(private val context: Context) {
    private object Keys {
        val ACTIVE_PROFILE_ID = longPreferencesKey("active_profile_id")
        val SOUND_EFFECTS_ENABLED = booleanPreferencesKey("sound_effects_enabled")
        val AUTO_NARRATION_ENABLED = booleanPreferencesKey("auto_narration_enabled")
        val CLOUD_SYNC_ENABLED = booleanPreferencesKey("cloud_sync_enabled")
    }

    val activeProfileId: Flow<Long> = context.brotesDataStore.data.map { prefs ->
        prefs[Keys.ACTIVE_PROFILE_ID] ?: -1L
    }

    val soundEffectsEnabled: Flow<Boolean> = context.brotesDataStore.data.map { prefs ->
        prefs[Keys.SOUND_EFFECTS_ENABLED] ?: true
    }

    val autoNarrationEnabled: Flow<Boolean> = context.brotesDataStore.data.map { prefs ->
        prefs[Keys.AUTO_NARRATION_ENABLED] ?: false
    }

    val cloudSyncEnabled: Flow<Boolean> = context.brotesDataStore.data.map { prefs ->
        prefs[Keys.CLOUD_SYNC_ENABLED] ?: false
    }

    suspend fun setActiveProfileId(id: Long) {
        context.brotesDataStore.edit { it[Keys.ACTIVE_PROFILE_ID] = id }
    }

    suspend fun setSoundEffectsEnabled(enabled: Boolean) {
        context.brotesDataStore.edit { it[Keys.SOUND_EFFECTS_ENABLED] = enabled }
    }

    suspend fun setAutoNarrationEnabled(enabled: Boolean) {
        context.brotesDataStore.edit { it[Keys.AUTO_NARRATION_ENABLED] = enabled }
    }

    suspend fun setCloudSyncEnabled(enabled: Boolean) {
        context.brotesDataStore.edit { it[Keys.CLOUD_SYNC_ENABLED] = enabled }
    }
}
