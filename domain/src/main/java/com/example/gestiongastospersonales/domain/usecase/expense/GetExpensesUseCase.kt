package com.example.gestiongastospersonales.domain.usecase.expense

import com.example.gestiongastospersonales.domain.model.Expense
import com.example.gestiongastospersonales.domain.repository.ExpenseRepository
import javax.inject.Inject

class GetExpensesUseCase @Inject constructor(
    private val repository: ExpenseRepository,
) {
    suspend operator fun invoke(
        page: Int = 1,
        categoryId: String? = null,
    ): Result<List<Expense>> {
        return repository.getExpenses(page = page, categoryId = categoryId)
    }
}
