package com.example.data.post

import com.example.model.Post
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.postgrest.postgrest

interface PostService {
    suspend fun getFeed(userId: String): Result<List<Post>>
    suspend fun getPost(postId: String): Result<Post>
    suspend fun createPost(post: Post): Result<Unit>
    suspend fun likePost(postId: String, userId: String): Result<Unit>
    suspend fun unlikePost(postId: String, userId: String): Result<Unit>
}

class SupabasePostService(private val supabaseClient: SupabaseClient) : PostService {
    override suspend fun getFeed(userId: String): Result<List<Post>> {
        return try {
            val posts = supabaseClient.postgrest["posts"]
                .select { 
                    order("created_at", io.github.jan.supabase.postgrest.query.Order.DESCENDING)
                    limit(20)
                }
                .decodeList<Post>()
            Result.success(posts)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getPost(postId: String): Result<Post> {
        return try {
            val post = supabaseClient.postgrest["posts"]
                .select { filter { eq("id", postId) } }
                .decodeSingle<Post>()
            Result.success(post)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun createPost(post: Post): Result<Unit> {
        return try {
            supabaseClient.postgrest["posts"].insert(post)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun likePost(postId: String, userId: String): Result<Unit> {
        return try {
            val data = mapOf("post_id" to postId, "user_id" to userId)
            supabaseClient.postgrest["post_likes"].insert(data)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun unlikePost(postId: String, userId: String): Result<Unit> {
        return try {
            supabaseClient.postgrest["post_likes"].delete {
                filter {
                    eq("post_id", postId)
                    eq("user_id", userId)
                }
            }
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
