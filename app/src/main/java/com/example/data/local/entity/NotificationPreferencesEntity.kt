package com.example.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.model.notification.NotificationPreferences

@Entity(tableName = "notification_preferences")
data class NotificationPreferencesEntity(
    @PrimaryKey val id: Int = 1, // Single row for user preferences
    val messagesEnabled: Boolean,
    val callsEnabled: Boolean,
    val likesEnabled: Boolean,
    val commentsEnabled: Boolean,
    val mentionsEnabled: Boolean,
    val followsEnabled: Boolean,
    val storiesEnabled: Boolean,
    val reelsEnabled: Boolean,
    val professionalEnabled: Boolean,
    val businessEnabled: Boolean,
    val securityEnabled: Boolean,
    val marketingEnabled: Boolean,
    val systemEnabled: Boolean,
    val quietHoursEnabled: Boolean,
    val quietHoursStart: String,
    val quietHoursEnd: String,
    val doNotDisturbEnabled: Boolean
)

fun NotificationPreferencesEntity.toDomainModel() = NotificationPreferences(
    messagesEnabled = messagesEnabled,
    callsEnabled = callsEnabled,
    likesEnabled = likesEnabled,
    commentsEnabled = commentsEnabled,
    mentionsEnabled = mentionsEnabled,
    followsEnabled = followsEnabled,
    storiesEnabled = storiesEnabled,
    reelsEnabled = reelsEnabled,
    professionalEnabled = professionalEnabled,
    businessEnabled = businessEnabled,
    securityEnabled = securityEnabled,
    marketingEnabled = marketingEnabled,
    systemEnabled = systemEnabled,
    quietHoursEnabled = quietHoursEnabled,
    quietHoursStart = quietHoursStart,
    quietHoursEnd = quietHoursEnd,
    doNotDisturbEnabled = doNotDisturbEnabled
)

fun NotificationPreferences.toEntity() = NotificationPreferencesEntity(
    id = 1,
    messagesEnabled = messagesEnabled,
    callsEnabled = callsEnabled,
    likesEnabled = likesEnabled,
    commentsEnabled = commentsEnabled,
    mentionsEnabled = mentionsEnabled,
    followsEnabled = followsEnabled,
    storiesEnabled = storiesEnabled,
    reelsEnabled = reelsEnabled,
    professionalEnabled = professionalEnabled,
    businessEnabled = businessEnabled,
    securityEnabled = securityEnabled,
    marketingEnabled = marketingEnabled,
    systemEnabled = systemEnabled,
    quietHoursEnabled = quietHoursEnabled,
    quietHoursStart = quietHoursStart,
    quietHoursEnd = quietHoursEnd,
    doNotDisturbEnabled = doNotDisturbEnabled
)
