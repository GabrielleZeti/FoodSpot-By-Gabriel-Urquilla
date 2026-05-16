package com.example.foodspot.screens.detail

import androidx.lifecycle.ViewModel
import com.example.foodspot.data.RestaurantRepository
import com.example.foodspot.data.RestaurantRepositoryImpl
import com.example.foodspot.model.Restaurant
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class DetailUiState(
    val restaurant: Restaurant? = null
)

class DetailViewModel(
    private val repository: RestaurantRepository = RestaurantRepositoryImpl()
) : ViewModel() {

    private val _uiState = MutableStateFlow(DetailUiState())
    val uiState: StateFlow<DetailUiState> = _uiState.asStateFlow()

    fun loadRestaurant(id: Int) {
        _uiState.value = DetailUiState(restaurant = repository.getRestaurantById(id))
    }
}