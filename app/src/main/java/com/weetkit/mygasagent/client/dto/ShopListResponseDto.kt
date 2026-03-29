package com.weetkit.mygasagent.client.dto

data class ShopListResponseDto(
    val success: Boolean,
    val message: String,
    val data: List<ShopDto>
) {
    data class ShopDto(
        val id: Long,
        val name: String,
        val town: TownListResponseDto.TownDto,
        val products: List<ProductListResponseDto.ProductDto>
    )
}
