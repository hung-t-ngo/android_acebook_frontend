package com.example.acebookandroid

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json
import org.http4k.client.OkHttp
import org.http4k.core.Method
import org.http4k.core.Request
import org.http4k.core.Status

class UnauthorizedException : Exception("Session expired")
object API {
    private val client = OkHttp()
    private val json = Json { ignoreUnknownKeys = true }
    private val BASE_URL = "http://10.0.2.2:3000"

    suspend fun getPosts(token: String) : PostsResponse{
        val response = withContext(Dispatchers.IO){
            client(Request(Method.GET, "$BASE_URL/posts"))
                .header("Authorization", "Bearer $token")
        }

        if (response.status == Status.UNAUTHORIZED){
            throw UnauthorizedException()
        }

        if (response.status != Status.OK){
            throw Exception("Failed to load posts")
        }

        return json.decodeFromString<PostsResponse>(response.bodyString())
    }

    suspend fun createPost(token: String, content: String) : CreatedPostResponse {
        val response = withContext(Dispatchers.IO){
            client(Request(Method.POST, "$BASE_URL/posts"))
                .header("Authorization", "Bearer $token")
                .header("Content Type", "application/json")
                .body("""{"content": "$content"}""")

        }

        if (response.status == Status.UNAUTHORIZED){
            throw UnauthorizedException()
        }

        if (response.status != Status.OK){
            throw Exception("Failed to create post")
        }

        return json.decodeFromString<CreatedPostResponse>(response.bodyString())
    }
}