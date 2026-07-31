package com.example.data.search

import com.example.model.Profile
import com.example.model.search.SearchResult
import com.example.model.search.TrendingItem
import com.example.model.search.TrendingType
import kotlinx.coroutines.delay

interface SearchService {
    suspend fun search(query: String, filter: String = "All"): Result<List<SearchResult>>
    suspend fun getTrending(): Result<List<TrendingItem>>
    suspend fun getSuggestions(query: String): Result<List<String>>
}

class SearchServiceImpl : SearchService {
    override suspend fun search(query: String, filter: String): Result<List<SearchResult>> {
        delay(300) // Simulate network delay
        if (query.isBlank()) return Result.success(emptyList())
        
        val dummyProfile = Profile(
            id = "1",
            username = "alex_doe",
            displayName = "Alex Doe",
            bio = "Photography & Code",
            profilePhotoUrl = "https://i.pravatar.cc/150?u=alex",
            followersCount = 1200,
            followingCount = 450,
            postsCount = 45,
            isVerified = true
        )
        
        val results = mutableListOf<SearchResult>()
        if (filter == "All" || filter == "Users") {
            results.add(SearchResult.UserResult(dummyProfile))
            results.add(SearchResult.ProfessionalResult(
                dummyProfile.copy(id = "2", username = "sarah_smith", displayName = "Sarah Smith", isVerified = false),
                occupation = "Software Engineer",
                company = "Tech Corp"
            ))
        }
        if (filter == "All" || filter == "Businesses") {
            results.add(SearchResult.BusinessResult(
                id = "b1",
                name = "Coffee Shop",
                category = "Food & Beverage",
                logoUrl = "https://i.pravatar.cc/150?u=coffee",
                isVerified = true
            ))
        }
        if (filter == "All" || filter == "Hashtags") {
            results.add(SearchResult.HashtagResult(hashtag = query, postCount = 15000))
        }
        if (filter == "All" || filter == "Posts") {
            results.add(SearchResult.PostResult(
                com.example.model.Post(
                    id = "p1",
                    authorId = dummyProfile.id,
                    content = "Exploring Compose for modern UI! #AndroidDev",
                    mediaUrls = listOf("https://i.pravatar.cc/300"),
                    likesCount = 42,
                    commentsCount = 5,
                    createdAt = "2h ago",
                    authorName = dummyProfile.displayName,
                    authorUsername = dummyProfile.username,
                    authorAvatarUrl = dummyProfile.profilePhotoUrl
                )
            ))
        }
        if (filter == "All" || filter == "Reels") {
            results.add(SearchResult.ReelResult(
                com.example.model.Reel(
                    id = "r1",
                    authorId = dummyProfile.id,
                    videoUrl = "https://example.com/reel1.mp4",
                    caption = "Quick tips for performance 🚀",
                    likesCount = 100,
                    commentsCount = 20,
                    createdAt = "1h ago",
                    authorName = dummyProfile.displayName,
                    authorUsername = dummyProfile.username,
                    authorAvatarUrl = dummyProfile.profilePhotoUrl
                )
            ))
        }
        if (filter == "All" || filter == "Locations") {
            results.add(SearchResult.LocationResult("Central Park", "New York", "USA"))
        }
        
        return Result.success(results)
    }

    override suspend fun getTrending(): Result<List<TrendingItem>> {
        delay(300)
        return Result.success(listOf(
            TrendingItem("1", "Compose", TrendingType.HASHTAG, 5400),
            TrendingItem("2", "Kotlin 2.0", TrendingType.TOPIC, 12000),
            TrendingItem("3", "AndroidDev", TrendingType.HASHTAG, 8300),
            TrendingItem("4", "Tech Conference", TrendingType.TOPIC, 3200)
        ))
    }

    override suspend fun getSuggestions(query: String): Result<List<String>> {
        delay(150)
        if (query.isBlank()) return Result.success(emptyList())
        return Result.success(listOf(
            "$query latest",
            "$query news",
            "$query update"
        ))
    }
}
