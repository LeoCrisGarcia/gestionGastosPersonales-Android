package com.example.gestiongastospersonales.domain.repository

import com.example.gestiongastospersonales.domain.model.Expense

interface ExpenseRepository {
    suspend fun getExpenses(
        page: Int = 1,
        categoryId: String? = null,
        from: String? = null,
        to: String? = null,
        sort: String = "desc",
    ): Result<List<Expense>>

    suspend fun getExpense(id: String): Result<Expense>
    suspend fun createExpense(expense: Expense): Result<Expense>
    suspend fun updateExpense(id: String, expense: Expense): Result<Expense>
    suspend fun deleteExpense(id: String): Result<Unit>
    suspend fun uploadReceipt(id: String, imageBytes: ByteArray): Result<String>
}
