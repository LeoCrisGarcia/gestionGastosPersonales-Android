package com.example.gestiongastospersonales.data.remote.dto

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class SummaryResponse(
    val total: Double,
    val count: Int,
    val byCategory: List<CategoryTotalDto>,
    val period: PeriodDto,
)

@JsonClass(generateAdapter = true)
data class CategoryTotalDto(
    val id: String,
    val name: String,
    val icon: String,
    val color: String,
    val total: Double,
    val percentage: Int? = null,
    val count: Int,
)

@JsonClass(generateAdapter = true)
data class PeriodDto(
    val year: Int,
    val month: Int,
)
