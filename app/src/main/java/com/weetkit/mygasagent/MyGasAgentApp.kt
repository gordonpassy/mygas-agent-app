package com.weetkit.mygasagent

import android.app.Application
import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore
import com.weetkit.mygasagent.client.AuthTokenProvider
import com.weetkit.mygasagent.util.AuthPreferences
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class MyGasAgentApp : Application() {

    override fun onCreate() {
        super.onCreate()
        // Initialize AuthTokenProvider with stored values
        CoroutineScope(Dispatchers.IO).launch {
            val authData = AuthPreferences.getAuthData(applicationContext).first()
            AuthTokenProvider.token = authData.token
            AuthTokenProvider.expiry = authData.expiry
        }
    }

    companion object {
        val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "auth_prefs")
    }
}
