package com.example.data.story

import com.example.model.Story
import com.example.data.local.dao.StoryDao
import com.example.data.local.entity.toDomainModel
import com.example.data.local.entity.toEntity
import kotlinx.coroutines.flow.firstOrNull

interface StoryRepository {
    suspend fun getStories(userId: String): Result<List<Story>>
    suspend fun createStory(story: Story): Result<Unit>
    suspend fun markViewed(storyId: String, userId: String): Result<Unit>
}

class StoryRepositoryImpl(
    private val storyService: StoryService,
    private val storyDao: StoryDao
) : StoryRepository {
    override suspend fun getStories(userId: String): Result<List<Story>> {
        return try {
            val remoteResult = storyService.getStories(userId)
            if (remoteResult.isSuccess) {
                val remoteStories = remoteResult.getOrNull() ?: emptyList()
                storyDao.clearStories()
                storyDao.insertStories(remoteStories.map { it.toEntity() })
                Result.success(remoteStories)
            } else {
                val localStories = storyDao.getStories().firstOrNull()?.map { it.toDomainModel() }
                if (!localStories.isNullOrEmpty()) {
                    Result.success(localStories)
                } else {
                    remoteResult
                }
            }
        } catch (e: Exception) {
            val localStories = storyDao.getStories().firstOrNull()?.map { it.toDomainModel() }
            if (!localStories.isNullOrEmpty()) {
                Result.success(localStories)
            } else {
                Result.failure(e)
            }
        }
    }

    override suspend fun createStory(story: Story): Result<Unit> {
        return storyService.createStory(story)
    }

    override suspend fun markViewed(storyId: String, userId: String): Result<Unit> {
        return storyService.markViewed(storyId, userId)
    }
}
