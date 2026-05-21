package com.example.gestiongastospersonales.presentation.expense.add

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gestiongastospersonales.domain.model.Category
import com.example.gestiongastospersonales.domain.model.Expense
import com.example.gestiongastospersonales.domain.usecase.category.GetCategoriesUseCase
import com.example.gestiongastospersonales.domain.usecase.expense.CreateExpenseUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class AddExpenseUiState(
    val categories: List<Category> = emptyList(),
    val isSubmitting: Boolean = false,
    val error: String? = null,
    val createdExpenseId: String? = null,
)

@HiltViewModel
class AddExpenseViewModel @Inject constructor(
    private val getCategoriesUseCase: GetCategoriesUseCase,
    private val createExpenseUseCase: CreateExpenseUseCase,
) : ViewModel() {

    private val _uiState = MutableStateFlow(AddExpenseUiState())
    val uiState = _uiState.asStateFlow()

    init {
        loadCategories()
    }

    private fun loadCategories() {
        viewModelScope.launch {
            getCategoriesUseCase().onSuccess { cats ->
                _uiState.value = _uiState.value.copy(categories = cats)
            }
        }
    }

    fun createExpense(amount: Double, description: String, categoryId: String, date: Long) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isSubmitting = true, error = null)
            val result = createExpenseUseCase(
                Expense(
                    amount = amount,
                    description = description,
                    date = date,
                    categoryId = categoryId,
                )
            )
            result.onSuccess { expense ->
                _uiState.value = _uiState.value.copy(isSubmitting = false, createdExpenseId = expense.id)
            }.onFailure { e ->
                _uiState.value = _uiState.value.copy(isSubmitting = false, error = e.message)
            }
        }
    }
}
