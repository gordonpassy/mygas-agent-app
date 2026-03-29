package com.weetkit.mygasagent.repository

import android.content.Context
import com.weetkit.mygasagent.client.rest.ApiService

class StaticInfoRepository(private val apiService: ApiService) {
    suspend fun fetchCounties() = apiService.counties().data
    suspend fun fetchTowns(countyId: Long) = apiService.towns(countyId).data
    suspend fun fetchProducts() = apiService.products().data
}
