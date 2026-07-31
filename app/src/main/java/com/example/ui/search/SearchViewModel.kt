package com.example.ui.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.CreationExtras
import com.example.data.search.SearchRepository
import com.example.model.search.RecentSearch
import com.example.model.search.SavedSearch
import com.example.model.search.SearchResult
import com.example.model.search.TrendingItem
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class SearchUiState(
    val query: String = "",
    val activeFilter: String = "All",
    val isLoading: Boolean = false,
    val searchResults: List<SearchResult> = emptyList(),
    val suggestions: List<String> = emptyList(),
    val recentSearches: List<RecentSearch> = emptyList(),
    val savedSearches: List<SavedSearch> = emptyList(),
    val trendingItems: List<TrendingItem> = emptyList(),
    val isSearchActive: Boolean = false,
    val error: String? = null
)

class SearchViewModel(
    private val searchRepository: SearchRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(SearchUiState())
    val uiState: StateFlow<SearchUiState> = _uiState.asStateFlow()

    private val searchQueryFlow = MutableStateFlow("")

    init {
        loadInitialData()
        setupSearchDebounce()
    }

    private fun loadInitialData() {
        viewModelScope.launch {
            searchRepository.getRecentSearches().collect { recent ->
                _uiState.update { it.copy(recentSearches = recent) }
            }
        }
        
        viewModelScope.launch {
            searchRepository.getSavedSearches().collect { saved ->
                _uiState.update { it.copy(savedSearches = saved) }
            }
        }
        
        viewModelScope.launch {
            val trendingResult = searchRepository.getTrending()
            if (trendingResult.isSuccess) {
                _uiState.update { it.copy(trendingItems = trendingResult.getOrNull() ?: emptyList()) }
            }
        }
    }

    @OptIn(FlowPreview::class)
    private fun setupSearchDebounce() {
        viewModelScope.launch {
            searchQueryFlow
                .debounce(300)
                .distinctUntilChanged()
                .collect { query ->
                    if (query.isNotBlank()) {
                        fetchSuggestions(query)
                        performSearch(query, _uiState.value.activeFilter)
                    } else {
                        _uiState.update { it.copy(searchResults = emptyList(), suggestions = emptyList()) }
                    }
                }
        }
    }

    fun updateQuery(query: String) {
        _uiState.update { it.copy(query = query) }
        searchQueryFlow.value = query
    }

    fun updateFilter(filter: String) {
        _uiState.update { it.copy(activeFilter = filter) }
        if (_uiState.value.query.isNotBlank()) {
            performSearch(_uiState.value.query, filter)
        }
    }

    fun setSearchActive(isActive: Boolean) {
        _uiState.update { it.copy(isSearchActive = isActive) }
    }

    private fun fetchSuggestions(query: String) {
        viewModelScope.launch {
            val result = searchRepository.getSuggestions(query)
            if (result.isSuccess) {
                _uiState.update { it.copy(suggestions = result.getOrNull() ?: emptyList()) }
            }
        }
    }

    private fun performSearch(query: String, filter: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            val result = searchRepository.search(query, filter)
            
            if (result.isSuccess) {
                _uiState.update { 
                    it.copy(
                        isLoading = false,
                        searchResults = result.getOrNull() ?: emptyList(),
                        isSearchActive = true
                    )
                }
            } else {
                _uiState.update { 
                    it.copy(
                        isLoading = false,
                        error = result.exceptionOrNull()?.message ?: "Search failed"
                    )
                }
            }
        }
    }

    fun submitSearch(query: String) {
        updateQuery(query)
        setSearchActive(true)
        viewModelScope.launch {
            searchRepository.addRecentSearch(query)
        }
    }

    fun clearRecentSearch(id: String) {
        viewModelScope.launch {
            searchRepository.deleteRecentSearch(id)
        }
    }

    fun clearAllRecentSearches() {
        viewModelScope.launch {
            searchRepository.clearRecentSearches()
        }
    }

    fun saveSearch(query: String, name: String) {
        viewModelScope.launch {
            searchRepository.addSavedSearch(query, name)
        }
    }

    fun deleteSavedSearch(id: String) {
        viewModelScope.launch {
            searchRepository.deleteSavedSearch(id)
        }
    }
}

class SearchViewModelFactory(
    private val searchRepository: SearchRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>, extras: CreationExtras): T {
        if (modelClass.isAssignableFrom(SearchViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return SearchViewModel(searchRepository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
