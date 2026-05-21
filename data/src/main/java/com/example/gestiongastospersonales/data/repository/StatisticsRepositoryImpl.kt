package com.example.gestiongastospersonales.data.repository

import com.example.gestiongastospersonales.data.remote.api.StatisticsApi
import com.example.gestiongastospersonales.domain.model.CategoryTotal
import com.example.gestiongastospersonales.domain.model.MonthlySummary
import com.example.gestiongastospersonales.domain.repository.StatisticsRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class StatisticsRepositoryImpl @Inject constructor(
    private val statisticsApi: StatisticsApi,
) : StatisticsRepository {

    override suspend fun getMonthlySummary(month: String?): Result<MonthlySummary> = runCatching {
        val response = statisticsApi.getSummary(month)
        MonthlySummary(
            total = response.total,
            count = response.count,
            byCategory = response.byCategory.map {
                CategoryTotal(
                    id = it.id,
                    name = it.name,
                    icon = it.icon,
                    color = it.color,
                    total = it.total,
                    percentage = it.percentage ?: 0,
                    count = it.count,
                )
            },
            period = "${response.period.year}-${response.period.month.toString().padStart(2, '0')}",
        )
    }
}
