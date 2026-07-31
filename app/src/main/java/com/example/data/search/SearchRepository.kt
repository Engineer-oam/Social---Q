package com.example.data.search

import com.example.data.local.dao.RecentSearchDao
import com.example.data.local.dao.SavedSearchDao
import com.example.data.local.entity.RecentSearchEntity
import com.example.data.local.entity.SavedSearchEntity
import com.example.data.local.entity.toDomainModel
import com.example.model.search.RecentSearch
import com.example.model.search.SavedSearch
import com.example.model.search.SearchResult
import com.example.model.search.TrendingItem
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.util.UUID

interface SearchRepository {
    suspend fun search(query: String, filter: String = "All"): Result<List<SearchResult>>
    suspend fun getTrending(): Result<List<TrendingItem>>
    suspend fun getSuggestions(query: String): Result<List<String>>
    
    fun getRecentSearches(): Flow<List<RecentSearch>>
    suspend fun addRecentSearch(query: String)
    suspend fun deleteRecentSearch(id: String)
    suspend fun clearRecentSearches()

    fun getSavedSearches(): Flow<List<SavedSearch>>
    suspend fun addSavedSearch(query: String, name: String)
    suspend fun deleteSavedSearch(id: String)
}

class SearchRepositoryImpl(
    private val searchService: SearchService,
    private val recentSearchDao: RecentSearchDao,
    private val savedSearchDao: SavedSearchDao
) : SearchRepository {
    
    override suspend fun search(query: String, filter: String): Result<List<SearchResult>> {
        return searchService.search(query, filter)
    }

    override suspend fun getTrending(): Result<List<TrendingItem>> {
        return searchService.getTrending()
    }

    override suspend fun getSuggestions(query: String): Result<List<String>> {
        return searchService.getSuggestions(query)
    }

    override fun getRecentSearches(): Flow<List<RecentSearch>> {
        return recentSearchDao.getRecentSearches().map { entities -> 
            entities.map { it.toDomainModel() }
        }
    }

    override suspend fun addRecentSearch(query: String) {
        val entity = RecentSearchEntity(
            id = UUID.randomUUID().toString(),
            query = query,
            timestamp = System.currentTimeMillis()
        )
        recentSearchDao.insertRecentSearch(entity)
    }

    override suspend fun deleteRecentSearch(id: String) {
        recentSearchDao.deleteRecentSearch(id)
    }

    override suspend fun clearRecentSearches() {
        recentSearchDao.clearRecentSearches()
    }

    override fun getSavedSearches(): Flow<List<SavedSearch>> {
        return savedSearchDao.getSavedSearches().map { entities ->
            entities.map { it.toDomainModel() }
        }
    }

    override suspend fun addSavedSearch(query: String, name: String) {
        val entity = SavedSearchEntity(
            id = UUID.randomUUID().toString(),
            query = query,
            name = name,
            timestamp = System.currentTimeMillis()
        )
        savedSearchDao.insertSavedSearch(entity)
    }

    override suspend fun deleteSavedSearch(id: String) {
        savedSearchDao.deleteSavedSearch(id)
    }
}
