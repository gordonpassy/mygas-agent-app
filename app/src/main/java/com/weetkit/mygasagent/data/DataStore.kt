package com.weetkit.mygasagent.data

import android.content.Context
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore

val Context.dataStore by preferencesDataStore(name = "auth_prefs")

object AuthKeys {
    val TOKEN = stringPreferencesKey("auth_token")
    val EXPIRY = stringPreferencesKey("auth_expiry")
}