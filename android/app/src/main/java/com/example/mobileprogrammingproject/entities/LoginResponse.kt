package com.example.mobileprogrammingproject.entities

data class LoginResponse(
    val user_id: Long,
    val username: String,
    val message: String,
    val admin: Boolean = false
)
