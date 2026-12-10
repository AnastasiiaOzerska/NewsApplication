package com.example.newsapplication.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class NewsApiResponse(
    val status: String,
    val code: String? = null,
    val message: String? = null,
    val totalResults: Int = 0,
    val articles: List<ArticleDto> = emptyList(),
)

@Serializable
data class ArticleDto(
    val source: ArticleSourceDto? = null,
    val author: String? = null,
    val title: String? = null,
    val description: String? = null,
    val url: String? = null,
    @SerialName("urlToImage") val imageUrl: String? = null,
    val publishedAt: String? = null,
)

@Serializable
data class ArticleSourceDto(
    val id: String? = null,
    val name: String? = null,
)