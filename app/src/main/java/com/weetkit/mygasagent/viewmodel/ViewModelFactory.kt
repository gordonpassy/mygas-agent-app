package com.weetkit.mygasagent.viewmodel

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.CreationExtras
import com.weetkit.mygasagent.client.ApiClient
import com.weetkit.mygasagent.repository.AuthRepository
import com.weetkit.mygasagent.repository.ShopRepository
import com.weetkit.mygasagent.repository.StaticInfoRepository

object ViewModelFactory : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>, extras: CreationExtras): T {
        val apiService = ApiClient.apiService
        
        return when {
            modelClass.isAssignableFrom(StaticInfoViewModel::class.java) -> {
                StaticInfoViewModel(StaticInfoRepository(apiService)) as T
            }
            modelClass.isAssignableFrom(AuthViewModel::class.java) -> {
                val application = checkNotNull(extras[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY]) as Application
                AuthViewModel(AuthRepository(apiService), application) as T
            }
            modelClass.isAssignableFrom(ShopViewModel::class.java) -> {
                ShopViewModel(ShopRepository(apiService)) as T
            }
            else -> throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
        }
    }
}