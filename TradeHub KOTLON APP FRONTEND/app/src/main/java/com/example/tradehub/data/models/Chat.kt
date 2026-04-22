package com.example.tradehub.data.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Message(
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
    val messages: List<Message> = emptyList(),
    val lastMessage: String? = null,
    val lastMessageTimestamp: String? = null,
    val unreadCount: Int = 0,
    val createdAt: String
)

@Serializable
data class SendMessageRequest(
    val content: String
)

@Serializable
data class ChatsResponse(
    val chats: List<Chat>
)
