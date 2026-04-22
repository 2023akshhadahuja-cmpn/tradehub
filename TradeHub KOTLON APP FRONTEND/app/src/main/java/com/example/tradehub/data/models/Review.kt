package com.example.tradehub.data.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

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
data class CreateReviewRequest(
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
