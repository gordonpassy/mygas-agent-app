package com.weetkit.mygasagent.client.dto

data class LoginUiState(
    val isLoading: Boolean = false,
    val loginResponse: LoginResponseDto? = null,
)
