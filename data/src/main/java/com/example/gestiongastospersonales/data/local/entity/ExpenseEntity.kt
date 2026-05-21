package com.example.gestiongastospersonales.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "expenses",
    foreignKeys = [
        ForeignKey(
            entity = CategoryEntity::class,
            parentColumns = ["id"],
            childColumns = ["category_id"],
            onDelete = ForeignKey.RESTRICT,
        ),
    ],
    indices = [Index("category_id"), Index("date")],
)
data class ExpenseEntity(
    @PrimaryKey val id: String,
    val amount: Double,
    val description: String,
    val date: Long,
    @ColumnInfo(name = "category_id") val categoryId: String,
    @ColumnInfo(name = "receipt_url") val receiptUrl: String? = null,
    @ColumnInfo(name = "sync_status") val syncStatus: String = "synced",
)
