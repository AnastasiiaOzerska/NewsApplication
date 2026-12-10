package com.example.newsapplication.presentation.screen.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import com.example.newsapplication.presentation.screen.NewsFeedContent
import com.example.newsapplication.presentation.screen.NewsFeedState
import com.example.newsapplication.presentation.screen.NewsIntent

@Composable
fun HomeScreen(state: NewsFeedState, onIntent: (NewsIntent) -> Unit) {
    Column(modifier = Modifier.fillMaxSize()) {
        Text("Останні новини", modifier = Modifier.padding(start = 16.dp, top = 16.dp, bottom = 8.dp))
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            OutlinedTextField(
                value = state.query,
                onValueChange = { onIntent(NewsIntent.QueryChanged(it)) },
                label = { Text("Пошук новин") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                keyboardActions = KeyboardActions(onSearch = { onIntent(NewsIntent.Search) }),
                modifier = Modifier.weight(1f),
            )
            Button(onClick = { onIntent(NewsIntent.Search) }) { Text("Шукати") }
        }
        NewsFeedContent(state, onIntent, Modifier.weight(1f))
    }
}