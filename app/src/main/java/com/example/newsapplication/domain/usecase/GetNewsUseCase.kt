package com.example.newsapplication.domain.usecase

import com.example.newsapplication.data.repository.NewsRepository
import com.example.newsapplication.domain.entity.NewsCategory

class GetNewsUseCase(
    private val repository: NewsRepository,
) {
    suspend operator fun invoke(category: NewsCategory, query: String, page: Int) =
        repository.getNews(category, query, page)
}