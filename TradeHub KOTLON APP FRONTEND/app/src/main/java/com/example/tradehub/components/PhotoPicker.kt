package com.example.tradehub.components

import android.Manifest
import android.content.Context
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.Image
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.tradehub.utils.ImageUploadHelper
import com.example.tradehub.utils.PhotoManager
import java.io.File

@Composable
fun ImagePickerButton(
    onImageSelected: (Uri) -> Unit,
    modifier: Modifier = Modifier,
    label: String = "Pick Image"
) {
    val context = LocalContext.current
    
    val galleryLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri ->
        uri?.let { onImageSelected(it) }
    }

    Button(
        onClick = { galleryLauncher.launch("image/*") },
        modifier = modifier
    ) {
        Icon(Icons.Default.Image, contentDescription = "Gallery", Modifier.size(20.dp))
        Spacer(Modifier.width(8.dp))
        Text(label)
    }
}

@Composable
fun CameraButton(
    onImageCapture: (Uri) -> Unit,
    modifier: Modifier = Modifier,
    label: String = "Take Photo"
) {
    val context = LocalContext.current
    var cameraImageUri by remember { mutableStateOf<Uri?>(null) }

    val cameraLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.TakePicture()
    ) { success ->
        if (success && cameraImageUri != null) {
            onImageCapture(cameraImageUri!!)
        }
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            val file = File(context.cacheDir, "temp_camera_${System.currentTimeMillis()}.jpg")
            val uri = androidx.core.content.FileProvider.getUriForFile(
                context,
                "${context.packageName}.fileprovider",
                file
            )
            cameraImageUri = uri
            cameraLauncher.launch(uri)
        }
    }

    Button(
        onClick = {
            permissionLauncher.launch(Manifest.permission.CAMERA)
        },
        modifier = modifier
    ) {
        Icon(Icons.Default.CameraAlt, contentDescription = "Camera", Modifier.size(20.dp))
        Spacer(Modifier.width(8.dp))
        Text(label)
    }
}

@Composable
fun PhotoPickerDialog(
    onImageSelected: (Uri) -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Select Photo Source") },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    "Choose how you want to upload a photo",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Gray
                )
            }
        },
        confirmButton = {
            ImagePickerButton(
                onImageSelected = { uri ->
                    onImageSelected(uri)
                    onDismiss()
                },
                label = "Gallery"
            )
        },
        dismissButton = {
            CameraButton(
                onImageCapture = { uri ->
                    onImageSelected(uri)
                    onDismiss()
                },
                label = "Camera"
            )
        }
    )
}

@Composable
fun ImagePreview(
    imageUri: Uri?,
    onRemoveImage: () -> Unit = {},
    modifier: Modifier = Modifier,
    showRemoveButton: Boolean = true
) {
    if (imageUri != null) {
        Box(
            modifier = modifier
                .fillMaxWidth()
                .height(200.dp)
                .border(1.dp, Color.Gray, RoundedCornerShape(8.dp))
                .background(Color(0xFFF5F5F5)),
            contentAlignment = Alignment.Center
        ) {
            Text("Image Selected", color = Color.Gray)

            if (showRemoveButton) {
                Button(
                    onClick = onRemoveImage,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(8.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Red.copy(alpha = 0.7f)
                    ),
                    contentPadding = PaddingValues(4.dp)
                ) {
                    Text("✕", color = Color.White, textAlign = TextAlign.Center)
                }
            }
        }
    }
}

@Composable
fun MultipleImagePicker(
    selectedImages: List<Uri> = emptyList(),
    onImagesSelected: (List<Uri>) -> Unit,
    maxImages: Int = 5,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var showDialog by remember { mutableStateOf(false) }

    val multipleImagesLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.GetMultipleContents()
    ) { uris ->
        val newImages = (selectedImages + uris).take(maxImages)
        onImagesSelected(newImages)
    }

    Column(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                "Photos (${selectedImages.size}/$maxImages)",
                style = MaterialTheme.typography.titleSmall
            )

            if (selectedImages.size < maxImages) {
                IconButton(
                    onClick = { multipleImagesLauncher.launch("image/*") }
                ) {
                    Icon(Icons.Default.Add, contentDescription = "Add photo")
                }
            }
        }

        LazyVerticalGrid(
            columns = GridCells.Fixed(3),
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(selectedImages.size) { index ->
                ImageThumbnail(
                    imageUri = selectedImages[index],
                    onRemove = {
                        onImagesSelected(selectedImages.filterIndexed { i, _ -> i != index })
                    }
                )
            }
        }
    }
}

@Composable
private fun ImageThumbnail(
    imageUri: Uri,
    onRemove: () -> Unit
) {
    Box(
        modifier = Modifier
            .size(100.dp)
            .border(1.dp, Color.Gray, RoundedCornerShape(8.dp))
            .clickable { onRemove() },
        contentAlignment = Alignment.Center
    ) {
        Text("Image", color = Color.Gray, textAlign = TextAlign.Center)
    }
}


