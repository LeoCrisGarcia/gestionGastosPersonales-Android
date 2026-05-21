package com.example.gestiongastospersonales.data.remote.api

import com.example.gestiongastospersonales.data.remote.dto.AuthResponse
import com.example.gestiongastospersonales.data.remote.dto.LoginRequest
import com.example.gestiongastospersonales.data.remote.dto.RefreshRequest
import com.example.gestiongastospersonales.data.remote.dto.RegisterRequest
import com.example.gestiongastospersonales.data.remote.dto.UserDto
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface AuthApi {
    @POST("auth/register")
    suspend fun register(@Body request: RegisterRequest): AuthResponse

    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): AuthResponse

    @POST("auth/refresh")
    suspend fun refresh(@Body request: RefreshRequest): AuthResponse

    @GET("auth/me")
    suspend fun getProfile(): UserDto
}
