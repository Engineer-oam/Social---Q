package com.example.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

import com.example.data.local.dao.PostDao
import com.example.data.local.dao.ReelDao
import com.example.data.local.dao.RecentSearchDao
import com.example.data.local.dao.SavedSearchDao
import com.example.data.local.dao.StoryDao
import com.example.data.local.entity.PostEntity
import com.example.data.local.entity.ReelEntity
import com.example.data.local.entity.RecentSearchEntity
import com.example.data.local.entity.SavedSearchEntity
import com.example.data.local.entity.StoryEntity

import com.example.data.local.dao.CallHistoryDao
import com.example.data.local.dao.ConversationDao
import com.example.data.local.dao.MessageDao
import com.example.data.local.entity.CallHistoryEntity
import com.example.data.local.entity.ConversationEntity
import com.example.data.local.entity.MessageEntity

import com.example.data.local.entity.NotificationEntity
import com.example.data.local.entity.NotificationPreferencesEntity
import com.example.data.local.dao.NotificationDao

@Database(
    entities = [
        ProfileEntity::class, 
        PostEntity::class, 
        ReelEntity::class, 
        StoryEntity::class, 
        RecentSearchEntity::class, 
        SavedSearchEntity::class,
        MessageEntity::class,
        ConversationEntity::class,
        CallHistoryEntity::class,
        NotificationEntity::class,
        NotificationPreferencesEntity::class
    ],
    version = 6,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun profileDao(): ProfileDao
    abstract fun postDao(): PostDao
    abstract fun reelDao(): ReelDao
    abstract fun storyDao(): StoryDao
    abstract fun recentSearchDao(): RecentSearchDao
    abstract fun savedSearchDao(): SavedSearchDao
    abstract fun messageDao(): MessageDao
    abstract fun conversationDao(): ConversationDao
    abstract fun callHistoryDao(): CallHistoryDao
    abstract fun notificationDao(): NotificationDao
}
