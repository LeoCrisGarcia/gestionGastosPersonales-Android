package com.example.gestiongastospersonales.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.gestiongastospersonales.data.local.dao.CategoryDao
import com.example.gestiongastospersonales.data.local.dao.ExpenseDao
import com.example.gestiongastospersonales.data.local.entity.CategoryEntity
import com.example.gestiongastospersonales.data.local.entity.ExpenseEntity

@Database(
    entities = [ExpenseEntity::class, CategoryEntity::class],
    version = 1,
    exportSchema = false,
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun expenseDao(): ExpenseDao
    abstract fun categoryDao(): CategoryDao
}
