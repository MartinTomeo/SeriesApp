package com.example.apiseries.data.local

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.Index
@Entity(tableName = "show_history", indices = [Index(value = ["Title"], unique = true)])
data class SearchHistoryEntity(
    @PrimaryKey(autoGenerate = true) val id: Int =0,
    @ColumnInfo(name = "Title") val title: String,
)