package com.weetkit.mygasagent.repository

import com.weetkit.mygasagent.client.dto.LoginRequestDto
import com.weetkit.mygasagent.client.dto.LoginResponseDto
import com.weetkit.mygasagent.client.rest.ApiService
import retrofit2.Response

class AuthRepository (private val apiService: ApiService){
    suspend fun login(username: String, password: String): Response<LoginResponseDto> {
        return apiService.login(LoginRequestDto(username, password))
    }
}