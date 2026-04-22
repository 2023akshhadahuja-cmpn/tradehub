package com.example.tradehub.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tradehub.network.Chat
import com.example.tradehub.network.Item
import com.example.tradehub.network.Review
import com.example.tradehub.network.getApiService
import com.example.tradehub.repository.ChatRepository
import com.example.tradehub.repository.ItemRepository
import com.example.tradehub.repository.ReviewRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MarketplaceViewModel : ViewModel() {
    private val itemRepository = ItemRepository(getApiService())
    private val chatRepository = ChatRepository(getApiService())
    private val reviewRepository = ReviewRepository(getApiService())

    // Items State
    private val _items = MutableStateFlow<List<Item>>(emptyList())
    val items: StateFlow<List<Item>> = _items.asStateFlow()

    private val _myItems = MutableStateFlow<List<Item>>(emptyList())
    val myItems: StateFlow<List<Item>> = _myItems.asStateFlow()

    private val _selectedItem = MutableStateFlow<Item?>(null)
    val selectedItem: StateFlow<Item?> = _selectedItem.asStateFlow()

    // Chats State
    private val _chats = MutableStateFlow<List<Chat>>(emptyList())
    val chats: StateFlow<List<Chat>> = _chats.asStateFlow()

    private val _selectedChat = MutableStateFlow<Chat?>(null)
    val selectedChat: StateFlow<Chat?> = _selectedChat.asStateFlow()

    // Reviews State
    private val _reviews = MutableStateFlow<List<Review>>(emptyList())
    val reviews: StateFlow<List<Review>> = _reviews.asStateFlow()

    // Common State
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    // Items Operations
    fun loadItems(page: Int = 1, limit: Int = 20, category: String? = null, search: String? = null) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            try {
                val result = itemRepository.getItems(page, limit, category, search)
                result.onSuccess { items ->
                    _items.value = items
                }
                result.onFailure { exception ->
                    _error.value = exception.message ?: "Failed to load items"
                }
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun loadItemById(itemId: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            try {
                val result = itemRepository.getItemById(itemId)
                result.onSuccess { item ->
                    _selectedItem.value = item
                }
                result.onFailure { exception ->
                    _error.value = exception.message ?: "Failed to load item"
                }
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun loadMyItems(token: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            try {
                val result = itemRepository.getMyItems(token)
                result.onSuccess { items ->
                    _myItems.value = items
                }
                result.onFailure { exception ->
                    _error.value = exception.message ?: "Failed to load your items"
                }
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun createItem(
        token: String,
        title: String,
        description: String,
        price: Double,
        category: String,
        images: List<String>,
        condition: String = "Good"
    ) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            try {
                val result = itemRepository.createItem(token, title, description, price, category, images, condition)
                result.onSuccess { item ->
                    _myItems.value = _myItems.value + item
                    _error.value = null
                }
                result.onFailure { exception ->
                    _error.value = exception.message ?: "Failed to create item"
                }
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun updateItem(
        token: String,
        itemId: String,
        title: String,
        description: String,
        price: Double,
        category: String,
        images: List<String>,
        condition: String = "Good"
    ) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            try {
                val result = itemRepository.updateItem(token, itemId, title, description, price, category, images, condition)
                result.onSuccess { item ->
                    _myItems.value = _myItems.value.map { if (it.id == itemId) item else it }
                }
                result.onFailure { exception ->
                    _error.value = exception.message ?: "Failed to update item"
                }
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun deleteItem(token: String, itemId: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            try {
                val result = itemRepository.deleteItem(token, itemId)
                result.onSuccess {
                    _myItems.value = _myItems.value.filter { it.id != itemId }
                }
                result.onFailure { exception ->
                    _error.value = exception.message ?: "Failed to delete item"
                }
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun markItemAsSold(token: String, itemId: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            try {
                val result = itemRepository.markItemAsSold(token, itemId)
                result.onSuccess { item ->
                    _myItems.value = _myItems.value.map { if (it.id == itemId) item else it }
                }
                result.onFailure { exception ->
                    _error.value = exception.message ?: "Failed to mark item as sold"
                }
            } finally {
                _isLoading.value = false
            }
        }
    }

    // Chat Operations
    fun loadChats(token: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            try {
                val result = chatRepository.getChats(token)
                result.onSuccess { chatsResponse ->
                    _chats.value = chatsResponse.chats
                }
                result.onFailure { exception ->
                    _error.value = exception.message ?: "Failed to load chats"
                }
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun loadChat(token: String, userId: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            try {
                val result = chatRepository.getChatMessages(token, userId)
                result.onSuccess { chat ->
                    _selectedChat.value = chat
                }
                result.onFailure { exception ->
                    _error.value = exception.message ?: "Failed to load chat"
                }
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun sendMessage(token: String, userId: String, message: String) {
        viewModelScope.launch {
            try {
                val result = chatRepository.sendMessage(token, userId, message)
                result.onSuccess { chatMessage ->
                    _selectedChat.value?.let { chat ->
                        val updatedMessages = chat.messages + chatMessage
                        _selectedChat.value = chat.copy(messages = updatedMessages)
                    }
                }
                result.onFailure { exception ->
                    _error.value = exception.message ?: "Failed to send message"
                }
            } catch (e: Exception) {
                _error.value = e.message ?: "Failed to send message"
            }
        }
    }

    // Review Operations
    fun addReview(token: String, sellerId: String, rating: Int, comment: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            try {
                val result = reviewRepository.addReview(token, sellerId, rating, comment)
                result.onSuccess { review ->
                    _reviews.value = _reviews.value + review
                }
                result.onFailure { exception ->
                    _error.value = exception.message ?: "Failed to add review"
                }
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun loadSellerReviews(sellerId: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            try {
                val result = reviewRepository.getSellerReviews(sellerId)
                result.onSuccess { reviewsResponse ->
                    _reviews.value = reviewsResponse.reviews
                }
                result.onFailure { exception ->
                    _error.value = exception.message ?: "Failed to load reviews"
                }
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun loadMyReviews(token: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            try {
                val result = reviewRepository.getMyReviews(token)
                result.onSuccess { reviewsResponse ->
                    _reviews.value = reviewsResponse.reviews
                }
                result.onFailure { exception ->
                    _error.value = exception.message ?: "Failed to load your reviews"
                }
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun clearError() {
        _error.value = null
    }

    fun clearSelectedItem() {
        _selectedItem.value = null
    }
}
