package com.example.mobile.service

import com.example.mobile.model.LoginRequest
import com.example.mobile.model.RegisterRequest
import retrofit2.http.Body
import retrofit2.http.POST

interface BackendApi {

    @POST("/api/v1/auth/register")
    suspend fun register(@Body request: RegisterRequest)

    @POST("/api/v1/auth/login")
    suspend fun login(@Body request: LoginRequest): LoginResponse
}

data class LoginResponse(
    val token: String
)

