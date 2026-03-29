package com.weetkit.mygasagent.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.weetkit.mygasagent.client.dto.CountyListResponseDto
import com.weetkit.mygasagent.client.dto.ProductListResponseDto
import com.weetkit.mygasagent.client.dto.TownListResponseDto
import com.weetkit.mygasagent.repository.StaticInfoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class StaticInfoViewModel(
    private val staticInfoRepository: StaticInfoRepository
): ViewModel() {
    private val _counties = MutableStateFlow<List<CountyListResponseDto.CountyDto>>(emptyList())
    val counties: StateFlow<List<CountyListResponseDto.CountyDto>> = _counties

    private val _towns = MutableStateFlow<List<TownListResponseDto.TownDto>>(emptyList())
    val towns: StateFlow<List<TownListResponseDto.TownDto>> = _towns

    private val _products = MutableStateFlow<List<ProductListResponseDto.ProductDto>>(emptyList())
    val products: StateFlow<List<ProductListResponseDto.ProductDto>> = _products



    fun loadCounties() {
        viewModelScope.launch {
            try {
                _counties.value = staticInfoRepository.fetchCounties()
            } catch (e: Exception) {
                // Handle error
            }
        }
    }

    fun loadTowns(countyId: Long) {
        viewModelScope.launch {
            try {
                _towns.value = staticInfoRepository.fetchTowns(countyId)
            } catch (e: Exception) {
                // Handle error
            }
        }
    }

    fun loadProducts() {
        viewModelScope.launch {
            try {
                _products.value = staticInfoRepository.fetchProducts()
            } catch (e: Exception) {
                // Handle error
            }
        }
    }

}