package com.shopeasy.app.data.repository

import com.shopeasy.app.data.remote.RetrofitClient
import com.shopeasy.app.domain.model.*
import com.shopeasy.app.domain.repository.NotificationRepository

class NotificationRepositoryImpl : NotificationRepository {

    override suspend fun getNotifications(): Result<List<NotificationItem>> {
        return try {
            val response = RetrofitClient.apiService.getNotifications()
            if (response.isSuccessful && response.body()?.success == true) {
                Result.success(response.body()!!.data ?: emptyList())
            } else {
                Result.failure(Exception("Failed to fetch notifications"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getUnreadCount(): Result<Int> {
        return try {
            val response = RetrofitClient.apiService.getUnreadCount()
            if (response.isSuccessful && response.body()?.success == true) {
                Result.success(response.body()!!.data?.get("count") ?: 0)
            } else {
                Result.failure(Exception("Failed to fetch unread count"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun markAsRead(id: String): Result<String> {
        return try {
            val response = RetrofitClient.apiService.markNotificationRead(id)
            if (response.isSuccessful && response.body()?.success == true) {
                Result.success("Marked as read")
            } else {
                Result.failure(Exception("Failed to mark as read"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun markAllAsRead(): Result<String> {
        return try {
            val response = RetrofitClient.apiService.markAllNotificationsRead()
            if (response.isSuccessful && response.body()?.success == true) {
                Result.success("All marked as read")
            } else {
                Result.failure(Exception("Failed to mark all as read"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun deleteNotification(id: String): Result<String> {
        return try {
            val response = RetrofitClient.apiService.deleteNotification(id)
            if (response.isSuccessful && response.body()?.success == true) {
                Result.success("Deleted")
            } else {
                Result.failure(Exception("Failed to delete notification"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
