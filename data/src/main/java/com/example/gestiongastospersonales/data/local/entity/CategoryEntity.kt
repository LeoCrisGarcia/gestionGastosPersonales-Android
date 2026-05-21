package com.example.gestiongastospersonales.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "categories")
data class CategoryEntity(
    @PrimaryKey val id: String,
    val name: String,
    val icon: String = "receipt",
    val color: String = "#6750A4",
    val type: String = "EXPENSE",
    @ColumnInfo(name = "sync_status") val syncStatus: String = "synced",
)
