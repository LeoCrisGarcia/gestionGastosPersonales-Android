package com.example.gestiongastospersonales.data.remote.api

import com.example.gestiongastospersonales.data.remote.dto.ExpenseRequest
import com.example.gestiongastospersonales.data.remote.dto.ExpenseResponse
import com.example.gestiongastospersonales.data.remote.dto.PaginatedResponse
import okhttp3.MultipartBody
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Part
import retrofit2.http.Path
import retrofit2.http.Query

interface ExpenseApi {
    @GET("expenses")
    suspend fun getExpenses(
        @Query("page") page: Int = 1,
        @Query("limit") limit: Int = 50,
        @Query("categoryId") categoryId: String? = null,
        @Query("from") from: String? = null,
        @Query("to") to: String? = null,
        @Query("sort") sort: String = "desc",
    ): PaginatedResponse<ExpenseResponse>

    @GET("expenses/{id}")
    suspend fun getExpense(@Path("id") id: String): ExpenseResponse

    @POST("expenses")
    suspend fun createExpense(@Body request: ExpenseRequest): ExpenseResponse

    @PUT("expenses/{id}")
    suspend fun updateExpense(@Path("id") id: String, @Body request: ExpenseRequest): ExpenseResponse

    @DELETE("expenses/{id}")
    suspend fun deleteExpense(@Path("id") id: String)

    @Multipart
    @POST("expenses/{id}/receipt")
    suspend fun uploadReceipt(
        @Path("id") id: String,
        @Part file: MultipartBody.Part,
    ): ExpenseResponse
}
