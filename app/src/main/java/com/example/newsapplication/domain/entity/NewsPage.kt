package com.example.newsapplication.domain.entity

data class NewsPage(
    val articles: List<Article>,
    val totalResults: Int,
)