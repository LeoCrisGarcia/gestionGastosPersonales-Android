package com.example.gestiongastospersonales.domain.usecase.auth

import com.example.gestiongastospersonales.domain.model.AuthTokens
import com.example.gestiongastospersonales.domain.repository.AuthRepository
import javax.inject.Inject

class LoginUseCase @Inject constructor(
    private val authRepository: AuthRepository,
) {
    suspend operator fun invoke(email: String, password: String): Result<AuthTokens> {
        if (email.isBlank()) return Result.failure(Exception("El email es requerido"))
        if (password.length < 6) return Result.failure(Exception("La contraseña debe tener al menos 6 caracteres"))
        return authRepository.login(email, password)
    }
}
