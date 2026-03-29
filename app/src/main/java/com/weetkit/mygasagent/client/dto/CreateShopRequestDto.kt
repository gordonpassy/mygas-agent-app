package com.weetkit.mygasagent.client.dto

data class CreateShopRequestDto(
    val name: String,
    val townId: String,
    val productIdList: List<String>
)
