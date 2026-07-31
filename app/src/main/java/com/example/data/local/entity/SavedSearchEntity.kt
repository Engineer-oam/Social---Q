package com.example.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.model.search.SavedSearch

@Entity(tableName = "saved_searches")
data class SavedSearchEntity(
    @PrimaryKey val id: String,
    val query: String,
    val name: String,
    val timestamp: Long
)

fun SavedSearchEntity.toDomainModel() = SavedSearch(
    id = id,
    query = query,
    name = name,
    timestamp = timestamp
)

fun SavedSearch.toEntity() = SavedSearchEntity(
    id = id,
    query = query,
    name = name,
    timestamp = timestamp
)
