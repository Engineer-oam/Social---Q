package com.example.model.search

import com.example.model.Post
import com.example.model.Profile
import com.example.model.Reel
import com.example.model.Story

sealed class SearchResult {
    data class UserResult(val profile: Profile) : SearchResult()
    data class PostResult(val post: Post) : SearchResult()
    data class ReelResult(val reel: Reel) : SearchResult()
    data class StoryResult(val story: Story) : SearchResult()
    data class HashtagResult(val hashtag: String, val postCount: Int) : SearchResult()
    data class LocationResult(val name: String, val city: String, val country: String) : SearchResult()
    data class BusinessResult(val id: String, val name: String, val category: String, val logoUrl: String, val isVerified: Boolean) : SearchResult()
    data class ProfessionalResult(val profile: Profile, val occupation: String, val company: String) : SearchResult()
}

data class RecentSearch(
    val id: String,
    val query: String,
    val timestamp: Long
)

data class SavedSearch(
    val id: String,
    val query: String,
    val name: String,
    val timestamp: Long
)

data class TrendingItem(
    val id: String,
    val title: String,
    val type: TrendingType,
    val count: Int
)

enum class TrendingType {
    HASHTAG, TOPIC, PROFILE, REEL, BUSINESS
}
