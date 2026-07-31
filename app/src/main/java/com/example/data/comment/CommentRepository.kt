package com.example.data.comment

import com.example.model.Comment

interface CommentRepository {
    suspend fun getComments(postId: String): Result<List<Comment>>
    suspend fun addComment(comment: Comment): Result<Unit>
    suspend fun deleteComment(commentId: String): Result<Unit>
}

class CommentRepositoryImpl(private val commentService: CommentService) : CommentRepository {
    override suspend fun getComments(postId: String): Result<List<Comment>> {
        return commentService.getComments(postId)
    }

    override suspend fun addComment(comment: Comment): Result<Unit> {
        return commentService.addComment(comment)
    }

    override suspend fun deleteComment(commentId: String): Result<Unit> {
        return commentService.deleteComment(commentId)
    }
}
