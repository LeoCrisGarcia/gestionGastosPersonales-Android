package com.example.gestiongastospersonales.presentation.navigation

sealed class Routes(val route: String) {
    data object Login : Routes("login")
    data object Register : Routes("register")
    data object Home : Routes("home")
    data object ExpenseList : Routes("expenses")
    data object AddExpense : Routes("add_expense?categoryId={categoryId}") {
        fun createRoute(categoryId: String? = null) =
            if (categoryId != null) "add_expense?categoryId=$categoryId" else "add_expense"
    }
    data object ExpenseDetail : Routes("expenses/{expenseId}") {
        fun createRoute(expenseId: String) = "expenses/$expenseId"
    }
    data object Camera : Routes("camera?expenseId={expenseId}") {
        fun createRoute(expenseId: String? = null) =
            if (expenseId != null) "camera?expenseId=$expenseId" else "camera"
    }
    data object Categories : Routes("categories")
    data object Statistics : Routes("statistics")
    data object Settings : Routes("settings")
}
