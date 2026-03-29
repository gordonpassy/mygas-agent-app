package com.weetkit.mygasagent.client.dto

data class BaseResponseDto(
    val success: Boolean,
    val message: String,
    val data: Any?
)
