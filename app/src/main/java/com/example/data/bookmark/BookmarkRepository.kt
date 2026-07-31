package com.example.data.bookmark

import com.example.model.Bookmark

interface BookmarkRepository {
    suspend fun getBookmarks(userId: String): Result<List<Bookmark>>
    suspend fun addBookmark(bookmark: Bookmark): Result<Unit>
    suspend fun removeBookmark(itemId: String, userId: String): Result<Unit>
}

class BookmarkRepositoryImpl(private val bookmarkService: BookmarkService) : BookmarkRepository {
    override suspend fun getBookmarks(userId: String): Result<List<Bookmark>> {
        return bookmarkService.getBookmarks(userId)
    }

    override suspend fun addBookmark(bookmark: Bookmark): Result<Unit> {
        return bookmarkService.addBookmark(bookmark)
    }

    override suspend fun removeBookmark(itemId: String, userId: String): Result<Unit> {
        return bookmarkService.removeBookmark(itemId, userId)
    }
}
