package com.example.newsapplication.presentation.screen

import com.example.newsapplication.domain.entity.Article
import com.example.newsapplication.domain.entity.NewsCategory

data class NewsFeedState(
    val articles: List<Article> = emptyList(),
    val category: NewsCategory = NewsCategory.ALL,
    val query: String = "",
    val page: Int = 0,
    val totalResults: Int = 0,
    val isLoading: Boolean = false,
    val isLoadingMore: Boolean = false,
    val error: String? = null,
) {
    val canLoadMore: Boolean
        get() = page > 0 && articles.size < totalResults
}