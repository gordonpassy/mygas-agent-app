package com.weetkit.mygasagent.repository

import com.weetkit.mygasagent.client.dto.BaseResponseDto
import com.weetkit.mygasagent.client.dto.CreateShopRequestDto
import com.weetkit.mygasagent.client.rest.ApiService

class ShopRepository(private val apiService: ApiService) {

    suspend fun createShop(request: CreateShopRequestDto): BaseResponseDto {
        return apiService.createShop(request)
    }

    suspend fun fetchShops() = apiService.shops().data
}