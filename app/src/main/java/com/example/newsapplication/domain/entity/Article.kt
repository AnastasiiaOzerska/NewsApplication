package com.example.newsapplication.domain.entity

data class Article (
    val title: String,
    val description: String?,
    val source: String,
    val publishedAt: String?,
    val url: String,
    val imageUrl: String?
)