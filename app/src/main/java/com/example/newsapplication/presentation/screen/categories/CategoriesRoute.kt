package com.example.newsapplication.presentation.screen.categories

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.newsapplication.presentation.screen.NewsViewModel

@Composable
fun CategoriesRoute() {
    val viewModel: NewsViewModel = viewModel()
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    CategoriesScreen(state = state, onIntent = viewModel::onIntent)
}