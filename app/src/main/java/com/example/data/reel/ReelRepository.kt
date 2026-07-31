package com.example.data.reel

import com.example.model.Reel
import com.example.data.local.dao.ReelDao
import com.example.data.local.entity.toDomainModel
import com.example.data.local.entity.toEntity
import kotlinx.coroutines.flow.firstOrNull

interface ReelRepository {
    suspend fun getReels(userId: String): Result<List<Reel>>
    suspend fun createReel(reel: Reel): Result<Unit>
    suspend fun likeReel(reelId: String, userId: String): Result<Unit>
    suspend fun unlikeReel(reelId: String, userId: String): Result<Unit>
}

class ReelRepositoryImpl(
    private val reelService: ReelService,
    private val reelDao: ReelDao
) : ReelRepository {
    override suspend fun getReels(userId: String): Result<List<Reel>> {
        return try {
            val remoteResult = reelService.getReels(userId)
            if (remoteResult.isSuccess) {
                val remoteReels = remoteResult.getOrNull() ?: emptyList()
                reelDao.clearReels()
                reelDao.insertReels(remoteReels.map { it.toEntity() })
                Result.success(remoteReels)
            } else {
                val localReels = reelDao.getReels().firstOrNull()?.map { it.toDomainModel() }
                if (!localReels.isNullOrEmpty()) {
                    Result.success(localReels)
                } else {
                    remoteResult
                }
            }
        } catch (e: Exception) {
            val localReels = reelDao.getReels().firstOrNull()?.map { it.toDomainModel() }
            if (!localReels.isNullOrEmpty()) {
                Result.success(localReels)
            } else {
                Result.failure(e)
            }
        }
    }

    override suspend fun createReel(reel: Reel): Result<Unit> {
        return reelService.createReel(reel)
    }

    override suspend fun likeReel(reelId: String, userId: String): Result<Unit> {
        return reelService.likeReel(reelId, userId)
    }

    override suspend fun unlikeReel(reelId: String, userId: String): Result<Unit> {
        return reelService.unlikeReel(reelId, userId)
    }
}
