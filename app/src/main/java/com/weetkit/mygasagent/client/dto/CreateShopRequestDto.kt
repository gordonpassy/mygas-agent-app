package com.weetkit.mygasagent.client.dto

data class CreateShopRequestDto(
    val name: String,
    val townId: Long,
    val productIdList: List<Long>
)
