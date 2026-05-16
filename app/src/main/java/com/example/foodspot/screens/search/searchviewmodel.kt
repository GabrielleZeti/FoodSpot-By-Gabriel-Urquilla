package com.example.foodspot.screens.search

import androidx.lifecycle.ViewModel
import com.example.foodspot.data.RestaurantRepository
import com.example.foodspot.data.RestaurantRepositoryImpl
import com.example.foodspot.model.Restaurant
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class SearchUiState(
    val query: String = "",
    val results: List<Restaurant> = emptyList(),
    val hasSearched: Boolean = false
)

class SearchViewModel(
    private val repository: RestaurantRepository = RestaurantRepositoryImpl()
) : ViewModel() {

    private val _uiState = MutableStateFlow(SearchUiState())
    val uiState: StateFlow<SearchUiState> = _uiState.asStateFlow()

    fun onQueryChange(query: String) {
        val results = repository.searchRestaurants(query)
        _uiState.value = SearchUiState(
            query = query,
            results = results,
            hasSearched = query.isNotBlank()
        )
    }
}