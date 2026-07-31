package com.example.data.post

import com.example.model.Post
import com.example.data.local.dao.PostDao
import com.example.data.local.entity.toDomainModel
import com.example.data.local.entity.toEntity
import kotlinx.coroutines.flow.firstOrNull

interface PostRepository {
    suspend fun getFeed(userId: String): Result<List<Post>>
    suspend fun getPost(postId: String): Result<Post>
    suspend fun createPost(post: Post): Result<Unit>
    suspend fun likePost(postId: String, userId: String): Result<Unit>
    suspend fun unlikePost(postId: String, userId: String): Result<Unit>
}

class PostRepositoryImpl(
    private val postService: PostService,
    private val postDao: PostDao
) : PostRepository {
    override suspend fun getFeed(userId: String): Result<List<Post>> {
        // Try local first
        try {
            val localPosts = postDao.getFeed().firstOrNull()?.map { it.toDomainModel() }
            if (!localPosts.isNullOrEmpty()) {
                // Fetch remote in background (simple approach) or just wait
                // For a robust offline-first, you'd return local and then fetch remote
            }
        } catch (e: Exception) {}

        return try {
            val remoteResult = postService.getFeed(userId)
            if (remoteResult.isSuccess) {
                val remotePosts = remoteResult.getOrNull() ?: emptyList()
                postDao.clearFeed()
                postDao.insertPosts(remotePosts.map { it.toEntity() })
                Result.success(remotePosts)
            } else {
                val localPosts = postDao.getFeed().firstOrNull()?.map { it.toDomainModel() }
                if (!localPosts.isNullOrEmpty()) {
                    Result.success(localPosts)
                } else {
                    remoteResult
                }
            }
        } catch (e: Exception) {
            val localPosts = postDao.getFeed().firstOrNull()?.map { it.toDomainModel() }
            if (!localPosts.isNullOrEmpty()) {
                Result.success(localPosts)
            } else {
                Result.failure(e)
            }
        }
    }

    override suspend fun getPost(postId: String): Result<Post> {
        return postService.getPost(postId)
    }

    override suspend fun createPost(post: Post): Result<Unit> {
        return postService.createPost(post)
    }

    override suspend fun likePost(postId: String, userId: String): Result<Unit> {
        return postService.likePost(postId, userId)
    }

    override suspend fun unlikePost(postId: String, userId: String): Result<Unit> {
        return postService.unlikePost(postId, userId)
    }
}
