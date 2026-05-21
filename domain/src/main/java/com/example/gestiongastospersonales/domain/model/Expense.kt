package com.example.gestiongastospersonales.domain.model

data class Expense(
    val id: String = "",
    val amount: Double,
    val description: String,
    val date: Long,
    val categoryId: String,
    val categoryName: String = "",
    val categoryIcon: String = "",
    val categoryColor: String = "",
    val receiptUrl: String? = null,
)
