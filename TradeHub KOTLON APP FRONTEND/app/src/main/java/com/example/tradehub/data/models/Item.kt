package com.example.tradehub.data.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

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
data class CreateItemRequest(
    val title: String,
    val description: String,
    val price: Double,
    val category: String,
    val images: List<String>,
    val condition: String,
    val location: String?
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
