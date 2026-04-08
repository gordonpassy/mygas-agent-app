package com.weetkit.mygasagent.viewmodel

import android.app.Application
import android.util.Log
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.weetkit.mygasagent.client.dto.LoginUiState
import com.weetkit.mygasagent.repository.AuthRepository
import com.weetkit.mygasagent.util.AuthPreferences
import kotlinx.coroutines.launch

class AuthViewModel(
    private val repository: AuthRepository,
    application: Application
): AndroidViewModel(application) {
    private val _loginState = mutableStateOf(LoginUiState())
    val loginState: State<LoginUiState> = _loginState

    private val _error = mutableStateOf<String?>(null)
    val error: State<String?> = _error

    fun login(username: String, password: String) {
        viewModelScope.launch {
            try{
                val response = repository.login(username, password)
                if (response.isSuccessful) {
                    val loginResponse = response.body()
                    _loginState.value = _loginState.value.copy(loginResponse = response.body())
                    AuthPreferences.saveToken(getApplication(), loginResponse!!.data!!.token, loginResponse!!.data.expiresIn)
                } else {
                    _error.value = response.body()?.message
                }
            } catch (e: Exception) {
                _error.value = e.message
                Log.e("AuthViewModel", "Login error: ${e.message}", e)
            } finally {
                _loginState.value = _loginState.value.copy(isLoading = false)
            }
        }
    }
}
