package com.example.apiseries.repository

import androidx.lifecycle.LiveData
import com.example.apiseries.data.local.SearchHistoryDao
import com.example.apiseries.data.local.SearchHistoryEntity
import com.example.apiseries.model.ShowSearchResponse
import com.example.apiseries.data.remote.ApiResult
import com.example.apiseries.data.remote.ApiService

class ShowRepository(
    private val showApi: ApiService,
    private val searchHistoryDao: SearchHistoryDao
) {

    val searchHistory: LiveData<List<SearchHistoryEntity>> =
        searchHistoryDao.observeSearchHistory()

    suspend fun searchShows(query: String): ApiResult<ShowSearchResponse> {
        val response = showApi.getShows(query)

        if (!response.isSuccessful) {
            return ApiResult.Error("HTTP error: ${response.code()}")
        }

        val shows = response.body()
            ?: return ApiResult.Error("Empty response")

        if (shows.isEmpty()) {
            return ApiResult.Error("No shows found")
        }

        return ApiResult.Success(shows)
    }

    suspend fun saveSearch(query: String) {
        searchHistoryDao.insert(SearchHistoryEntity(title = query.trim()))
    }
}