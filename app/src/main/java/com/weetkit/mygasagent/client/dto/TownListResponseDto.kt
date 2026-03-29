package com.weetkit.mygasagent.client.dto

data class TownListResponseDto(
    val success: Boolean,
    val message: String,
    val data: List<TownDto>
) {
    data class TownDto(
        val id: Long,
        val countyId: Long,
        val name: String
    )
}