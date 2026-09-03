package com.shopeasy.app.presentation.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shopeasy.app.domain.model.NotificationItem
import com.shopeasy.app.domain.usecase.*
import kotlinx.coroutines.launch

class NotificationViewModel(
    private val getNotificationsUseCase: GetNotificationsUseCase,
    private val getUnreadCountUseCase: GetUnreadCountUseCase,
    private val markNotificationReadUseCase: MarkNotificationReadUseCase,
    private val markAllNotificationsReadUseCase: MarkAllNotificationsReadUseCase,
    private val deleteNotificationUseCase: DeleteNotificationUseCase
) : ViewModel() {

    var notifications by mutableStateOf<List<NotificationItem>>(emptyList())
        private set
    var unreadCount by mutableStateOf(0)
        private set
    var isLoading by mutableStateOf(false)
        private set
    var errorMessage by mutableStateOf<String?>(null)
        private set

    init { loadNotifications(); loadUnreadCount() }

    fun loadNotifications() {
        viewModelScope.launch {
            isLoading = true; errorMessage = null
            getNotificationsUseCase()
                .onSuccess { notifications = it }
                .onFailure { errorMessage = it.message }
            isLoading = false
        }
    }

    fun loadUnreadCount() {
        viewModelScope.launch {
            getUnreadCountUseCase().onSuccess { unreadCount = it }
        }
    }

    fun markAsRead(id: String) {
        viewModelScope.launch {
            markNotificationReadUseCase(id)
                .onSuccess {
                    notifications = notifications.map { if (it.id == id) it.copy(read = true) else it }
                    loadUnreadCount()
                }
        }
    }

    fun markAllAsRead() {
        viewModelScope.launch {
            markAllNotificationsReadUseCase()
                .onSuccess {
                    notifications = notifications.map { it.copy(read = true) }
                    unreadCount = 0
                }
        }
    }

    fun deleteNotification(id: String) {
        viewModelScope.launch {
            deleteNotificationUseCase(id)
                .onSuccess {
                    notifications = notifications.filter { it.id != id }
                    loadUnreadCount()
                }
        }
    }
}
