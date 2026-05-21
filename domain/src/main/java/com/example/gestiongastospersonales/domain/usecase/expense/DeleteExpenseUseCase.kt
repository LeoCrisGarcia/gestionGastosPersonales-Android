package com.example.gestiongastospersonales.domain.usecase.expense

import com.example.gestiongastospersonales.domain.repository.ExpenseRepository
import javax.inject.Inject

class DeleteExpenseUseCase @Inject constructor(
    private val repository: ExpenseRepository,
) {
    suspend operator fun invoke(id: String): Result<Unit> {
        return repository.deleteExpense(id)
    }
}
