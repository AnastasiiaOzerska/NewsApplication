package com.example.newsapplication.data.repository

import com.example.newsapplication.BuildConfig
import com.example.newsapplication.data.model.NewsApiResponse
import com.example.newsapplication.domain.entity.Article
import com.example.newsapplication.domain.entity.NewsCategory
import com.example.newsapplication.domain.entity.NewsPage
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.header
import io.ktor.client.request.parameter
import io.ktor.client.statement.bodyAsText
import io.ktor.http.isSuccess
import kotlinx.serialization.json.Json

private const val PAGE_SIZE = 20

class NewsApiRepository : NewsRepository {
    override suspend fun getNews(
        category: NewsCategory,
        query: String,
        page: Int,
    ): NewsPage {

        val response = newsApiHttpClient.get("https://newsapi.org/v2/top-headlines") {
            header("X-Api-Key", BuildConfig.NEWS_API_KEY)
            parameter("country", "us")
            category.apiValue?.let { parameter("category", it) }
            query.trim().takeIf(String::isNotEmpty)?.let { parameter("q", it) }
            parameter("pageSize", PAGE_SIZE)
            parameter("page", page)
        }
        val responseText = response.bodyAsText()

        check(response.status.isSuccess()) {
            runCatching { newsJson.decodeFromString<NewsApiResponse>(responseText).message }
                .getOrNull()
                ?: "Помилка NewsAPI: HTTP ${response.status.value}"
        }

        val apiResponse = newsJson.decodeFromString<NewsApiResponse>(responseText)
        check(apiResponse.status == "ok") {
            apiResponse.message ?: "NewsAPI повернув помилку ${apiResponse.code.orEmpty()}"
        }

        val articles = apiResponse.articles.mapNotNull { dto ->
            val title = dto.title?.takeIf(String::isNotBlank) ?: return@mapNotNull null
            val url = dto.url?.takeIf { it.startsWith("http") } ?: return@mapNotNull null
            Article(
                title = title,
                description = dto.description,
                source = dto.source?.name.orEmpty(),
                publishedAt = dto.publishedAt,
                url = url,
                imageUrl = dto.imageUrl,
            )
        }
        return NewsPage(articles = articles, totalResults = apiResponse.totalResults)
    }
}

private val newsApiHttpClient = HttpClient()
private val newsJson = Json { ignoreUnknownKeys = true }