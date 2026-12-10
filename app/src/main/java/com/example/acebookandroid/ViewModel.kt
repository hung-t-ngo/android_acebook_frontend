package com.example.acebookandroid

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class ViewModel() : ViewModel() {
    var posts by mutableStateOf<List<Post>>(emptyList())
        private set

    var token by mutableStateOf<String?>(null)

    var errorMessage by mutableStateOf<String?>(null)
        private set

    var isLoading by mutableStateOf<Boolean>(false)
        private set

    fun fetchPosts(){
        val currentToken = token ?: return

        viewModelScope.launch {
            isLoading = true
            errorMessage = null

            try{
                val postsResponse = API.getPosts(currentToken)
                posts = postsResponse.posts
                token = postsResponse.token
            } catch(e: UnauthorizedException){
                token = null
            } catch(e: Exception){
                errorMessage = "Failed to fetch posts."
            } finally {
                isLoading = false
            }
        }
    }

    fun createPost(content: String){
        val currentToken = token ?: return

        viewModelScope.launch {
            isLoading = true
            errorMessage = null

            try{
                val createdPostResponse = API.createPost(token=currentToken, content = content)
                token = createdPostResponse.token
                fetchPosts()
            } catch(e: UnauthorizedException){
                token = null
            } catch(e: Exception){
                errorMessage = "Failed to create a post"
            } finally {
                isLoading = false
            }
        }
    }
}