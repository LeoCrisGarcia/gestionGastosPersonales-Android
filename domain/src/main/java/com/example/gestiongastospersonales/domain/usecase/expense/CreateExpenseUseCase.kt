package com.example.gestiongastospersonales.domain.usecase.expense

import com.example.gestiongastospersonales.domain.model.Expense
import com.example.gestiongastospersonales.domain.repository.ExpenseRepository
import javax.inject.Inject

class CreateExpenseUseCase @Inject constructor(
    private val repository: ExpenseRepository,
) {
    suspend operator fun invoke(expense: Expense): Result<Expense> {
        if (expense.amount <= 0) return Result.failure(Exception("El monto debe ser mayor a cero"))
        if (expense.description.isBlank()) return Result.failure(Exception("La descripción es requerida"))
        return repository.createExpense(expense)
    }
}
