package com.example.data.follower

import com.example.model.Profile

interface FollowerRepository {
    suspend fun getFollowers(userId: String): Result<List<Profile>>
    suspend fun getFollowing(userId: String): Result<List<Profile>>
    suspend fun followUser(followerId: String, followingId: String): Result<Unit>
    suspend fun unfollowUser(followerId: String, followingId: String): Result<Unit>
    suspend fun checkFollowStatus(followerId: String, followingId: String): Result<Boolean>
}
