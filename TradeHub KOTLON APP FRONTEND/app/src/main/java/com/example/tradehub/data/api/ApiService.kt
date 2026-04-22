package com.example.tradehub.data.api

import com.example.tradehub.data.models.*
import retrofit2.Response
import retrofit2.http.*

interface ApiService {
    
    // Auth endpoints
    @POST("api/auth/register")
    suspend fun register(@Body request: RegisterRequest): Response<AuthResponse>
    
    @POST("api/auth/login")
    suspend fun login(@Body request: LoginRequest): Response<AuthResponse>
    
    @GET("api/auth/me")
    suspend fun getCurrentUser(@Header("Authorization") token: String): Response<User>
    
    @PUT("api/auth/profile")
    suspend fun updateProfile(
        @Header("Authorization") token: String,
        @Body request: UpdateProfileRequest
    ): Response<User>
    
    // Item endpoints
    @GET("api/items")
    suspend fun getItems(
        @Query("category") category: String? = null,
        @Query("search") search: String? = null,
        @Query("minPrice") minPrice: Double? = null,
        @Query("maxPrice") maxPrice: Double? = null,
        @Query("condition") condition: String? = null
    ): Response<ItemsResponse>
    
    @GET("api/items/{id}")
    suspend fun getItem(@Path("id") itemId: String): Response<Item>
    
    @POST("api/items")
    suspend fun createItem(
        @Header("Authorization") token: String,
        @Body request: CreateItemRequest
    ): Response<Item>
    
    @PUT("api/items/{id}")
    suspend fun updateItem(
        @Header("Authorization") token: String,
        @Path("id") itemId: String,
        @Body request: UpdateItemRequest
    ): Response<Item>
    
    @DELETE("api/items/{id}")
    suspend fun deleteItem(
        @Header("Authorization") token: String,
        @Path("id") itemId: String
    ): Response<Unit>
    
    @GET("api/items/seller/{sellerId}")
    suspend fun getSellerItems(@Path("sellerId") sellerId: String): Response<ItemsResponse>
    
    // Chat endpoints
    @GET("api/chats")
    suspend fun getChats(@Header("Authorization") token: String): Response<ChatsResponse>
    
    @GET("api/chats/{id}")
    suspend fun getChat(
        @Header("Authorization") token: String,
        @Path("id") chatId: String
    ): Response<Chat>
    
    @POST("api/chats/{itemId}")
    suspend fun createOrGetChat(
        @Header("Authorization") token: String,
        @Path("itemId") itemId: String
    ): Response<Chat>
    
    @POST("api/chats/{id}/messages")
    suspend fun sendMessage(
        @Header("Authorization") token: String,
        @Path("id") chatId: String,
        @Body request: SendMessageRequest
    ): Response<Message>
    
    @PUT("api/chats/{id}/read")
    suspend fun markChatAsRead(
        @Header("Authorization") token: String,
        @Path("id") chatId: String
    ): Response<Unit>
    
    // Review endpoints
    @GET("api/reviews/seller/{sellerId}")
    suspend fun getSellerReviews(@Path("sellerId") sellerId: String): Response<ReviewsResponse>
    
    @POST("api/reviews")
    suspend fun createReview(
        @Header("Authorization") token: String,
        @Body request: CreateReviewRequest
    ): Response<Review>
}
