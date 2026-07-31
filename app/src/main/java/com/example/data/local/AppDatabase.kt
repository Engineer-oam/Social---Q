package com.example.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

import com.example.data.local.dao.PostDao
import com.example.data.local.dao.ReelDao
import com.example.data.local.dao.StoryDao
import com.example.data.local.entity.PostEntity
import com.example.data.local.entity.ReelEntity
import com.example.data.local.entity.StoryEntity

@Database(
    entities = [ProfileEntity::class, PostEntity::class, ReelEntity::class, StoryEntity::class],
    version = 2,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun profileDao(): ProfileDao
    abstract fun postDao(): PostDao
    abstract fun reelDao(): ReelDao
    abstract fun storyDao(): StoryDao
}
