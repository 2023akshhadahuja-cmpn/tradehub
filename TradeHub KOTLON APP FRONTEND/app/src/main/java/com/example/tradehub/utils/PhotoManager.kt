package com.example.tradehub.utils

import android.content.Context
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream

object PhotoManager {
    /**
     * Save bitmap to a file in the app's cache directory
     */
    suspend fun saveImageToFile(context: Context, uri: Uri, fileName: String): File? {
        return withContext(Dispatchers.IO) {
            try {
                val inputStream = context.contentResolver.openInputStream(uri) ?: return@withContext null
                val file = File(context.cacheDir, fileName)
                val outputStream = FileOutputStream(file)
                
                inputStream.use { input ->
                    outputStream.use { output ->
                        input.copyTo(output)
                    }
                }
                file
            } catch (e: Exception) {
                e.printStackTrace()
                null
            }
        }
    }

    /**
     * Get file size in MB
     */
    fun getFileSizeInMB(file: File): Double {
        return file.length() / (1024.0 * 1024.0)
    }

    /**
     * Check if file size is acceptable (max 5MB)
     */
    fun isFileSizeAcceptable(file: File, maxSizeMB: Double = 5.0): Boolean {
        return getFileSizeInMB(file) <= maxSizeMB
    }
}

/**
 * Composable to launch image picker from gallery
 */
@Composable
fun rememberGalleryLauncher(onImageSelected: (Uri) -> Unit) = 
    rememberLauncherForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri ->
        uri?.let { onImageSelected(it) }
    }

/**
 * Composable to launch multiple images picker
 */
@Composable
fun rememberMultipleImagesLauncher(onImagesSelected: (List<Uri>) -> Unit) =
    rememberLauncherForActivityResult(
        ActivityResultContracts.GetMultipleContents()
    ) { uris ->
        if (uris.isNotEmpty()) {
            onImagesSelected(uris)
        }
    }

/**
 * Composable to launch camera
 */
@Composable
fun rememberCameraLauncher(onImageCaptured: (Uri) -> Unit): Pair<
    androidx.activity.result.ActivityResultLauncher<Uri>,
    (File) -> Uri
> {
    val context = androidx.compose.ui.platform.LocalContext.current
    
    val cameraLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.TakePicture()
    ) { success ->
        if (success) {
            // Image was captured and saved to the provided URI
        }
    }
    
    val createImageUri = { file: File ->
        androidx.core.content.FileProvider.getUriForFile(
            context,
            "${context.packageName}.fileprovider",
            file
        )
    }
    
    return Pair(cameraLauncher, createImageUri)
}
