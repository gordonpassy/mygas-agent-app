package com.weetkit.mygasagent.viewmodel

import android.util.Log
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.weetkit.mygasagent.client.dto.BaseResponseDto
import com.weetkit.mygasagent.client.dto.CreateShopRequestDto
import com.weetkit.mygasagent.client.dto.ShopListResponseDto
import com.weetkit.mygasagent.repository.ShopRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ShopViewModel(
    private val shopRepository: ShopRepository
): ViewModel() {
    private val _shops = MutableStateFlow<List<ShopListResponseDto.ShopDto>>(emptyList())
    val shops: StateFlow<List<ShopListResponseDto.ShopDto>> = _shops

    private val  _shopState = mutableStateOf<BaseResponseDto?>(null)
    val shopState: State<BaseResponseDto?> = _shopState

    private val _error = mutableStateOf<String?>(null)
    val error: State<String?> = _error


    fun createShop(request: CreateShopRequestDto) {
        viewModelScope.launch {
            try {
                _shopState.value = shopRepository.createShop(request)
            }catch (e: Exception) {
                _error.value = e.message
                Log.e("ShopViewModel", "Create shop error: ${e.message}", e)
            }
        }
    }

    fun loadShops() {
        viewModelScope.launch {
            try {
                _shops.value = shopRepository.fetchShops()
            } catch (e: Exception) {
                Log.e("ShopViewModel", "Fetch shops error: ${e.message}", e)
            }
        }
    }
}