package com.example.gestiongastospersonales.data.repository

import com.example.gestiongastospersonales.data.local.dao.CategoryDao
import com.example.gestiongastospersonales.data.local.entity.CategoryEntity
import com.example.gestiongastospersonales.data.remote.api.CategoryApi
import com.example.gestiongastospersonales.data.remote.dto.CategoryRequest
import com.example.gestiongastospersonales.data.remote.dto.CategoryResponse
import com.example.gestiongastospersonales.domain.model.Category
import com.example.gestiongastospersonales.domain.repository.CategoryRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CategoryRepositoryImpl @Inject constructor(
    private val categoryApi: CategoryApi,
    private val categoryDao: CategoryDao,
) : CategoryRepository {

    override suspend fun getCategories(): Result<List<Category>> = runCatching {
        val remote = categoryApi.getCategories()
        val entities = remote.map { it.toEntity() }
        categoryDao.insertAll(entities)
        remote.map { it.toDomain() }
    }

    override suspend fun createCategory(category: Category): Result<Category> = runCatching {
        val response = categoryApi.createCategory(
            CategoryRequest(
                name = category.name,
                icon = category.icon,
                color = category.color,
                type = category.type,
            )
        )
        categoryDao.insert(response.toEntity())
        response.toDomain()
    }

    override suspend fun updateCategory(id: String, category: Category): Result<Category> = runCatching {
        categoryApi.updateCategory(
            id = id,
            CategoryRequest(
                name = category.name,
                icon = category.icon,
                color = category.color,
                type = category.type,
            )
        ).toDomain()
    }

    override suspend fun deleteCategory(id: String): Result<Unit> = runCatching {
        categoryApi.deleteCategory(id)
        categoryDao.deleteById(id)
    }

    private fun CategoryResponse.toEntity() = CategoryEntity(
        id = id, name = name, icon = icon, color = color, type = type,
    )

    private fun CategoryResponse.toDomain() = Category(
        id = id, name = name, icon = icon, color = color, type = type,
    )
}
