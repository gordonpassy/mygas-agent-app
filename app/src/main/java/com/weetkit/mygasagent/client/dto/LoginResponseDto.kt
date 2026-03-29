package com.weetkit.mygasagent.client.dto

data class LoginResponseDto(
    val success: Boolean,
    val message: String,
    val data: LoginResponseData?
) {
    data class LoginResponseData(
        val token: String,
        val expiresIn: Long
    )
}
