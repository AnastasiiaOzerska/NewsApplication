package com.example.newsapplication.presentation.screen.categories

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.newsapplication.domain.entity.NewsCategory
import com.example.newsapplication.presentation.screen.NewsFeedContent
import com.example.newsapplication.presentation.screen.NewsFeedState
import com.example.newsapplication.presentation.screen.NewsIntent

@Composable
fun CategoriesScreen(state: NewsFeedState, onIntent: (NewsIntent) -> Unit) {
    Column(modifier = Modifier.fillMaxSize()) {
        Text("Категорії новин", modifier = Modifier.padding(start = 16.dp, top = 16.dp, bottom = 8.dp))
        Row(modifier = Modifier.horizontalScroll(rememberScrollState()).padding(horizontal = 8.dp)) {
            NewsCategory.entries.forEach { category ->
                FilterChip(
                    selected = state.category == category,
                    onClick = { onIntent(NewsIntent.SelectCategory(category)) },
                    label = { Text(category.label) },
                    modifier = Modifier.padding(horizontal = 4.dp),
                )
            }
        }
        NewsFeedContent(state, onIntent, Modifier.weight(1f))
    }
}