package com.example.tradehub.repository

import com.example.tradehub.network.*
import retrofit2.HttpException
import java.io.IOException

class AuthRepository(private val apiService: ApiService) {
    suspend fun login(email: String, password: String): Result<AuthResponse> = try {
        val request = LoginRequest(email = email, password = password)
        val response = apiService.login(request)
        if (response.isSuccessful && response.body() != null) {
            Result.success(response.body()!!)
        } else {
            Result.failure(Exception(response.errorBody()?.string() ?: "Login failed"))
        }
    } catch (e: Exception) {
        Result.failure(e)
    }

    suspend fun register(
        name: String,
        email: String,
        password: String
    ): Result<AuthResponse> = try {
        val request = RegisterRequest(name = name, email = email, password = password)
        val response = apiService.register(request)
        if (response.isSuccessful && response.body() != null) {
            Result.success(response.body()!!)
        } else {
            Result.failure(Exception(response.errorBody()?.string() ?: "Registration failed"))
        }
    } catch (e: Exception) {
        Result.failure(e)
    }

    suspend fun getCurrentUser(token: String): Result<User> = try {
        val response = apiService.getCurrentUser("Bearer $token")
        if (response.isSuccessful && response.body() != null) {
            Result.success(response.body()!!)
        } else {
            Result.failure(Exception(response.errorBody()?.string() ?: "Failed to fetch user"))
        }
    } catch (e: Exception) {
        Result.failure(e)
    }

    suspend fun changePassword(
        token: String,
        oldPassword: String,
        newPassword: String
    ): Result<Unit> = try {
        val request = mapOf(
            "oldPassword" to oldPassword,
            "newPassword" to newPassword
        )
        val response = apiService.changePassword("Bearer $token", request)
        if (response.isSuccessful) {
            Result.success(Unit)
        } else {
            Result.failure(Exception("Password change failed"))
        }
    } catch (e: Exception) {
        Result.failure(e)
    }

    suspend fun changeEmail(token: String, newEmail: String): Result<User> = try {
        val request = mapOf("newEmail" to newEmail)
        val response = apiService.changeEmail("Bearer $token", request)
        if (response.isSuccessful && response.body() != null) {
            Result.success(response.body()!!)
        } else {
            Result.failure(Exception("Email change failed"))
        }
    } catch (e: Exception) {
        Result.failure(e)
    }

    suspend fun forgotPassword(email: String): Result<Unit> = try {
        val request = mapOf("email" to email)
        val response = apiService.resetPassword(request)
        if (response.isSuccessful) {
            Result.success(Unit)
        } else {
            Result.failure(Exception("Failed to process password reset request"))
        }
    } catch (e: Exception) {
        Result.failure(e)
    }

    suspend fun resetPassword(
        token: String,
        newPassword: String
    ): Result<Unit> = try {
        val request = mapOf(
            "token" to token,
            "newPassword" to newPassword
        )
        val response = apiService.resetPassword(request)
        if (response.isSuccessful) {
            Result.success(Unit)
        } else {
            Result.failure(Exception("Password reset failed"))
        }
    } catch (e: Exception) {
        Result.failure(e)
    }

    suspend fun uploadProfileAvatar(
        token: String,
        avatarFile: java.io.File
    ): Result<User> = try {
        val multipartBody = com.example.tradehub.utils.ImageUploadHelper.fileToMultipartBody(avatarFile, "avatar")
        val response = apiService.uploadProfileAvatar("Bearer $token", multipartBody)
        
        if (response.isSuccessful && response.body() != null) {
            Result.success(response.body()!!)
        } else {
            Result.failure(Exception("Failed to upload avatar"))
        }
    } catch (e: Exception) {
        Result.failure(e)
    }
}

class ItemRepository(private val apiService: ApiService) {
    suspend fun getItems(
        page: Int = 1,
        limit: Int = 20,
        category: String? = null,
        search: String? = null
    ): Result<List<Item>> = try {
        val response = apiService.getItems(category, search)
        if (response.isSuccessful && response.body() != null) {
            Result.success(response.body()!!.items)
        } else {
            Result.failure(Exception("Failed to fetch items"))
        }
    } catch (e: Exception) {
        Result.failure(e)
    }

    suspend fun getItemById(itemId: String): Result<Item> = try {
        val response = apiService.getItemById(itemId)
        if (response.isSuccessful && response.body() != null) {
            Result.success(response.body()!!)
        } else {
            Result.failure(Exception("Failed to fetch item"))
        }
    } catch (e: Exception) {
        Result.failure(e)
    }

    suspend fun getMyItems(token: String): Result<List<Item>> = try {
        val response = apiService.getMyItems("Bearer $token")
        if (response.isSuccessful && response.body() != null) {
            Result.success(response.body()!!.items)
        } else {
            Result.failure(Exception("Failed to fetch your items"))
        }
    } catch (e: Exception) {
        Result.failure(e)
    }

    suspend fun createItem(
        token: String,
        title: String,
        description: String,
        price: Double,
        category: String,
        images: List<String>,
        condition: String = "Good"
    ): Result<Item> = try {
        val request = ItemRequest(
            title = title,
            description = description,
            price = price,
            category = category,
            images = images,
            condition = condition
        )
        val response = apiService.createItem("Bearer $token", request)
        if (response.isSuccessful && response.body() != null) {
            Result.success(response.body()!!)
        } else {
            Result.failure(Exception("Failed to create item"))
        }
    } catch (e: Exception) {
        Result.failure(e)
    }

    suspend fun updateItem(
        token: String,
        itemId: String,
        title: String,
        description: String,
        price: Double,
        category: String,
        images: List<String>,
        condition: String = "Good"
    ): Result<Item> = try {
        val request = UpdateItemRequest(
            title = title,
            description = description,
            price = price,
            category = category,
            images = images,
            condition = condition
        )
        val response = apiService.updateItem("Bearer $token", itemId, request)
        if (response.isSuccessful && response.body() != null) {
            Result.success(response.body()!!)
        } else {
            Result.failure(Exception("Failed to update item"))
        }
    } catch (e: Exception) {
        Result.failure(e)
    }

    suspend fun deleteItem(token: String, itemId: String): Result<Unit> = try {
        val response = apiService.deleteItem("Bearer $token", itemId)
        if (response.isSuccessful) {
            Result.success(Unit)
        } else {
            Result.failure(Exception("Failed to delete item"))
        }
    } catch (e: Exception) {
        Result.failure(e)
    }

    suspend fun markItemAsSold(token: String, itemId: String): Result<Item> = try {
        val response = apiService.markItemAsSold("Bearer $token", itemId)
        if (response.isSuccessful && response.body() != null) {
            Result.success(response.body()!!)
        } else {
            Result.failure(Exception("Failed to mark item as sold"))
        }
    } catch (e: Exception) {
        Result.failure(e)
    }

    suspend fun uploadItemImage(
        token: String,
        itemId: String,
        imageFile: java.io.File
    ): Result<String> = try {
        val multipartBody = com.example.tradehub.utils.ImageUploadHelper.fileToMultipartBody(imageFile)
        val itemIdBody = com.example.tradehub.utils.ImageUploadHelper.createRequestBody(itemId)
        val response = apiService.uploadItemImage("Bearer $token", itemIdBody, multipartBody)
        
        if (response.isSuccessful && response.body() != null) {
            val imageUrl = response.body()?.get("imageUrl") ?: "unknown"
            Result.success(imageUrl)
        } else {
            Result.failure(Exception("Failed to upload image"))
        }
    } catch (e: Exception) {
        Result.failure(e)
    }
}

class ChatRepository(private val apiService: ApiService) {
    suspend fun getChats(token: String): Result<ChatsResponse> = try {
        val response = apiService.getChats("Bearer $token")
        if (response.isSuccessful && response.body() != null) {
            Result.success(response.body()!!)
        } else {
            Result.failure(Exception("Failed to fetch chats"))
        }
    } catch (e: Exception) {
        Result.failure(e)
    }

    suspend fun getChatMessages(token: String, userId: String): Result<Chat> = try {
        val response = apiService.getChatMessages("Bearer $token", userId)
        if (response.isSuccessful && response.body() != null) {
            Result.success(response.body()!!)
        } else {
            Result.failure(Exception("Failed to fetch chat messages"))
        }
    } catch (e: Exception) {
        Result.failure(e)
    }

    suspend fun sendMessage(
        token: String,
        userId: String,
        message: String
    ): Result<ChatMessage> = try {
        val request = SendMessageRequest(text = message, userId = userId)
        val response = apiService.sendMessage("Bearer $token", request)
        if (response.isSuccessful && response.body() != null) {
            Result.success(response.body()!!)
        } else {
            Result.failure(Exception("Failed to send message"))
        }
    } catch (e: Exception) {
        Result.failure(e)
    }

    suspend fun uploadChatImage(
        token: String,
        recipientId: String,
        imageFile: java.io.File
    ): Result<ChatMessage> = try {
        val multipartBody = com.example.tradehub.utils.ImageUploadHelper.fileToMultipartBody(imageFile)
        val recipientIdBody = com.example.tradehub.utils.ImageUploadHelper.createRequestBody(recipientId)
        val response = apiService.uploadChatImage("Bearer $token", recipientIdBody, multipartBody)
        
        if (response.isSuccessful && response.body() != null) {
            Result.success(response.body()!!)
        } else {
            Result.failure(Exception("Failed to upload image"))
        }
    } catch (e: Exception) {
        Result.failure(e)
    }
}

class ReviewRepository(private val apiService: ApiService) {
    suspend fun addReview(
        token: String,
        sellerId: String,
        rating: Int,
        comment: String
    ): Result<Review> = try {
        val request = ReviewRequest(sellerId = sellerId, rating = rating, comment = comment)
        val response = apiService.addReview("Bearer $token", request)
        if (response.isSuccessful && response.body() != null) {
            Result.success(response.body()!!)
        } else {
            Result.failure(Exception("Failed to add review"))
        }
    } catch (e: Exception) {
        Result.failure(e)
    }

    suspend fun getSellerReviews(sellerId: String): Result<ReviewsResponse> = try {
        val response = apiService.getSellerReviews(sellerId)
        if (response.isSuccessful && response.body() != null) {
            Result.success(response.body()!!)
        } else {
            Result.failure(Exception("Failed to fetch seller reviews"))
        }
    } catch (e: Exception) {
        Result.failure(e)
    }

    suspend fun getSellerRating(sellerId: String): Result<Map<String, Any>> = try {
        val response = apiService.getSellerRating(sellerId)
        if (response.isSuccessful && response.body() != null) {
            Result.success(response.body()!!)
        } else {
            Result.failure(Exception("Failed to fetch seller rating"))
        }
    } catch (e: Exception) {
        Result.failure(e)
    }

    suspend fun getMyReviews(token: String): Result<ReviewsResponse> = try {
        val response = apiService.getMyReviews("Bearer $token")
        if (response.isSuccessful && response.body() != null) {
            Result.success(response.body()!!)
        } else {
            Result.failure(Exception("Failed to fetch your reviews"))
        }
    } catch (e: Exception) {
        Result.failure(e)
    }

    suspend fun updateReview(
        token: String,
        reviewId: String,
        sellerId: String,
        rating: Int,
        comment: String
    ): Result<Review> = try {
        val request = ReviewRequest(sellerId = sellerId, rating = rating, comment = comment)
        val response = apiService.updateReview("Bearer $token", reviewId, request)
        if (response.isSuccessful && response.body() != null) {
            Result.success(response.body()!!)
        } else {
            Result.failure(Exception("Failed to update review"))
        }
    } catch (e: Exception) {
        Result.failure(e)
    }

    suspend fun deleteReview(token: String, reviewId: String): Result<Unit> = try {
        val response = apiService.deleteReview("Bearer $token", reviewId)
        if (response.isSuccessful) {
            Result.success(Unit)
        } else {
            Result.failure(Exception("Failed to delete review"))
        }
    } catch (e: Exception) {
        Result.failure(e)
    }
}
