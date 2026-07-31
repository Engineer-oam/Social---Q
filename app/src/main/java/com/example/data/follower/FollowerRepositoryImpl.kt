package com.example.data.follower

import com.example.model.Profile

class FollowerRepositoryImpl(
    private val followerService: FollowerService
) : FollowerRepository {

    override suspend fun getFollowers(userId: String): Result<List<Profile>> {
        return followerService.getFollowers(userId)
    }

    override suspend fun getFollowing(userId: String): Result<List<Profile>> {
        return followerService.getFollowing(userId)
    }

    override suspend fun followUser(followerId: String, followingId: String): Result<Unit> {
        return followerService.followUser(followerId, followingId)
    }

    override suspend fun unfollowUser(followerId: String, followingId: String): Result<Unit> {
        return followerService.unfollowUser(followerId, followingId)
    }

    override suspend fun checkFollowStatus(followerId: String, followingId: String): Result<Boolean> {
        return followerService.checkFollowStatus(followerId, followingId)
    }
}
