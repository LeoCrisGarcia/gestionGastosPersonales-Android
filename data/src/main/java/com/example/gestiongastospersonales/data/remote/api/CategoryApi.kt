package com.example.gestiongastospersonales.data.remote.api

import com.example.gestiongastospersonales.data.remote.dto.CategoryRequest
import com.example.gestiongastospersonales.data.remote.dto.CategoryResponse
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface CategoryApi {
    @GET("categories")
    suspend fun getCategories(): List<CategoryResponse>

    @GET("categories/{id}")
    suspend fun getCategory(@Path("id") id: String): CategoryResponse

    @POST("categories")
    suspend fun createCategory(@Body request: CategoryRequest): CategoryResponse

    @PUT("categories/{id}")
    suspend fun updateCategory(@Path("id") id: String, @Body request: CategoryRequest): CategoryResponse

    @DELETE("categories/{id}")
    suspend fun deleteCategory(@Path("id") id: String)
}
