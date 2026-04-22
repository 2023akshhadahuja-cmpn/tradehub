# TradeHub Android App - Development Guide

## Overview

TradeHub is a native Kotlin Android application built with Jetpack Compose. It's a marketplace application that connects buyers and sellers of antique items. The app has been built from the React version and fully integrated with the existing backend APIs.

## Architecture

The app follows MVVM (Model-View-ViewModel) architecture pattern with proper separation of concerns.

```
┌─────────────────────────────────────────────────────────────┐
│                         UI Layer                             │
│  (Compose Screens & Components)                              │
├─────────────────────────────────────────────────────────────┤
│                      ViewModel Layer                          │
│  (AuthViewModel, ItemViewModel, ChatViewModel, etc.)         │
├─────────────────────────────────────────────────────────────┤
│                      API Client Layer                         │
│  (ApiClient - HTTP requests to backend)                      │
├─────────────────────────────────────────────────────────────┤
│                      Backend API                              │
│  (Express.js REST API - hosted on Render)                    │
└─────────────────────────────────────────────────────────────┘
```

## Project Structure

```
app/src/main/java/com/example/tradehub/
├── MainActivity.kt                 # Entry point, handles auth state
├── Navigation.kt                   # Screen navigation and routing
├── api/
│   └── ApiClient.kt               # All API calls to backend
├── data/
│   └── Models.kt                  # Data classes for all entities
├── viewmodel/
│   └── ViewModels.kt              # State management (MVVM pattern)
└── ui/
    ├── theme/
    │   ├── Theme.kt               # App theming
    │   └── Color.kt               # Color palette
    └── screens/
        ├── AuthUI.kt              # Login/Signup screens
        └── Screens.kt             # All main app screens
```

## Key Components

### 1. Data Models (`data/Models.kt`)

Core data classes that mirror the backend:

```kotlin
data class User(...)          // User profile
data class Item(...)          // Product listing
data class Chat(...)          // Conversation
data class Review(...)        // Seller reviews
data class LoginResponse(...) // API response
```

### 2. API Client (`api/ApiClient.kt`)

Handles all HTTP communication with the backend:

```kotlin
// Authentication
suspend fun login(emailOrPhone: String, password: String): LoginResponse
suspend fun register(name: String, email: String, phone: String, password: String): LoginResponse
suspend fun getCurrentUser(): User

// Items
suspend fun getItems(category: String? = null, search: String? = null): List<Item>
suspend fun getItem(itemId: String): Item?
suspend fun createItem(item: ItemRequest): Item?
suspend fun updateItem(itemId: String, item: ItemRequest): Item?
suspend fun deleteItem(itemId: String): Boolean

// Chat
suspend fun getChats(): List<Chat>
suspend fun getChat(chatId: String): Chat?
suspend fun sendChatMessage(message: ChatMessageRequest): ChatMessage?

// Reviews
suspend fun getSellerReviews(sellerId: String): List<Review>
suspend fun addReview(review: ReviewRequest): Review?
```

### 3. ViewModels (`viewmodel/ViewModels.kt`)

Manages UI state using Kotlin Flows:

```kotlin
AuthViewModel {
    val currentUser: StateFlow<User?>
    val isAuthenticated: StateFlow<Boolean>
    val isLoading: StateFlow<Boolean>
    val error: StateFlow<String?>
    
    fun login(...)
    fun register(...)
    fun logout()
}

ItemViewModel {
    val items: StateFlow<List<Item>>
    val selectedItem: StateFlow<Item?>
    
    fun loadItems(...)
    fun selectItem(...)
    fun createItem(...)
    fun updateItem(...)
    fun deleteItem(...)
}

ChatViewModel {
    val chats: StateFlow<List<Chat>>
    val selectedChat: StateFlow<Chat?>
    
    fun loadChats()
    fun selectChat(...)
    fun sendMessage(...)
}

ReviewViewModel {
    val reviews: StateFlow<List<Review>>
    
    fun loadSellerReviews(...)
    fun addReview(...)
}
```

### 4. UI Screens

#### Authentication Screen (`ui/screens/AuthUI.kt`)
- Login and Sign Up tabs
- Form validation
- Error handling
- Loading states

#### Browse/Search Screen
- Grid view of products
- Search functionality
- Filter by category
- Product cards with ratings

#### Item Detail Screen
- Full item information
- Seller details and rating
- Message seller button
- Item images and description

#### Chat Screen
- List of conversations
- Unread message badges
- Last message preview
- Message timestamps

#### Profile Screen
- User information
- Seller rating (if applicable)
- Account details
- Logout button

#### Seller Dashboard
- List of user's listings
- View count and status
- Create new listing button
- Edit/Delete options

#### Settings Screen
- Account settings
- Privacy options
- Notifications
- App information

## Data Flow

### 1. User Login Flow
```
User enters credentials
    ↓
AuthViewModel.login() → ApiClient.login()
    ↓ (API call)
Backend validates & returns token
    ↓
Token stored in SharedPreferences
    ↓
CurrentUser fetched & stored in ViewModel
    ↓
isAuthenticated state = true
    ↓
UI shows MainAppNavigation instead of AuthScreen
```

### 2. Browsing Items Flow
```
MainAppNavigation composable mounts
    ↓
ItemViewModel.loadItems() → ApiClient.getItems()
    ↓ (API call)
Backend returns list of items
    ↓
items StateFlow updated
    ↓
SearchScreen recomposes with new items
    ↓
User sees product grid
    ↓
User clicks item
    ↓
ItemViewModel.selectItem(itemId)
    ↓
Item details fetched and displayed
```

### 3. Chat Flow
```
User clicks "Message Seller"
    ↓
ChatViewModel.sendMessage(sellerId, itemId, message)
    ↓ (API call)
Backend stores message and returns Chat object
    ↓
Chat reloaded via ChatViewModel.loadChats()
    ↓
Messages displayed in ChatScreen
```

## State Management

The app uses **Kotlin StateFlow** for reactive state management:

```kotlin
// In ViewModel
private val _items = MutableStateFlow<List<Item>>(emptyList())
val items: StateFlow<List<Item>> = _items.asStateFlow()

// In Composable
val items by itemViewModel.items.collectAsState()
```

Benefits:
- Automatic recomposition when state changes
- Lifecycle-aware (survives configuration changes)
- Type-safe
- Observable pattern

## Backend Integration

### API Base URL
```kotlin
const val BASE_URL = "https://marketplace-backend-vtqh.onrender.com"
```

### Authentication
All authenticated requests include:
```
Header: Authorization: Bearer {token}
```

### Error Handling
- Network errors gracefully caught
- API error messages displayed to user
- Loading states managed per ViewModel
- Automatic logout on invalid token

## Navigation

Uses Compose's built-in state management:

```kotlin
var currentScreen by remember { mutableStateOf("search") }

// Navigation buttons update currentScreen
when(currentScreen) {
    "search" → SearchScreenComponent(...)
    "itemDetail" → ItemDetailScreenComponent(...)
    "chat" → ChatScreenComponent(...)
    "sell" → SellerDashboardComponent(...)
    "profile" → ProfileScreenComponent(...)
    "settings" → SettingsScreenComponent(...)
}
```

## Building & Running

### Prerequisites
- Android Studio Arctic Fox or later
- Kotlin 1.8+
- Android SDK 23+ (minSdk)

### Build
```bash
./gradlew build
```

### Run on Device/Emulator
```bash
./gradlew installDebug
```

Or in Android Studio: Run → Run 'app'

## Features Implemented

✅ **Authentication**
- Login with email/phone
- User registration
- Token-based auth
- Remember login state

✅ **Browse Products**
- Grid view of all items
- Search functionality
- Filter by category
- View ratings and reviews

✅ **Product Details**
- Full product information
- Seller information & rating
- Message seller button
- Detailed description

✅ **Messaging**
- Chat with sellers
- View conversation history
- Unread message count
- Real-time updates

✅ **User Profile**
- View user information
- Seller rating display
- Account management
- Logout functionality

✅ **Seller Dashboard**
- View own listings
- Listing statistics
- Create new listings
- Manage inventory

✅ **Reviews**
- View seller reviews
- Rating display
- Leave reviews

## Future Enhancements

- [ ] Image upload for listings
- [ ] Real-time chat with WebSocket
- [ ] Push notifications
- [ ] Payment integration
- [ ] Bidding system for auctions
- [ ] Advanced search filters
- [ ] User favorites / wishlist
- [ ] Order tracking
- [ ] Seller analytics dashboard

## Troubleshooting

### Network Errors
If API calls fail:
1. Check internet connection
2. Verify backend is running at `https://marketplace-backend-vtqh.onrender.com`
3. Check logcat for network errors

### Build Errors
```bash
# Clean build
./gradlew clean

# Rebuild
./gradlew build
```

### State Not Updating
- Ensure `collectAsState()` is used in Composables
- Check that ViewModel is created with `viewModel()`
- Verify StateFlow is being updated in ViewModel

## Testing

Run unit tests:
```bash
./gradlew test
```

Run instrumented tests (on device):
```bash
./gradlew connectedAndroidTest
```

## Code Style

The app follows:
- Kotlin naming conventions
- Compose best practices
- Clean Architecture principles
- SOLID principles

## Support

For issues or questions:
1. Check logcat output for errors
2. Verify backend API is operational
3. Review this documentation
4. Check GitHub issues

## License

This is part of the TradeHub marketplace platform.

---

**Last Updated**: February 2026
**Backend URL**: https://marketplace-backend-vtqh.onrender.com
