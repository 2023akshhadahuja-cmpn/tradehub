package com.example.tradehub.data.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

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
data class AuthResponse(
    val token: String,
    val user: User
)

@Serializable
data class UpdateProfileRequest(
    val name: String? = null,
    val phoneNumber: String? = null,
    val address: String? = null,
    val profilePicture: String? = null
)
