package com.example.apiseries.data.local

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface SearchHistoryDao {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(query: SearchHistoryEntity)

    @Query("SELECT * FROM show_history ORDER BY id DESC")
    fun observeSearchHistory(): LiveData<List<SearchHistoryEntity>>
}