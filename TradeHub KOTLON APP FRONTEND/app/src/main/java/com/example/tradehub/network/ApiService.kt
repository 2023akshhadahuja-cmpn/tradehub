package com.example.tradehub.network

import retrofit2.Response
import retrofit2.http.*

interface ApiService {
    // Auth Endpoints
    @POST("api/auth/register")
    suspend fun register(@Body request: RegisterRequest): Response<AuthResponse>
    
    @POST("api/auth/login")
    suspend fun login(@Body request: LoginRequest): Response<AuthResponse>

    @GET("api/auth/me")
    suspend fun getCurrentUser(@Header("Authorization") token: String): Response<User>
    
    @POST("api/auth/change-email")
    suspend fun changeEmail(
        @Header("Authorization") token: String,
        @Body request: Map<String, String>
    ): Response<User>
    
    @POST("api/auth/change-password")
    suspend fun changePassword(
        @Header("Authorization") token: String,
        @Body request: Map<String, String>
    ): Response<Unit>

    @POST("api/auth/reset-password")
    suspend fun resetPassword(
        @Body request: Map<String, String>
    ): Response<Unit>

    // Item Endpoints
    @GET("api/items")
    suspend fun getItems(
        @Query("category") category: String? = null,
        @Query("search") search: String? = null,
        @Query("minPrice") minPrice: Double? = null,
        @Query("maxPrice") maxPrice: Double? = null,
        @Query("condition") condition: String? = null
    ): Response<ItemsResponse>

    @GET("api/items/{id}")
    suspend fun getItemById(@Path("id") itemId: String): Response<Item>

    @GET("api/items/my/items")
    suspend fun getMyItems(@Header("Authorization") token: String): Response<ItemsResponse>

    @POST("api/items")
    suspend fun createItem(
        @Header("Authorization") token: String,
        @Body request: ItemRequest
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
    
    @PUT("api/items/{id}/mark-sold")
    suspend fun markItemAsSold(
        @Header("Authorization") token: String,
        @Path("id") itemId: String
    ): Response<Item>

    // Chat Endpoints
    @GET("api/chats")
    suspend fun getChats(@Header("Authorization") token: String): Response<ChatsResponse>

    @GET("api/chats/{userId}")
    suspend fun getChatMessages(
        @Header("Authorization") token: String,
        @Path("userId") userId: String
    ): Response<Chat>

    @POST("api/chats/send")
    suspend fun sendMessage(
        @Header("Authorization") token: String,
        @Body request: SendMessageRequest
    ): Response<ChatMessage>
    
    @PUT("api/chats/{userId}/mark-read")
    suspend fun markChatAsRead(
        @Header("Authorization") token: String,
        @Path("userId") userId: String
    ): Response<Unit>

    // Review Endpoints
    @GET("api/reviews/seller/{sellerId}")
    suspend fun getSellerReviews(@Path("sellerId") sellerId: String): Response<ReviewsResponse>

    @GET("api/reviews/seller/{sellerId}/rating")
    suspend fun getSellerRating(@Path("sellerId") sellerId: String): Response<Map<String, Any>>

    @GET("api/reviews/my-reviews")
    suspend fun getMyReviews(@Header("Authorization") token: String): Response<ReviewsResponse>

    @POST("api/reviews")
    suspend fun addReview(
        @Header("Authorization") token: String,
        @Body request: ReviewRequest
    ): Response<Review>

    @PUT("api/reviews/{reviewId}")
    suspend fun updateReview(
        @Header("Authorization") token: String,
        @Path("reviewId") reviewId: String,
        @Body request: ReviewRequest
    ): Response<Review>

    @DELETE("api/reviews/{reviewId}")
    suspend fun deleteReview(
        @Header("Authorization") token: String,
        @Path("reviewId") reviewId: String
    ): Response<Unit>

    // Image Upload Endpoints
    @Multipart
    @POST("api/items/upload-image")
    suspend fun uploadItemImage(
        @Header("Authorization") token: String,
        @Part("itemId") itemId: okhttp3.RequestBody,
        @Part image: okhttp3.MultipartBody.Part
    ): Response<Map<String, String>>

    @Multipart
    @POST("api/profile/upload-avatar")
    suspend fun uploadProfileAvatar(
        @Header("Authorization") token: String,
        @Part image: okhttp3.MultipartBody.Part
    ): Response<User>

    @Multipart
    @POST("api/chats/upload-image")
    suspend fun uploadChatImage(
        @Header("Authorization") token: String,
        @Part("recipientId") recipientId: okhttp3.RequestBody,
        @Part image: okhttp3.MultipartBody.Part
    ): Response<ChatMessage>
}
