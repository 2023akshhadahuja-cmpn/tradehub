package com.example.tradehub.network

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

// Auth Models
@Serializable
data class LoginRequest(
    val email: String,
    val password: String
)

@Serializable
data class RegisterRequest(
    val name: String,
    val email: String,
    val password: String,
    val phoneNumber: String? = null
)

@Serializable
data class UpdateProfileRequest(
    val name: String? = null,
    val phoneNumber: String? = null,
    val address: String? = null,
    val profilePicture: String? = null
)

@Serializable
data class AuthResponse(
    val token: String,
    val user: User
)

@Serializable
data class User(
    @SerialName("_id")
    val id: String,
    val name: String,
    val email: String,
    val phoneNumber: String? = null,
    val address: String? = null,
    val profilePicture: String? = null,
    val isSeller: Boolean = false,
    val rating: Double = 0.0,
    val reviewCount: Int = 0,
    val createdAt: String
)

// Item Models
@Serializable
data class Item(
    @SerialName("_id")
    val id: String,
    val sellerId: String,
    val title: String,
    val description: String,
    val price: Double,
    val category: String,
    val images: List<String> = emptyList(),
    val condition: String,
    val location: String? = null,
    val status: String = "available",
    val viewCount: Int = 0,
    val createdAt: String,
    val seller: User? = null
)

@Serializable
data class ItemRequest(
    val title: String,
    val description: String,
    val price: Double,
    val category: String,
    val images: List<String>,
    val condition: String,
    val location: String? = null
)

@Serializable
data class UpdateItemRequest(
    val title: String? = null,
    val description: String? = null,
    val price: Double? = null,
    val category: String? = null,
    val images: List<String>? = null,
    val condition: String? = null,
    val location: String? = null,
    val status: String? = null
)

@Serializable
data class ItemsResponse(
    val items: List<Item>
)

// Chat Models
@Serializable
data class ChatMessage(
    @SerialName("_id")
    val id: String,
    val senderId: String,
    val content: String,
    val timestamp: String,
    val read: Boolean = false
)

@Serializable
data class Chat(
    @SerialName("_id")
    val id: String,
    val itemId: String,
    val buyerId: String,
    val sellerId: String,
    val item: Item? = null,
    val buyer: User? = null,
    val seller: User? = null,
    val messages: List<ChatMessage> = emptyList(),
    val lastMessage: String? = null,
    val lastMessageTimestamp: String? = null,
    val unreadCount: Int = 0,
    val createdAt: String
)

@Serializable
data class SendMessageRequest(
    val text: String,
    val userId: String? = null
)

@Serializable
data class ChatsResponse(
    val chats: List<Chat>
)

// Review Models
@Serializable
data class Review(
    @SerialName("_id")
    val id: String,
    val sellerId: String,
    val reviewerId: String,
    val rating: Int,
    val comment: String,
    val createdAt: String,
    val reviewer: User? = null
)

@Serializable
data class ReviewRequest(
    val sellerId: String,
    val rating: Int,
    val comment: String
)

@Serializable
data class ReviewsResponse(
    val reviews: List<Review>,
    val averageRating: Double,
    val totalReviews: Int
)
