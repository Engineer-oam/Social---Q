package com.example.data.story

import com.example.model.Story
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.postgrest.postgrest

interface StoryService {
    suspend fun getStories(userId: String): Result<List<Story>>
    suspend fun createStory(story: Story): Result<Unit>
    suspend fun markViewed(storyId: String, userId: String): Result<Unit>
}

class SupabaseStoryService(private val supabaseClient: SupabaseClient) : StoryService {
    override suspend fun getStories(userId: String): Result<List<Story>> {
        return try {
            val stories = supabaseClient.postgrest["stories"]
                .select { 
                    order("created_at", io.github.jan.supabase.postgrest.query.Order.DESCENDING)
                    limit(20) 
                }
                .decodeList<Story>()
            Result.success(stories)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun createStory(story: Story): Result<Unit> {
        return try {
            supabaseClient.postgrest["stories"].insert(story)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun markViewed(storyId: String, userId: String): Result<Unit> {
        return try {
            val data = mapOf("story_id" to storyId, "user_id" to userId)
            supabaseClient.postgrest["story_views"].insert(data)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
