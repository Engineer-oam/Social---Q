package com.example.data.bookmark

import com.example.model.Bookmark
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.postgrest.postgrest

interface BookmarkService {
    suspend fun getBookmarks(userId: String): Result<List<Bookmark>>
    suspend fun addBookmark(bookmark: Bookmark): Result<Unit>
    suspend fun removeBookmark(itemId: String, userId: String): Result<Unit>
}

class SupabaseBookmarkService(private val supabaseClient: SupabaseClient) : BookmarkService {
    override suspend fun getBookmarks(userId: String): Result<List<Bookmark>> {
        return try {
            val bookmarks = supabaseClient.postgrest["bookmarks"]
                .select { filter { eq("user_id", userId) } }
                .decodeList<Bookmark>()
            Result.success(bookmarks)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun addBookmark(bookmark: Bookmark): Result<Unit> {
        return try {
            supabaseClient.postgrest["bookmarks"].insert(bookmark)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun removeBookmark(itemId: String, userId: String): Result<Unit> {
        return try {
            supabaseClient.postgrest["bookmarks"].delete {
                filter {
                    eq("item_id", itemId)
                    eq("user_id", userId)
                }
            }
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
