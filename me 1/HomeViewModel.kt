package com.quickbite.app.viewmodel

import androidx.lifecycle.ViewModel
import com.quickbite.app.data.model.Restaurant
import com.quickbite.app.data.repository.FakeDataRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class HomeUiState(
    val restaurants    : List<Restaurant> = FakeDataRepository.restaurants,
    val searchQuery    : String           = "",
    val selectedFilter : String           = "All"
)

class HomeViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    val filterOptions = listOf("All", "American", "Italian", "Japanese", "Mexican", "Chinese", "Healthy")

    fun onSearchQueryChange(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
        applyFilters()
    }

    fun onFilterSelected(filter: String) {
        _uiState.update { it.copy(selectedFilter = filter) }
        applyFilters()
    }

    private fun applyFilters() {
        val state = _uiState.value
        val filtered = FakeDataRepository.restaurants.filter { restaurant ->
            val matchesSearch = state.searchQuery.isBlank() ||
                restaurant.name.contains(state.searchQuery, ignoreCase = true) ||
                restaurant.cuisine.contains(state.searchQuery, ignoreCase = true)
            val matchesFilter = state.selectedFilter == "All" ||
                restaurant.cuisine.equals(state.selectedFilter, ignoreCase = true)
            matchesSearch && matchesFilter
        }
        _uiState.update { it.copy(restaurants = filtered) }
    }
}
