package com.example.newsapplication.presentation.screen.home

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.newsapplication.presentation.screen.NewsViewModel

@Composable
fun HomeRoute() {
    val viewModel: NewsViewModel = viewModel()
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    HomeScreen(state = state, onIntent = viewModel::onIntent)
}