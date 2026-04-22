package com.example.tradehub.data.api

import com.example.tradehub.data.models.*

sealed class ApiResult<out T> {
    data class Success<out T>(val data: T) : ApiResult<T>()
    data class Error(val message: String) : ApiResult<Nothing>()
    data object Loading : ApiResult<Nothing>()
}

class ApiRepository {
    private val apiService = RetrofitClient.apiService
    
    // Auth methods
    suspend fun register(name: String, email: String, password: String, phoneNumber: String? = null): ApiResult<AuthResponse> {
        return try {
            val response = apiService.register(RegisterRequest(name, email, password, phoneNumber))
            if (response.isSuccessful && response.body() != null) {
                ApiResult.Success(response.body()!!)
            } else {
                ApiResult.Error(response.errorBody()?.string() ?: "Registration failed")
            }
        } catch (e: Exception) {
            ApiResult.Error(e.message ?: "Network error")
        }
    }
    
    suspend fun login(email: String, password: String): ApiResult<AuthResponse> {
        return try {
            val response = apiService.login(LoginRequest(email, password))
            if (response.isSuccessful && response.body() != null) {
                ApiResult.Success(response.body()!!)
            } else {
                ApiResult.Error(response.errorBody()?.string() ?: "Login failed")
            }
        } catch (e: Exception) {
            ApiResult.Error(e.message ?: "Network error")
        }
    }
    
    suspend fun getCurrentUser(token: String): ApiResult<User> {
        return try {
            val response = apiService.getCurrentUser("Bearer $token")
            if (response.isSuccessful && response.body() != null) {
                ApiResult.Success(response.body()!!)
            } else {
                ApiResult.Error("Failed to get user")
            }
        } catch (e: Exception) {
            ApiResult.Error(e.message ?: "Network error")
        }
    }
    
    suspend fun updateProfile(token: String, request: UpdateProfileRequest): ApiResult<User> {
        return try {
            val response = apiService.updateProfile("Bearer $token", request)
            if (response.isSuccessful && response.body() != null) {
                ApiResult.Success(response.body()!!)
            } else {
                ApiResult.Error("Failed to update profile")
            }
        } catch (e: Exception) {
            ApiResult.Error(e.message ?: "Network error")
        }
    }
    
    // Item methods
    suspend fun getItems(
        category: String? = null,
        search: String? = null,
        minPrice: Double? = null,
        maxPrice: Double? = null,
        condition: String? = null
    ): ApiResult<List<Item>> {
        return try {
            val response = apiService.getItems(category, search, minPrice, maxPrice, condition)
            if (response.isSuccessful && response.body() != null) {
                ApiResult.Success(response.body()!!.items)
            } else {
                ApiResult.Error("Failed to get items")
            }
        } catch (e: Exception) {
            ApiResult.Error(e.message ?: "Network error")
        }
    }
    
    suspend fun getItem(itemId: String): ApiResult<Item> {
        return try {
            val response = apiService.getItem(itemId)
            if (response.isSuccessful && response.body() != null) {
                ApiResult.Success(response.body()!!)
            } else {
                ApiResult.Error("Failed to get item")
            }
        } catch (e: Exception) {
            ApiResult.Error(e.message ?: "Network error")
        }
    }
    
    suspend fun createItem(token: String, request: CreateItemRequest): ApiResult<Item> {
        return try {
            val response = apiService.createItem("Bearer $token", request)
            if (response.isSuccessful && response.body() != null) {
                ApiResult.Success(response.body()!!)
            } else {
                ApiResult.Error("Failed to create item")
            }
        } catch (e: Exception) {
            ApiResult.Error(e.message ?: "Network error")
        }
    }
    
    suspend fun updateItem(token: String, itemId: String, request: UpdateItemRequest): ApiResult<Item> {
        return try {
            val response = apiService.updateItem("Bearer $token", itemId, request)
            if (response.isSuccessful && response.body() != null) {
                ApiResult.Success(response.body()!!)
            } else {
                ApiResult.Error("Failed to update item")
            }
        } catch (e: Exception) {
            ApiResult.Error(e.message ?: "Network error")
        }
    }
    
    suspend fun deleteItem(token: String, itemId: String): ApiResult<Unit> {
        return try {
            val response = apiService.deleteItem("Bearer $token", itemId)
            if (response.isSuccessful) {
                ApiResult.Success(Unit)
            } else {
                ApiResult.Error("Failed to delete item")
            }
        } catch (e: Exception) {
            ApiResult.Error(e.message ?: "Network error")
        }
    }
    
    suspend fun getSellerItems(sellerId: String): ApiResult<List<Item>> {
        return try {
            val response = apiService.getSellerItems(sellerId)
            if (response.isSuccessful && response.body() != null) {
                ApiResult.Success(response.body()!!.items)
            } else {
                ApiResult.Error("Failed to get seller items")
            }
        } catch (e: Exception) {
            ApiResult.Error(e.message ?: "Network error")
        }
    }
    
    // Chat methods
    suspend fun getChats(token: String): ApiResult<List<Chat>> {
        return try {
            val response = apiService.getChats("Bearer $token")
            if (response.isSuccessful && response.body() != null) {
                ApiResult.Success(response.body()!!.chats)
            } else {
                ApiResult.Error("Failed to get chats")
            }
        } catch (e: Exception) {
            ApiResult.Error(e.message ?: "Network error")
        }
    }
    
    suspend fun getChat(token: String, chatId: String): ApiResult<Chat> {
        return try {
            val response = apiService.getChat("Bearer $token", chatId)
            if (response.isSuccessful && response.body() != null) {
                ApiResult.Success(response.body()!!)
            } else {
                ApiResult.Error("Failed to get chat")
            }
        } catch (e: Exception) {
            ApiResult.Error(e.message ?: "Network error")
        }
    }
    
    suspend fun createOrGetChat(token: String, itemId: String): ApiResult<Chat> {
        return try {
            val response = apiService.createOrGetChat("Bearer $token", itemId)
            if (response.isSuccessful && response.body() != null) {
                ApiResult.Success(response.body()!!)
            } else {
                ApiResult.Error("Failed to create chat")
            }
        } catch (e: Exception) {
            ApiResult.Error(e.message ?: "Network error")
        }
    }
    
    suspend fun sendMessage(token: String, chatId: String, content: String): ApiResult<Message> {
        return try {
            val response = apiService.sendMessage("Bearer $token", chatId, SendMessageRequest(content))
            if (response.isSuccessful && response.body() != null) {
                ApiResult.Success(response.body()!!)
            } else {
                ApiResult.Error("Failed to send message")
            }
        } catch (e: Exception) {
            ApiResult.Error(e.message ?: "Network error")
        }
    }
    
    suspend fun markChatAsRead(token: String, chatId: String): ApiResult<Unit> {
        return try {
            val response = apiService.markChatAsRead("Bearer $token", chatId)
            if (response.isSuccessful) {
                ApiResult.Success(Unit)
            } else {
                ApiResult.Error("Failed to mark chat as read")
            }
        } catch (e: Exception) {
            ApiResult.Error(e.message ?: "Network error")
        }
    }
    
    // Review methods
    suspend fun getSellerReviews(sellerId: String): ApiResult<ReviewsResponse> {
        return try {
            val response = apiService.getSellerReviews(sellerId)
            if (response.isSuccessful && response.body() != null) {
                ApiResult.Success(response.body()!!)
            } else {
                ApiResult.Error("Failed to get reviews")
            }
        } catch (e: Exception) {
            ApiResult.Error(e.message ?: "Network error")
        }
    }
    
    suspend fun createReview(token: String, request: CreateReviewRequest): ApiResult<Review> {
        return try {
            val response = apiService.createReview("Bearer $token", request)
            if (response.isSuccessful && response.body() != null) {
                ApiResult.Success(response.body()!!)
            } else {
                ApiResult.Error("Failed to create review")
            }
        } catch (e: Exception) {
            ApiResult.Error(e.message ?: "Network error")
        }
    }
}
