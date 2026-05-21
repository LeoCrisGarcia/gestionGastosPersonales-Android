package com.example.gestiongastospersonales.domain.model

data class Category(
    val id: String = "",
    val name: String,
    val icon: String = "receipt",
    val color: String = "#6750A4",
    val type: String = "EXPENSE",
    val expenseCount: Int = 0,
)
