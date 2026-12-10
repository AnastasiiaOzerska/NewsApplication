package com.example.newsapplication.presentation.screen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.newsapplication.data.repository.NewsApiRepository
import com.example.newsapplication.domain.entity.NewsCategory
import com.example.newsapplication.domain.usecase.GetNewsUseCase
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class NewsViewModel(
    private val getNews: GetNewsUseCase = GetNewsUseCase(NewsApiRepository()),
) : ViewModel() {
    private val _uiState = MutableStateFlow(NewsFeedState())
    val uiState = _uiState.asStateFlow()
    private var requestJob: Job? = null

    init {
        onIntent(NewsIntent.Refresh)
    }

    fun onIntent(intent: NewsIntent) {
        when (intent) {
            NewsIntent.Refresh -> loadFirstPage()
            is NewsIntent.QueryChanged -> _uiState.update { it.copy(query = intent.value) }
            NewsIntent.Search -> loadFirstPage()
            is NewsIntent.SelectCategory -> {
                _uiState.update { it.copy(category = intent.category, query = "") }
                loadFirstPage(category = intent.category, query = "")
            }
            NewsIntent.LoadNextPage -> loadNextPage()
        }
    }

    private fun loadFirstPage(
        category: NewsCategory = _uiState.value.category,
        query: String = _uiState.value.query,
    ) {
        requestJob?.cancel()
        _uiState.update {
            it.copy(
                category = category,
                query = query,
                articles = emptyList(),
                page = 0,
                totalResults = 0,
                isLoading = true,
                isLoadingMore = false,
                error = null,
            )
        }

        requestJob = viewModelScope.launch {
            try {
                val result = getNews(category, query, page = 1)
                _uiState.update {
                    it.copy(
                        articles = result.articles,
                        totalResults = result.totalResults,
                        page = 1,
                        isLoading = false,
                    )
                }
            } catch (cancelled: CancellationException) {
                throw cancelled
            } catch (error: Exception) {
                _uiState.update {
                    it.copy(isLoading = false, error = error.message ?: "Не вдалося завантажити новини")
                }
            }
        }
    }

    private fun loadNextPage() {
        val current = _uiState.value
        if (current.isLoading || current.isLoadingMore || !current.canLoadMore) return
        _uiState.update { it.copy(isLoadingMore = true, error = null) }

        requestJob = viewModelScope.launch {
            try {
                val result = getNews(current.category, current.query, page = current.page + 1)
                _uiState.update { state ->
                    state.copy(
                        articles = (state.articles + result.articles).distinctBy { it.url },
                        totalResults = result.totalResults,
                        page = current.page + 1,
                        isLoadingMore = false,
                    )
                }
            } catch (cancelled: CancellationException) {
                throw cancelled
            } catch (error: Exception) {
                _uiState.update {
                    it.copy(isLoadingMore = false, error = error.message ?: "Не вдалося завантажити наступну сторінку")
                }
            }
        }
    }
}