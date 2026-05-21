package com.example.gestiongastospersonales.presentation.expense.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gestiongastospersonales.domain.model.Category
import com.example.gestiongastospersonales.domain.model.Expense
import com.example.gestiongastospersonales.domain.usecase.category.GetCategoriesUseCase
import com.example.gestiongastospersonales.domain.usecase.expense.GetExpensesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class ExpenseListUiState(
    val expenses: List<Expense> = emptyList(),
    val categories: List<Category> = emptyList(),
    val selectedCategoryId: String? = null,
    val isLoading: Boolean = true,
)

@HiltViewModel
class ExpenseListViewModel @Inject constructor(
    private val getExpensesUseCase: GetExpensesUseCase,
    private val getCategoriesUseCase: GetCategoriesUseCase,
) : ViewModel() {

    private val _uiState = MutableStateFlow(ExpenseListUiState())
    val uiState = _uiState.asStateFlow()

    init {
        load()
    }

    fun load(categoryId: String? = null) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, selectedCategoryId = categoryId)
            val expenses = getExpensesUseCase(page = 1, categoryId = categoryId)
            val categories = getCategoriesUseCase()
            _uiState.value = _uiState.value.copy(
                expenses = expenses.getOrDefault(emptyList()),
                categories = categories.getOrDefault(emptyList()),
                isLoading = false,
            )
        }
    }
}
