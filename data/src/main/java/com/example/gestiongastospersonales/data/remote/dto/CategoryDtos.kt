package com.example.gestiongastospersonales.data.remote.dto

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class CategoryRequest(
    val name: String,
    val icon: String? = null,
    val color: String? = null,
    val type: String? = null,
)

@JsonClass(generateAdapter = true)
data class CategoryResponse(
    val id: String,
    val name: String,
    val icon: String,
    val color: String,
    val type: String,
    val userId: String? = null,
    val createdAt: String? = null,
    val updatedAt: String? = null,
)
