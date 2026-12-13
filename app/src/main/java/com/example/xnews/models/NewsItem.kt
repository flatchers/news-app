package com.example.xnews.models

import kotlinx.datetime.LocalDateTime

data class NewsItem(
    val id: String,
    val source: Source,
    val title: String,
    val description: String,
    val publishedBy: String?,
    val publishedAt: String?,
    val url: String,
    val urlToImage: String
)
