package com.weetkit.mygasagent.util

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import com.weetkit.mygasagent.MyGasAgentApp.Companion.dataStore
import com.weetkit.mygasagent.client.AuthTokenProvider
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

object AuthPreferences {
    val TOKEN_KEY = stringPreferencesKey("auth_token")
    val TOKEN_EXPIRY_KEY = longPreferencesKey("auth_token_expiry")

    // Save token to DataStore
    suspend fun saveToken(context: Context, token: String, expiresInSeconds: Long) {
        val now = System.currentTimeMillis()
        val expiry = now + (expiresInSeconds * 1000)
        context.dataStore.edit { prefs ->
            prefs[TOKEN_KEY] = token
            prefs[TOKEN_EXPIRY_KEY] = expiry
        }
        AuthTokenProvider.token = token
        AuthTokenProvider.expiry = expiry
    }

    // Retrieve token as Flow
    fun getAuthData(context: Context): Flow<AuthData> {
        return context.dataStore.data.map { prefs ->
            AuthData(
                token = prefs[TOKEN_KEY],
                expiry = prefs[TOKEN_EXPIRY_KEY]
            )
        }
    }

    // Optional: clear token on logout
    suspend fun clearToken(context: Context) {
        context.dataStore.edit { prefs ->
            prefs.remove(TOKEN_KEY)
            prefs.remove(TOKEN_EXPIRY_KEY)
        }
        AuthTokenProvider.token = null
        AuthTokenProvider.expiry = null
    }
}

data class AuthData(val token: String?, val expiry: Long?)
