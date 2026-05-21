package com.example.gestiongastospersonales.domain.repository

import com.example.gestiongastospersonales.domain.model.AuthTokens
import com.example.gestiongastospersonales.domain.model.User

interface AuthRepository {
    suspend fun login(email: String, password: String): Result<AuthTokens>
    suspend fun register(email: String, name: String, password: String): Result<AuthTokens>
    suspend fun refreshToken(refreshToken: String): Result<AuthTokens>
    suspend fun getProfile(): Result<User>
    suspend fun saveTokens(tokens: AuthTokens)
    suspend fun getTokens(): AuthTokens?
    suspend fun clearSession()
}
