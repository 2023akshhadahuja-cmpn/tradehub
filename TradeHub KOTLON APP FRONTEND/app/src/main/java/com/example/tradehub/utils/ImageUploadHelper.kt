package com.example.tradehub.utils

import okhttp3.MediaType.Companion.toMediaType
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.File

object ImageUploadHelper {
    /**
     * Convert file to multipart body for image upload
     */
    fun fileToMultipartBody(file: File, fieldName: String = "image"): MultipartBody.Part {
        val mediaType = "image/jpeg".toMediaType()
        val requestBody = file.asRequestBody(mediaType)
        return MultipartBody.Part.createFormData(fieldName, file.name, requestBody)
    }

    /**
     * Create request body for form field
     */
    fun createStringPart(fieldName: String, value: String): MultipartBody.Part {
        return MultipartBody.Part.createFormData(fieldName, value)
    }

    /**
     * Create request body for single value
     */
    fun createRequestBody(value: String): okhttp3.RequestBody {
        return value.toRequestBody("text/plain".toMediaType())
    }

    /**
     * Validate image file
     */
    fun isValidImageFile(file: File): Boolean {
        return file.exists() && 
               file.isFile && 
               (file.extension.lowercase() in listOf("jpg", "jpeg", "png", "webp")) &&
               file.length() <= 5 * 1024 * 1024 // Max 5MB
    }

    /**
     * Get human-readable file size
     */
    fun getHumanReadableFileSize(bytes: Long): String {
        return when {
            bytes < 1024 -> "$bytes B"
            bytes < 1024 * 1024 -> "${bytes / 1024} KB"
            else -> "${bytes / (1024 * 1024)} MB"
        }
    }
}
