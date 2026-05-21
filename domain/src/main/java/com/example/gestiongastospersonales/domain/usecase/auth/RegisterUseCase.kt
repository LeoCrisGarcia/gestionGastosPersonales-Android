package com.example.gestiongastospersonales.domain.usecase.auth

import com.example.gestiongastospersonales.domain.model.AuthTokens
import com.example.gestiongastospersonales.domain.repository.AuthRepository
import javax.inject.Inject

class RegisterUseCase @Inject constructor(
    private val authRepository: AuthRepository,
) {
    suspend operator fun invoke(email: String, name: String, password: String): Result<AuthTokens> {
        if (email.isBlank()) return Result.failure(Exception("El email es requerido"))
        if (name.isBlank()) return Result.failure(Exception("El nombre es requerido"))
        if (password.length < 6) return Result.failure(Exception("La contraseña debe tener al menos 6 caracteres"))
        return authRepository.register(email, name, password)
    }
}
