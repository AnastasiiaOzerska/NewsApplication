package com.example.newsapplication.presentation.screen

import com.example.newsapplication.domain.entity.NewsCategory

sealed interface NewsIntent {
    data object Refresh : NewsIntent
    data class QueryChanged(val value: String) : NewsIntent
    data object Search : NewsIntent
    data class SelectCategory(val category: NewsCategory) : NewsIntent
    data object LoadNextPage : NewsIntent
}