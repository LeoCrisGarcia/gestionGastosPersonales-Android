package com.example.gestiongastospersonales.domain.repository

import com.example.gestiongastospersonales.domain.model.MonthlySummary

interface StatisticsRepository {
    suspend fun getMonthlySummary(month: String? = null): Result<MonthlySummary>
}
