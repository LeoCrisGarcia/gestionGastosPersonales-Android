package com.example.gestiongastospersonales.data.remote.dto

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class ExpenseRequest(
    val amount: Double,
    val description: String,
    val date: String? = null,
    val categoryId: String,
)

@JsonClass(generateAdapter = true)
data class ExpenseResponse(
    val id: String,
    val amount: Double,
    val description: String,
    val date: String,
    val categoryId: String,
    val category: CategorySummaryDto? = null,
    val receiptUrl: String? = null,
)

@JsonClass(generateAdapter = true)
data class CategorySummaryDto(
    val id: String,
    val name: String,
    val icon: String,
    val color: String,
)

@JsonClass(generateAdapter = true)
data class PaginatedResponse<T>(
    val items: List<T>,
    val total: Int,
    val page: Int,
    val limit: Int,
    val pages: Int,
)
