package com.example.xnews.api

import com.example.xnews.models.NewsResponse
import com.example.xnews.util.Constants.Companion.API_KEY
import com.example.xnews.util.Constants.Companion.QUERY_PARE_SIZE
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface NewsApi {

    @GET("v2/top-headlines")
    suspend fun getNews(
        @Query("country") countryCode: String = "us",
        @Query("pageSize") pageSize: Int = QUERY_PARE_SIZE,
        @Query("page") pageNumber: Int = 1,
        @Query("apiKey") apiKey: String = API_KEY
    ): Response<NewsResponse>

    @GET("v2/everything")
    suspend fun searchForNews(
        @Query("q") searchNews: String,
        @Query("pageSize") pageSize: Int = QUERY_PARE_SIZE,
        @Query("page") pageNumber: Int,
        @Query("apiKey") apiKey: String = API_KEY
    ): Response<NewsResponse>

    @GET("v2/top-headlines")
    suspend fun getNewsByCategory(
        @Query("country") countryCode: String = "us",
        @Query("category") category: String,
        @Query("pageSize") pageSize: Int = QUERY_PARE_SIZE,
        @Query("page") pageNumber: Int = 1,
        @Query("apiKey") apiKey: String = API_KEY
    ): Response<NewsResponse>
}
