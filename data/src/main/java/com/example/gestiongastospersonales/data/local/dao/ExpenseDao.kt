package com.example.gestiongastospersonales.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.gestiongastospersonales.data.local.entity.ExpenseEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ExpenseDao {
    @Query("""
        SELECT * FROM expenses 
        ORDER BY date DESC 
        LIMIT :limit OFFSET :offset
    """)
    fun getAll(limit: Int = 50, offset: Int = 0): Flow<List<ExpenseEntity>>

    @Query("""
        SELECT * FROM expenses 
        WHERE (:categoryId IS NULL OR category_id = :categoryId)
        ORDER BY date DESC 
        LIMIT :limit OFFSET :offset
    """)
    fun getFiltered(categoryId: String?, limit: Int = 50, offset: Int = 0): Flow<List<ExpenseEntity>>

    @Query("SELECT * FROM expenses WHERE id = :id")
    suspend fun getById(id: String): ExpenseEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(expense: ExpenseEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(expenses: List<ExpenseEntity>)

    @Delete
    suspend fun delete(expense: ExpenseEntity)

    @Query("DELETE FROM expenses WHERE id = :id")
    suspend fun deleteById(id: String)
}
