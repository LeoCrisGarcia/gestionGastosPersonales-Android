package com.example.gestiongastospersonales.domain.model

data class User(
    val id: String,
    val email: String,
    val name: String,
)

data class AuthTokens(
    val accessToken: String,
    val refreshToken: String,
    val userId: String,
)

data class MonthlySummary(
    val total: Double,
    val count: Int,
    val byCategory: List<CategoryTotal>,
    val period: String,
)

data class CategoryTotal(
    val id: String,
    val name: String,
    val icon: String,
    val color: String,
    val total: Double,
    val percentage: Int,
    val count: Int,
)
