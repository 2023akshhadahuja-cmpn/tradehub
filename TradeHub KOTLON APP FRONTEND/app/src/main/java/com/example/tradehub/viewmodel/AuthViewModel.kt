package com.example.tradehub.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tradehub.network.User
import com.example.tradehub.network.getApiService
import com.example.tradehub.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AuthViewModel : ViewModel() {
    private val authRepository = AuthRepository(getApiService())

    // UI State
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    private val _isAuthenticated = MutableStateFlow(false)
    val isAuthenticated: StateFlow<Boolean> = _isAuthenticated.asStateFlow()

    private val _currentUser = MutableStateFlow<User?>(null)
    val currentUser: StateFlow<User?> = _currentUser.asStateFlow()

    var authToken: String? = null
        private set

    fun login(email: String, password: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            try {
                val result = authRepository.login(email, password)
                result.onSuccess { response ->
                    authToken = response.token
                    _currentUser.value = response.user
                    _isAuthenticated.value = true
                    _error.value = null
                }
                result.onFailure { exception ->
                    _error.value = exception.message ?: "Login failed"
                    _isAuthenticated.value = false
                }
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun register(name: String, email: String, password: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            try {
                val result = authRepository.register(name, email, password)
                result.onSuccess { response ->
                    authToken = response.token
                    _currentUser.value = response.user
                    _isAuthenticated.value = true
                    _error.value = null
                }
                result.onFailure { exception ->
                    _error.value = exception.message ?: "Registration failed"
                    _isAuthenticated.value = false
                }
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun loadCurrentUser(token: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            try {
                val result = authRepository.getCurrentUser(token)
                result.onSuccess { user ->
                    authToken = token
                    _currentUser.value = user
                    _isAuthenticated.value = true
                }
                result.onFailure { exception ->
                    _error.value = exception.message
                    _isAuthenticated.value = false
                    authToken = null
                }
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun logout() {
        authToken = null
        _currentUser.value = null
        _isAuthenticated.value = false
        _error.value = null
    }

    fun changePassword(oldPassword: String, newPassword: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            try {
                val token = authToken ?: throw Exception("Not authenticated")
                val result = authRepository.changePassword(token, oldPassword, newPassword)
                result.onSuccess {
                    _error.value = null
                }
                result.onFailure { exception ->
                    _error.value = exception.message ?: "Password change failed"
                }
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun changeEmail(newEmail: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            try {
                val token = authToken ?: throw Exception("Not authenticated")
                val result = authRepository.changeEmail(token, newEmail)
                result.onSuccess { user ->
                    _currentUser.value = user
                    _error.value = null
                }
                result.onFailure { exception ->
                    _error.value = exception.message ?: "Email change failed"
                }
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun clearError() {
        _error.value = null
    }
}
