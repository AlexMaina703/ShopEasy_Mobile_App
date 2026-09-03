package com.shopeasy.app.domain.usecase

import com.shopeasy.app.domain.repository.NotificationRepository

class GetNotificationsUseCase(private val repository: NotificationRepository) {
    suspend operator fun invoke() = repository.getNotifications()
}

class GetUnreadCountUseCase(private val repository: NotificationRepository) {
    suspend operator fun invoke() = repository.getUnreadCount()
}

class MarkNotificationReadUseCase(private val repository: NotificationRepository) {
    suspend operator fun invoke(id: String) = repository.markAsRead(id)
}

class MarkAllNotificationsReadUseCase(private val repository: NotificationRepository) {
    suspend operator fun invoke() = repository.markAllAsRead()
}

class DeleteNotificationUseCase(private val repository: NotificationRepository) {
    suspend operator fun invoke(id: String) = repository.deleteNotification(id)
}
