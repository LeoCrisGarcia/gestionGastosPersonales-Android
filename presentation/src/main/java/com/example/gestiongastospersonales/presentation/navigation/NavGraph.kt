package com.example.gestiongastospersonales.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.gestiongastospersonales.presentation.auth.LoginScreen
import com.example.gestiongastospersonales.presentation.auth.RegisterScreen
import com.example.gestiongastospersonales.presentation.home.HomeScreen
import com.example.gestiongastospersonales.presentation.expense.list.ExpenseListScreen
import com.example.gestiongastospersonales.presentation.expense.add.AddExpenseScreen
import com.example.gestiongastospersonales.presentation.expense.detail.ExpenseDetailScreen
import com.example.gestiongastospersonales.presentation.camera.CameraScreen
import com.example.gestiongastospersonales.presentation.categories.CategoriesScreen
import com.example.gestiongastospersonales.presentation.statistics.StatisticsScreen
import com.example.gestiongastospersonales.presentation.settings.SettingsScreen

@Composable
fun NavGraph(navController: NavHostController, startDestination: String) {
    NavHost(navController = navController, startDestination = startDestination) {
        composable(Routes.Login.route) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(Routes.Home.route) {
                        popUpTo(Routes.Login.route) { inclusive = true }
                    }
                },
                onNavigateToRegister = { navController.navigate(Routes.Register.route) },
            )
        }
        composable(Routes.Register.route) {
            RegisterScreen(
                onRegisterSuccess = {
                    navController.navigate(Routes.Home.route) {
                        popUpTo(Routes.Login.route) { inclusive = true }
                    }
                },
                onNavigateToLogin = { navController.popBackStack() },
            )
        }
        composable(Routes.Home.route) {
            HomeScreen(
                onNavigateToExpenses = { navController.navigate(Routes.ExpenseList.route) },
                onNavigateToAddExpense = { navController.navigate(Routes.AddExpense.createRoute()) },
                onNavigateToStatistics = { navController.navigate(Routes.Statistics.route) },
                onNavigateToSettings = { navController.navigate(Routes.Settings.route) },
            )
        }
        composable(Routes.ExpenseList.route) {
            ExpenseListScreen(
                onNavigateToAdd = { navController.navigate(Routes.AddExpense.createRoute()) },
                onNavigateToDetail = { id -> navController.navigate(Routes.ExpenseDetail.createRoute(id)) },
                onBack = { navController.popBackStack() },
            )
        }
        composable(
            route = Routes.AddExpense.route,
            arguments = listOf(navArgument("categoryId") {
                type = NavType.StringType
                defaultValue = ""
                nullable = true
            }),
        ) { backStackEntry ->
            val categoryId = backStackEntry.arguments?.getString("categoryId") ?: ""
            AddExpenseScreen(
                categoryId = categoryId.ifEmpty { null },
                onExpenseCreated = { navController.popBackStack() },
                onNavigateToCamera = { expenseId ->
                    navController.navigate(Routes.Camera.createRoute(expenseId))
                },
                onBack = { navController.popBackStack() },
            )
        }
        composable(
            route = Routes.ExpenseDetail.route,
            arguments = listOf(navArgument("expenseId") { type = NavType.StringType }),
        ) { backStackEntry ->
            val expenseId = backStackEntry.arguments?.getString("expenseId") ?: return@composable
            ExpenseDetailScreen(
                expenseId = expenseId,
                onBack = { navController.popBackStack() },
                onEdit = { navController.popBackStack() },
            )
        }
        composable(
            route = Routes.Camera.route,
            arguments = listOf(navArgument("expenseId") {
                type = NavType.StringType
                defaultValue = ""
                nullable = true
            }),
        ) { backStackEntry ->
            val expenseId = backStackEntry.arguments?.getString("expenseId") ?: ""
            CameraScreen(
                expenseId = expenseId.ifEmpty { null },
                onCaptureSuccess = { navController.popBackStack() },
                onBack = { navController.popBackStack() },
            )
        }
        composable(Routes.Categories.route) {
            CategoriesScreen(onBack = { navController.popBackStack() })
        }
        composable(Routes.Statistics.route) {
            StatisticsScreen(onBack = { navController.popBackStack() })
        }
        composable(Routes.Settings.route) {
            SettingsScreen(
                onBack = { navController.popBackStack() },
                onLogout = {
                    navController.navigate(Routes.Login.route) {
                        popUpTo(0) { inclusive = true }
                    }
                },
            )
        }
    }
}
