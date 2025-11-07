package com.example.playground.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

class SettingsRepository(private val context: Context) {

    private object Keys {
        val COUNTER = intPreferencesKey("counter")
    }

    val count: Flow<Int> = context.dataStore.data.map { preferences ->
        preferences[Keys.COUNTER] ?: 0
    }

    suspend fun saveCounter(count: Int) {
        context.dataStore.edit { settings ->
            settings[Keys.COUNTER] = count
        }
    }
}
