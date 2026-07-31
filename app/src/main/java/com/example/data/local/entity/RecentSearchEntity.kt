package com.example.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.model.search.RecentSearch

@Entity(tableName = "recent_searches")
data class RecentSearchEntity(
    @PrimaryKey val id: String,
    val query: String,
    val timestamp: Long
)

fun RecentSearchEntity.toDomainModel() = RecentSearch(
    id = id,
    query = query,
    timestamp = timestamp
)

fun RecentSearch.toEntity() = RecentSearchEntity(
    id = id,
    query = query,
    timestamp = timestamp
)
