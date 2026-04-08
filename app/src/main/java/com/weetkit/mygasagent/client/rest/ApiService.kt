package com.weetkit.mygasagent.client.rest

import com.weetkit.mygasagent.client.dto.BaseResponseDto
import com.weetkit.mygasagent.client.dto.CountyListResponseDto
import com.weetkit.mygasagent.client.dto.CreateShopRequestDto
import com.weetkit.mygasagent.client.dto.LoginRequestDto
import com.weetkit.mygasagent.client.dto.LoginResponseDto
import com.weetkit.mygasagent.client.dto.ProductListResponseDto
import com.weetkit.mygasagent.client.dto.ShopListResponseDto
import com.weetkit.mygasagent.client.dto.TownListResponseDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query

interface ApiService {
    @POST("auth/login")
    suspend fun login(@Body request: LoginRequestDto): Response<LoginResponseDto>

    @POST("shops")
    suspend fun createShop(@Body request: CreateShopRequestDto): BaseResponseDto

    @GET("shops")
    suspend fun shops(): ShopListResponseDto

    @GET("counties")
    suspend fun counties(): CountyListResponseDto

    @GET("towns")
    suspend fun towns(@Query("countyId") countyId: Long): TownListResponseDto

    @GET("products")
    suspend fun products(): ProductListResponseDto

}