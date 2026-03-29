package com.weetkit.mygasagent.client.dto

data class CountyListResponseDto(
    val success: Boolean,
    val message: String,
    val data: List<CountyDto>
) {
    data class CountyDto(
        val id: Long,
        val name: String
    )
}
