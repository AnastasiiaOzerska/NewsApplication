package com.example.newsapplication.data.repository

import com.example.newsapplication.domain.entity.NewsCategory
import com.example.newsapplication.domain.entity.NewsPage

interface NewsRepository {
    suspend fun getNews(
        category: NewsCategory,
        query: String,
        page: Int,
    ): NewsPage
}