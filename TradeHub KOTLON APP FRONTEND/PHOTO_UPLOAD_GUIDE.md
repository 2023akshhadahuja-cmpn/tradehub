# Photo Upload Features - TradeHub Android App

## Overview
The TradeHub Android app now includes comprehensive photo upload capabilities using the device camera and gallery.

## Features Added

### Permissions
- **CAMERA** - Take photos with device camera
- **READ_EXTERNAL_STORAGE** - Access gallery on Android < 13
- **READ_MEDIA_IMAGES** - Access gallery on Android 13+
- **INTERNET** - Upload photos to backend API

### Utilities

#### PhotoManager.kt
- `saveImageToFile()` - Save image from URI to app cache
- `getFileSizeInMB()` - Check file size
- `isFileSizeAcceptable()` - Validate file size (max 5MB)
- `rememberGalleryLauncher()` - Composable for gallery picker
- `rememberCameraLauncher()` - Composable for camera capture

#### ImageUploadHelper.kt
- `fileToMultipartBody()` - Convert file to multipart form data
- `createRequestBody()` - Create request body for form fields
- `isValidImageFile()` - Validate image format and size
- `getHumanReadableFileSize()` - Format file size for display

### UI Components (PhotoPicker.kt)

#### ImagePickerButton
Simple button to pick image from gallery
```kotlin
ImagePickerButton(
    onImageSelected = { uri -> handleImage(uri) },
    label = "Pick Image"
)
```

#### CameraButton
Button to take photo with device camera
```kotlin
CameraButton(
    onImageCapture = { uri -> handleImage(uri) },
    label = "Take Photo"
)
```

#### ImagePreview
Display selected image with remove button
```kotlin
ImagePreview(
    imageUri = selectedImageUri,
    onRemoveImage = { selectedImageUri = null },
    showRemoveButton = true
)
```

#### MultipleImagePicker
Select multiple images (up to 5 by default)
```kotlin
MultipleImagePicker(
    selectedImages = imageList,
    onImagesSelected = { images -> imageList = images },
    maxImages = 5
)
```

### Repository Upload Functions

#### ItemRepository
```kotlin
uploadItemImage(
    token: String,
    itemId: String,
    imageFile: File
): Result<String> // Returns image URL
```

#### ChatRepository
```kotlin
uploadChatImage(
    token: String,
    recipientId: String,
    imageFile: File
): Result<ChatMessage>
```

#### AuthRepository
```kotlin
uploadProfileAvatar(
    token: String,
    avatarFile: File
): Result<User>
```

## API Integration

### Backend Endpoints Required
- `POST /api/items/upload-image` - Upload item photo
- `POST /api/profile/upload-avatar` - Upload profile avatar
- `POST /api/chats/upload-image` - Upload chat image

### Image Upload Format
All uploads use multipart/form-data:
```
Request:
  Field: Authorization (Bearer token)
  Field: itemId or recipientId (in form data)
  File: image (JPEG/PNG/WebP, max 5MB)

Response:
  JSON with imageUrl or ChatMessage object
```

## Usage Example

```kotlin
@Composable
fun CreateItemScreen() {
    val context = LocalContext.current
    val viewModel = hiltViewModel<MarketplaceViewModel>()
    var selectedImageUri by remember { mutableStateOf<Uri?>(null) }
    var isUploading by remember { mutableStateOf(false) }

    val photoPickerLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri ->
        uri?.let { selectedImageUri = it }
    }

    Column {
        ImagePickerButton(
            onImageSelected = { selectedImageUri = it },
            label = "Pick Item Photo"
        )

        selectedImageUri?.let {
            ImagePreview(
                imageUri = it,
                onRemoveImage = { selectedImageUri = null }
            )
        }

        Button(
            onClick = {
                selectedImageUri?.let { uri ->
                    LaunchedEffect(Unit) {
                        isUploading = true
                        val file = PhotoManager.saveImageToFile(
                            context,
                            uri,
                            "item_${System.currentTimeMillis()}.jpg"
                        )
                        file?.let {
                            val result = viewModel.uploadItemImage(
                                itemId = "item123",
                                imageFile = it
                            )
                            isUploading = false
                        }
                    }
                }
            },
            enabled = !isUploading
        ) {
            Text(if (isUploading) "Uploading..." else "Upload Image")
        }
    }
}
```

## File Structure
```
app/src/main/
├── java/com/example/tradehub/
│   ├── components/
│   │   └── PhotoPicker.kt         # UI components
│   ├── utils/
│   │   ├── PhotoManager.kt        # Photo management
│   │   └── ImageUploadHelper.kt   # Upload utilities
│   ├── network/
│   │   └── ApiService.kt          # Upload endpoints
│   └── repository/
│       └── Repositories.kt        # Upload functions
├── res/
│   └── xml/
│       └── file_paths.xml         # FileProvider config
└── AndroidManifest.xml            # Permissions
```

## Dependencies
- androidx.activity:activity-ktx
- androidx.compose.material:material-icons-extended
- io.coil-kt:coil-compose (image loading)
- retrofit2 with okhttp (already included)

## Best Practices
1. Always validate file size before upload
2. Show loading indicator during upload
3. Handle errors gracefully with user feedback
4. Clear temp files after successful upload
5. Request permissions before accessing camera/gallery
6. Use FileProvider for security (API 24+)

## Notes
- Images are cached in app cache directory until upload succeeds
- Maximum file size is 5MB (configurable)
- Supported formats: JPEG, PNG, WebP
- All uploads require authentication token
- FileProvider is configured in AndroidManifest.xml
