# TradeHub Kotlin Android Setup Guide

## Quick Start

### 1. Open Project in Android Studio
```bash
# Navigate to the project
cd c:\Users\Admin\AndroidStudioProjects\TradeHub
```

### 2. Sync Gradle
- Android Studio will automatically sync when you open the project
- If not: File → Sync Now

### 3. Run the App
**Option A: Using Android Studio**
- Click the green Play button (Run)
- Select a device or emulator
- Wait for app to build and launch

**Option B: Using Terminal**
```bash
./gradlew installDebug
```

## What's Been Implemented

### ✅ Complete Architecture
- **API Client**: Full REST API integration with backend
- **Data Models**: All business entities (User, Item, Chat, Review)
- **ViewModels**: State management for all screens
- **UI Components**: All 6 main screens built with Compose
- **Navigation**: Bottom navigation with 5 tabs
- **Authentication**: Login/Signup with token-based auth

### ✅ Features Ready to Use

#### 1. **Authentication Screen** (`ui/screens/AuthUI.kt`)
- Login with email/phone + password
- Sign up with name, email, phone, password
- Form validation
- Error message display
- Loading indicators

#### 2. **Browse Screen** (`ui/screens/Screens.kt`)
- Grid view of products
- Product cards with image placeholder, title, price, rating
- Search bar (placeholder for search logic)
- Pull-to-refresh functionality
- Click to view details

#### 3. **Item Detail Screen**
- Full item information
- Seller card with name and rating
- Description display
- Message seller button
- Back navigation

#### 4. **Chat Screen**
- List of all conversations
- Avatar placeholders
- Last message preview
- Unread message count badge
- Click to open conversation

#### 5. **Profile Screen**
- User avatar
- Name and email display
- Seller rating (if seller)
- Logout button

#### 6. **Seller Dashboard**
- View all listings
- Product image placeholders
- Title and price
- View count display
- Create new listing button

#### 7. **Settings Screen**
- Account settings option
- Privacy & security option
- Notifications option
- About app option
- Logout button

## API Endpoints Implemented

All endpoints in `api/ApiClient.kt`:

### Authentication
- `POST /api/auth/login` - Login
- `POST /api/auth/register` - Register
- `GET /api/auth/me` - Get current user

### Items
- `GET /api/items` - Get all items
- `GET /api/items/:id` - Get item details
- `POST /api/items` - Create listing
- `PUT /api/items/:id` - Update listing
- `DELETE /api/items/:id` - Delete listing

### Chat
- `GET /api/chats` - Get all conversations
- `GET /api/chats/:id` - Get specific chat
- `POST /api/chats/message` - Send message

### Reviews
- `GET /api/reviews/seller/:id` - Get seller reviews
- `POST /api/reviews` - Create review

## File Structure Overview

```
TradeHub/
├── app/
│   └── src/
│       └── main/
│           ├── java/com/example/tradehub/
│           │   ├── MainActivity.kt          # Entry point
│           │   ├── Navigation.kt            # Screen routing
│           │   ├── api/
│           │   │   └── ApiClient.kt        # API calls (275+ lines)
│           │   ├── data/
│           │   │   └── Models.kt           # Data classes
│           │   ├── viewmodel/
│           │   │   └── ViewModels.kt       # State management
│           │   └── ui/
│           │       ├── screens/
│           │       │   ├── AuthUI.kt       # Auth screens (430+ lines)
│           │       │   └── Screens.kt      # All main screens (700+ lines)
│           │       └── theme/
│           │           ├── Theme.kt
│           │           └── Color.kt
│           └── res/
│               └── layout/
└── build.gradle.kts
```

## Backend Configuration

The app is pre-configured to connect to:
```
https://marketplace-backend-vtqh.onrender.com
```

To change backend URL, edit `api/ApiClient.kt`:
```kotlin
companion object {
    private const val BASE_URL = "https://your-backend-url.com"
}
```

## Authentication Flow

1. **User Registers/Logs In**
   ```
   AuthUI → AuthViewModel.login() → ApiClient.login() → Backend
   ```

2. **Token Storage**
   ```
   Token saved to SharedPreferences
   Used for all subsequent API requests
   ```

3. **Auto Login**
   ```
   On app startup, MainActivity checks for saved token
   If valid, user is logged in automatically
   ```

## Screen Navigation

Bottom NavigationBar with 5 tabs:

```
┌─────────────────────────────┐
│      Browse Listings        │ ← Default screen
├─────────────────────────────┤
│    Message → Item Details   │ ← From item detail
├─────────────────────────────┤
│        Chat List            │ ← Conversations
├─────────────────────────────┤
│      Seller Dashboard       │ ← Manage listings
├─────────────────────────────┤
│    Profile & Settings       │ ← Account options
└─────────────────────────────┘
```

User can click back to return to browse screen from any detail screen.

## Customization Guide

### Change App Theme
Edit `ui/theme/Color.kt`:
```kotlin
val Primary = Color(0xffbb4d00)       // Orange
val Secondary = Color(0xff0a0a0a)    // Dark
val Background = Color.White
```

### Add New API Endpoint
1. Add method to `ApiClient` class
2. Create corresponding method in ViewModel
3. Add UI in appropriate screen file

### Add New Screen
1. Create Composable in `ui/screens/Screens.kt`
2. Add navigation case in `Navigation.kt`
3. Add BottomNavigationBar item if needed

## Testing the App

### Test Login
- Email: `test@example.com`
- Password: `password`

Or create a new account during signup.

### Test Browsing
After login, the Browse screen shows all products from backend.

### Test Messaging
Click on any product → "Message Seller" button → Opens chat

## Debugging

### View Logs
```bash
./gradlew logcat
```

Or in Android Studio: View → Tool Windows → Logcat

### Network Debugging
All network calls logged to logcat with tag: `ApiClient`

Look for:
```
ApiClient: Login error
ApiClient: Get items error
ApiClient: Send message error
```

## Common Issues & Fixes

### Build fails with Kotlin errors
```bash
./gradlew clean build
```

### App crashes on startup
- Check logcat for detailed error
- Ensure backend URL is correct
- Verify internet connection

### API calls failing
- Check backend is running
- Verify network connectivity
- Check token is being sent correctly

### Login not persisting
- Ensure SharedPreferences permission is present in AndroidManifest.xml
- Check token is being saved properly

## Next Steps

1. **Test all screens** - Navigate through the entire app
2. **Test API calls** - Login, browse items, send messages
3. **Customize UI** - Colors, fonts, sizes to match brand
4. **Add features** - Image upload, real-time chat, notifications
5. **Deploy to Play Store** - Release build configuration

## Key Dependencies

- **Jetpack Compose**: UI framework
- **Lifecycle**: State management
- **Coroutines**: Async operations
- **Material3**: Design system

All dependencies already configured in `build.gradle.kts`

## Important Notes

- App uses **HTTP to backend** - ensure CORS is enabled
- Token stored in **SharedPreferences** (simple) - consider DataStore for production
- Images use **placeholders** - add Coil/Glide for real image loading
- **No database**- all data fetched from API

## Support Resources

- 📚 [Kotlin Documentation](https://kotlinlang.org/docs/)
- 🎨 [Compose Documentation](https://developer.android.com/jetpack/compose)
- 🏗️ [Architecture Guide](./KOTLIN_DEVELOPMENT_GUIDE.md)
- 📱 [Android Best Practices](https://developer.android.com/guide)

---

**Ready to build!** 🚀

For detailed architecture and API documentation, see `KOTLIN_DEVELOPMENT_GUIDE.md`
