package com.example.apiseries.ui.search

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.apiseries.model.ShowSearchResponse
import com.example.apiseries.data.remote.ApiResult
import com.example.apiseries.repository.ShowRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch

class SearchViewModel(
    private val repository: ShowRepository
) : ViewModel() {

    private val _showResponse =
        MutableLiveData<ApiResult<ShowSearchResponse>>()

    val showResponse: LiveData<ApiResult<ShowSearchResponse>> =
        _showResponse

    val searchHistory = repository.searchHistory

    private var searchJob: Job? = null

    fun getData(query: String) {
        val searchQuery = query.trim()

        if (searchQuery.isBlank()) return

        searchJob?.cancel()

        searchJob = viewModelScope.launch {
            _showResponse.value = ApiResult.Loading

            try {
                val result = repository.searchShows(searchQuery)

                if (result is ApiResult.Success) {
                    try {
                        repository.saveSearch(searchQuery)
                    } catch (e: CancellationException) {
                        throw e
                    } catch (e: Exception) {
                        Log.e("MainViewModel", "Could not save history", e)
                    }
                }

                _showResponse.value = result

            } catch (e: CancellationException) {
                throw e

            } catch (e: Exception) {
                _showResponse.value = ApiResult.Error(
                    e.message ?: "An unexpected error occurred"
                )
            }
        }
    }
}