package com.example.gestiongastospersonales.domain.repository

import com.example.gestiongastospersonales.domain.model.Category

interface CategoryRepository {
    suspend fun getCategories(): Result<List<Category>>
    suspend fun createCategory(category: Category): Result<Category>
    suspend fun updateCategory(id: String, category: Category): Result<Category>
    suspend fun deleteCategory(id: String): Result<Unit>
}
