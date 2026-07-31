package com.example.data.notification

import com.example.data.local.dao.NotificationDao
import com.example.data.local.entity.toDomainModel
import com.example.data.local.entity.toEntity
import com.example.model.notification.Notification
import com.example.model.notification.NotificationPreferences
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class NotificationRepositoryImpl(
    private val notificationDao: NotificationDao,
    private val notificationService: NotificationServiceImpl
) : NotificationRepository {

    override fun getNotifications(): Flow<List<Notification>> {
        return notificationDao.getNotifications().map { entities ->
            entities.map { it.toDomainModel() }
        }
    }

    override fun getUnreadNotifications(): Flow<List<Notification>> {
        return notificationDao.getUnreadNotifications().map { entities ->
            entities.map { it.toDomainModel() }
        }
    }

    override suspend fun fetchNotifications() {
        val result = notificationService.fetchNotifications()
        result.getOrNull()?.let { notifications ->
            notificationDao.insertNotifications(notifications.map { it.toEntity() })
        }
    }

    override suspend fun markAsRead(id: String) {
        notificationDao.markAsRead(id)
    }

    override suspend fun markAllAsRead() {
        notificationDao.markAllAsRead()
    }

    override suspend fun deleteNotification(id: String) {
        notificationDao.deleteNotification(id)
    }

    override suspend fun muteSimilar(id: String) {
        // Implement muting logic via service, then perhaps fetch notifications
        notificationService.muteSimilar(id)
    }

    override suspend fun getPreferences(): Flow<NotificationPreferences> {
        return notificationDao.getPreferences().map { entity ->
            entity?.toDomainModel() ?: NotificationPreferences()
        }
    }

    override suspend fun updatePreferences(preferences: NotificationPreferences) {
        notificationDao.updatePreferences(preferences.toEntity())
    }
}
