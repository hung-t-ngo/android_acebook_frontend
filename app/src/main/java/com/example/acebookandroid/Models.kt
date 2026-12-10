package com.example.acebookandroid

import kotlinx.serialization.Serializable

@Serializable
data class Author(
    val _id: String,
    val username: String
)

@Serializable
data class Post(
    val _id: String,
    val content: String,
    val author: Author,
    val createdAt: String
)

@Serializable
data class PostsResponse(
    val posts: List<Post>,
    val token: String
)

@Serializable
data class CreatedPostResponse(
    val token: String
)