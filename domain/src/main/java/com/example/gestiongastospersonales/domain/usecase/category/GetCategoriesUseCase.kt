package com.example.gestiongastospersonales.domain.usecase.category

import com.example.gestiongastospersonales.domain.model.Category
import com.example.gestiongastospersonales.domain.repository.CategoryRepository
import javax.inject.Inject

class GetCategoriesUseCase @Inject constructor(
    private val repository: CategoryRepository,
) {
    suspend operator fun invoke(): Result<List<Category>> {
        return repository.getCategories()
    }
}
