package com.example.mobileprogrammingproject.repository

import com.example.mobileprogrammingproject.api.ApiService
import com.example.mobileprogrammingproject.api.RetrofitInstance
import com.example.mobileprogrammingproject.entities.LoginRequest
import com.example.mobileprogrammingproject.entities.LoginResponse

class AuthRepository {

    suspend fun login(username: String, password: String): LoginResponse? {
        val request = LoginRequest(username, password)
        val response = RetrofitInstance.api.login(request)

        return if (response.isSuccessful) {
            response.body()
        } else {
            null
        }
    }
}
