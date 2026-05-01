package com.example.geochat.core.theme


import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore("theme_prefs")

object ThemeDataStore {

    private val THEME_KEY = stringPreferencesKey("theme")

    fun getTheme(context: Context): Flow<String> {
        return context.dataStore.data.map { prefs ->
            prefs[THEME_KEY] ?: "light"
        }
    }

    suspend fun saveTheme(context: Context, theme: String) {
        context.dataStore.edit { prefs ->
            prefs[THEME_KEY] = theme
        }
    }
}