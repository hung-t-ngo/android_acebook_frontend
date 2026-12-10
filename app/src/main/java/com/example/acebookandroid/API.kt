package com.example.acebookandroid

import org.json.JSONObject
import org.http4k.client.OkHttp
import org.http4k.core.Method
import org.http4k.core.Request
import org.http4k.core.Status

object AcebookApi {
    const val BASE_URL = "http://10.0.2.2:3000"
    private val client = OkHttp()

    fun login(email: String, password: String): LoginResponse {
        val body = JSONObject().put("email", email).put("password", password).toString()
        val request = Request(Method.POST, "$BASE_URL/tokens").header("Content-Type", "application/json").body(body)
        val response = client(request)

        if (response.status == Status.UNAUTHORIZED || response.status == Status.BAD_REQUEST) {
            throw Exception("Invalid email or password")
        }

        if (response.status != Status.CREATED) {
            throw Exception("Something went wrong: ${response.status}")
        }

        val json = JSONObject(response.bodyString())
        return LoginResponse(
            token = json.getString("token"),
            username = json.getString("username"),
            userId = json.getString("userId"),
        )
    }
}