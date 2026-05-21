package com.example.gestiongastospersonales.data.repository

import com.example.gestiongastospersonales.core.network.TokenManager
import com.example.gestiongastospersonales.data.remote.api.AuthApi
import com.example.gestiongastospersonales.data.remote.dto.LoginRequest
import com.example.gestiongastospersonales.data.remote.dto.RefreshRequest
import com.example.gestiongastospersonales.data.remote.dto.RegisterRequest
import com.example.gestiongastospersonales.domain.model.AuthTokens
import com.example.gestiongastospersonales.domain.model.User
import com.example.gestiongastospersonales.domain.repository.AuthRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthRepositoryImpl @Inject constructor(
    private val authApi: AuthApi,
    private val tokenManager: TokenManager,
) : AuthRepository {

    override suspend fun login(email: String, password: String): Result<AuthTokens> = runCatching {
        val response = authApi.login(LoginRequest(email, password))
        val tokens = AuthTokens(
            accessToken = response.accessToken,
            refreshToken = response.refreshToken,
            userId = response.user.id,
        )
        saveTokens(tokens)
        tokens
    }

    override suspend fun register(email: String, name: String, password: String): Result<AuthTokens> = runCatching {
        val response = authApi.register(RegisterRequest(email, name, password))
        val tokens = AuthTokens(
            accessToken = response.accessToken,
            refreshToken = response.refreshToken,
            userId = response.user.id,
        )
        saveTokens(tokens)
        tokens
    }

    override suspend fun refreshToken(refreshToken: String): Result<AuthTokens> = runCatching {
        val response = authApi.refresh(RefreshRequest(refreshToken))
        val tokens = AuthTokens(
            accessToken = response.accessToken,
            refreshToken = response.refreshToken,
            userId = response.user.id,
        )
        saveTokens(tokens)
        tokens
    }

    override suspend fun getProfile(): Result<User> = runCatching {
        val user = authApi.getProfile()
        User(id = user.id, email = user.email, name = user.name ?: "")
    }

    override suspend fun saveTokens(tokens: AuthTokens) {
        tokenManager.saveTokens(tokens.accessToken, tokens.refreshToken, tokens.userId)
    }

    override suspend fun getTokens(): AuthTokens? {
        val access = tokenManager.getAccessToken() ?: return null
        val refresh = tokenManager.getRefreshToken() ?: return null
        val userId = tokenManager.getUserId() ?: return null
        return AuthTokens(accessToken = access, refreshToken = refresh, userId = userId)
    }

    override suspend fun clearSession() {
        tokenManager.clear()
    }
}
