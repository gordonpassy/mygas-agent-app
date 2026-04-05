package com.weetkit.mygasagent.client

import com.weetkit.mygasagent.client.rest.ApiService
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object ApiClient {
    private const val BASE_URL = "https://bb20-197-232-55-181.ngrok-free.app/client-api/v1/"

    val okHttpClient: OkHttpClient? = OkHttpClient.Builder()
        .addInterceptor(AuthInterceptor())
        .build()

    val apiService: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}

class AuthInterceptor : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val currentToken = AuthTokenProvider.token
        val requestBuilder = chain.request()
            .newBuilder()
            if (AuthTokenProvider.isTokenValid()) {
                requestBuilder.addHeader("Authorization", "Bearer $currentToken")
            }
        return chain.proceed(requestBuilder.build())
    }
}

object AuthTokenProvider {
    var token: String? = null
    var expiry: Long? = null

    fun isTokenValid(): Boolean {
        val nowMillis = System.currentTimeMillis()
        return token !=null && expiry != null && nowMillis < expiry!!
    }
}
