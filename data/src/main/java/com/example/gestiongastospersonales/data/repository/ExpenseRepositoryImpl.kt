package com.example.gestiongastospersonales.data.repository

import com.example.gestiongastospersonales.data.local.dao.ExpenseDao
import com.example.gestiongastospersonales.data.local.entity.ExpenseEntity
import com.example.gestiongastospersonales.data.remote.api.ExpenseApi
import com.example.gestiongastospersonales.data.remote.dto.ExpenseRequest
import com.example.gestiongastospersonales.data.remote.dto.ExpenseResponse
import com.example.gestiongastospersonales.domain.model.Expense
import com.example.gestiongastospersonales.domain.repository.ExpenseRepository
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.toRequestBody
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ExpenseRepositoryImpl @Inject constructor(
    private val expenseApi: ExpenseApi,
    private val expenseDao: ExpenseDao,
) : ExpenseRepository {

    override suspend fun getExpenses(
        page: Int, categoryId: String?, from: String?, to: String?, sort: String,
    ): Result<List<Expense>> = runCatching {
        val response = expenseApi.getExpenses(
            page = page, categoryId = categoryId, from = from, to = to, sort = sort,
        )
        response.items.map { it.toDomain() }
    }

    override suspend fun getExpense(id: String): Result<Expense> = runCatching {
        expenseApi.getExpense(id).toDomain()
    }

    override suspend fun createExpense(expense: Expense): Result<Expense> = runCatching {
        val dateStr = if (expense.date > 0) {
            SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US).format(Date(expense.date))
        } else null

        val response = expenseApi.createExpense(
            ExpenseRequest(
                amount = expense.amount,
                description = expense.description,
                date = dateStr,
                categoryId = expense.categoryId,
            )
        )

        val entity = response.toEntity()
        expenseDao.insert(entity)

        response.toDomain()
    }

    override suspend fun updateExpense(id: String, expense: Expense): Result<Expense> = runCatching {
        val dateStr = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US).format(Date(expense.date))
        expenseApi.updateExpense(
            id = id,
            ExpenseRequest(
                amount = expense.amount,
                description = expense.description,
                date = dateStr,
                categoryId = expense.categoryId,
            )
        ).toDomain()
    }

    override suspend fun deleteExpense(id: String): Result<Unit> = runCatching {
        expenseApi.deleteExpense(id)
        expenseDao.deleteById(id)
    }

    override suspend fun uploadReceipt(id: String, imageBytes: ByteArray): Result<String> = runCatching {
        val requestBody = imageBytes.toRequestBody("image/jpeg".toMediaTypeOrNull())
        val part = MultipartBody.Part.createFormData("file", "receipt.jpg", requestBody)
        expenseApi.uploadReceipt(id, part).receiptUrl ?: ""
    }

    private fun ExpenseResponse.toDomain() = Expense(
        id = id,
        amount = amount,
        description = description,
        date = try {
            SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'X'", Locale.US).parse(date)?.time ?: 0L
        } catch (_: Exception) { 0L },
        categoryId = categoryId,
        categoryName = category?.name ?: "",
        categoryIcon = category?.icon ?: "",
        categoryColor = category?.color ?: "",
        receiptUrl = receiptUrl,
    )

    private fun ExpenseResponse.toEntity() = ExpenseEntity(
        id = id,
        amount = amount,
        description = description,
        date = try {
            SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'X'", Locale.US).parse(date)?.time ?: System.currentTimeMillis()
        } catch (_: Exception) { System.currentTimeMillis() },
        categoryId = categoryId,
        receiptUrl = receiptUrl,
    )
}
