package com.weetkit.mygasagent.client.dto

data class ProductListResponseDto(
    val success: Boolean,
    val message: String,
    val data: List<ProductDto>
) {
    data class ProductDto(
        val id: Long,
        val name: String,
        val capacity: Double,
        val capacityUnit: String,
        val imageUrl: String?,
        val price: Double,
        val currency: String
    )
}