package com.example.gestiongastospersonales.data.remote.api

import com.example.gestiongastospersonales.data.remote.dto.CategoryTotalDto
import com.example.gestiongastospersonales.data.remote.dto.SummaryResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface StatisticsApi {
    @GET("statistics/summary")
    suspend fun getSummary(@Query("month") month: String? = null): SummaryResponse

    @GET("statistics/by-category")
    suspend fun getByCategory(
        @Query("from") from: String? = null,
        @Query("to") to: String? = null,
    ): List<CategoryTotalDto>
}
