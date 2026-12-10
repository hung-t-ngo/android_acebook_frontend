package com.example.acebookandroid

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlinx.coroutines.Dispatchers
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

class AcebookViewModel : ViewModel() {
    var token by mutableStateOf<String?>(null)
    var username by mutableStateOf("")
    var isLoading by mutableStateOf(false)
    var errorMessage by mutableStateOf<String?>(null)

    val isLoggedIn: Boolean
        get() = token != null

    fun login(email: String, password: String) {
        errorMessage = null
        isLoading = true
        viewModelScope.launch {
            try {
                val result = withContext(Dispatchers.IO) {
                    AcebookApi.login(email, password)
                }
                token = result.token
                username = result.username
            } catch (e: Exception) {
                errorMessage = e.message
            } finally {
                isLoading = false
            }
        }
    }

    fun logout() {
        token = null
        username = ""
    }
}