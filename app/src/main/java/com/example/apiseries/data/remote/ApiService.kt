package com.example.apiseries.data.remote

import com.example.apiseries.model.ShowSearchResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    @GET("search/shows")
    suspend fun getShows(
        @Query("q") query: String,
    ): Response<ShowSearchResponse>
}