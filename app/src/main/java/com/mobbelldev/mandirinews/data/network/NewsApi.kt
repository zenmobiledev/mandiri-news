package com.mobbelldev.mandirinews.data.network

import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface NewsApi {
    @GET(value = "top-headlines")
    suspend fun getTopHeadlines(
        @Query(value = "country") country: String,
        @Query(value = "category") category: String,
        @Query(value = "page") page: Int,
        @Query(value = "pageSize") pageSize: Int,
        @Query(value = "apiKey") apiKey: String = API_KEY,
    ): Response<TopHeadlineResponse>

    @GET(value = "everything")
    suspend fun getEverything(
        @Query(value = "q") q: String,
        @Query(value = "page") page: Int,
        @Query(value = "pageSize") pageSize: Int,
        @Query(value = "apiKey") apiKey: String = API_KEY,
    ): Response<EverythingResponse>

    companion object {
        private const val API_KEY = "9b3aa2c68752440d88d12ea0450b2817"
    }
}