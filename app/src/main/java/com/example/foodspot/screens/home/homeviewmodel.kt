package com.example.foodspot.screens.home

import androidx.lifecycle.ViewModel
import com.example.foodspot.data.RestaurantRepository
import com.example.foodspot.data.RestaurantRepositoryImpl
import com.example.foodspot.model.Restaurant
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class HomeUiState(
    val restaurantsByCategory: Map<String, List<Restaurant>> = emptyMap()
)

class HomeViewModel(
    private val repository: RestaurantRepository = RestaurantRepositoryImpl()
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        loadRestaurants()
    }

    private fun loadRestaurants() {
        val restaurants = repository.getRestaurants()
        // Agrupar dinámicamente por categorías (un restaurante puede aparecer en varias)
        val grouped = mutableMapOf<String, MutableList<Restaurant>>()
        restaurants.forEach { restaurant ->
            restaurant.categories.forEach { category ->
                grouped.getOrPut(category) { mutableListOf() }.add(restaurant)
            }
        }
        _uiState.value = HomeUiState(restaurantsByCategory = grouped)
    }
}