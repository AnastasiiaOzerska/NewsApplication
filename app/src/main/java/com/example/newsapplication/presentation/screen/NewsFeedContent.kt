package com.example.newsapplication.presentation.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.unit.dp
import com.example.newsapplication.domain.entity.Article

@Composable
fun NewsFeedContent(
    state: NewsFeedState,
    onIntent: (NewsIntent) -> Unit,
    modifier: Modifier = Modifier,
) {
    when {
        state.isLoading && state.articles.isEmpty() -> Box(modifier.fillMaxSize(), Alignment.Center) {
            CircularProgressIndicator()
        }

        state.error != null && state.articles.isEmpty() -> Column(
            modifier = modifier.fillMaxWidth().padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(state.error, color = MaterialTheme.colorScheme.error)
            Button(onClick = { onIntent(NewsIntent.Refresh) }) { Text("Спробувати ще") }
        }

        state.articles.isEmpty() -> Text(
            "Новин не знайдено. Спробуй змінити запит або категорію.",
            modifier = modifier.fillMaxWidth().padding(24.dp),
        )

        else -> LazyColumn(modifier = modifier, verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(state.articles, key = { it.url }) { article -> ArticleCard(article) }
            if (state.error != null) {
                item { Text(state.error, color = MaterialTheme.colorScheme.error, modifier = Modifier.padding(16.dp)) }
            }
            if (state.canLoadMore) {
                item {
                    Button(
                        onClick = { onIntent(NewsIntent.LoadNextPage) },
                        enabled = !state.isLoadingMore,
                        modifier = Modifier.fillMaxWidth().padding(12.dp),
                    ) {
                        if (state.isLoadingMore) CircularProgressIndicator()
                        else Text("Завантажити ще")
                    }
                }
            }
        }
    }
}

@Composable
private fun ArticleCard(article: Article) {
    val uriHandler = LocalUriHandler.current
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { runCatching { uriHandler.openUri(article.url) } }
            .padding(horizontal = 12.dp),
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(article.title, style = MaterialTheme.typography.titleMedium)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                if (article.source.isNotBlank()) Text(article.source, style = MaterialTheme.typography.labelMedium)
                article.publishedAt?.let { Text(it, style = MaterialTheme.typography.labelSmall) }
            }
            article.description?.let { Text(it, style = MaterialTheme.typography.bodyMedium) }
            Text("Відкрити статтю", color = MaterialTheme.colorScheme.primary)
        }
    }
}