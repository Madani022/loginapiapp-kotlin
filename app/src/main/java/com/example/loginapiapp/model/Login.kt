package com.example.loginapiapp.model

data class LoginRequest(
    val email: String,
    val password: String
)

data class User(
    val id: Int,
    val name: String,
    val email: String,
    val role: String,
    val is_active: Boolean
)

data class LoginData(
    val token: String,
    val user: User
)

data class LoginResponse(
    val success: Boolean,
    val message: String,
    val data: LoginData?
)