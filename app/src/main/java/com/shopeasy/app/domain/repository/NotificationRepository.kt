package com.shopeasy.app.domain.repository

import com.shopeasy.app.domain.model.*

interface NotificationRepository {
    suspend fun getNotifications(): Result<List<NotificationItem>>
    suspend fun getUnreadCount(): Result<Int>
    suspend fun markAsRead(id: String): Result<String>
    suspend fun markAllAsRead(): Result<String>
    suspend fun deleteNotification(id: String): Result<String>
}
