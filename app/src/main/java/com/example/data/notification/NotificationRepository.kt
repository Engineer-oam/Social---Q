package com.example.data.notification

import com.example.model.notification.Notification
import com.example.model.notification.NotificationPreferences
import kotlinx.coroutines.flow.Flow

interface NotificationRepository {
    fun getNotifications(): Flow<List<Notification>>
    fun getUnreadNotifications(): Flow<List<Notification>>
    suspend fun fetchNotifications()
    suspend fun markAsRead(id: String)
    suspend fun markAllAsRead()
    suspend fun deleteNotification(id: String)
    suspend fun muteSimilar(id: String) // e.g., stop receiving notifications from this sender/type
    suspend fun getPreferences(): Flow<NotificationPreferences>
    suspend fun updatePreferences(preferences: NotificationPreferences)
}
