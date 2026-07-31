package com.example.data.comment

import com.example.model.Comment
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.postgrest.postgrest

interface CommentService {
    suspend fun getComments(postId: String): Result<List<Comment>>
    suspend fun addComment(comment: Comment): Result<Unit>
    suspend fun deleteComment(commentId: String): Result<Unit>
}

class SupabaseCommentService(private val supabaseClient: SupabaseClient) : CommentService {
    override suspend fun getComments(postId: String): Result<List<Comment>> {
        return try {
            val comments = supabaseClient.postgrest["comments"]
                .select { 
                    filter { eq("post_id", postId) }
                    order("created_at", io.github.jan.supabase.postgrest.query.Order.DESCENDING)
                }
                .decodeList<Comment>()
            Result.success(comments)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun addComment(comment: Comment): Result<Unit> {
        return try {
            supabaseClient.postgrest["comments"].insert(comment)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun deleteComment(commentId: String): Result<Unit> {
        return try {
            supabaseClient.postgrest["comments"].delete {
                filter { eq("id", commentId) }
            }
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
