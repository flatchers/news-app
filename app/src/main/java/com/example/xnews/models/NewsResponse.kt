package com.example.xnews.models

data class NewsResponse(
    val articles: MutableList<NewsItem>,
    val status: String,
    val totalResults: Int
)
