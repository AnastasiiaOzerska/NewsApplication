package com.example.newsapplication.domain.entity

enum class NewsCategory (val apiValue: String?, val label: String){
    ALL(apiValue = null, label = "Усі"),
    BUSINESS(apiValue = "business", label = "Бізнес"),
    ENTERTAINMENT(apiValue = "entertainment", label = "Розваги"),
    GENERAL(apiValue = "general", label = "Загальні"),
    HEALTH(apiValue = "health", label = "Здоров'я"),
    SCIENCE(apiValue = "science", label = "Наука"),
    SPORTS(apiValue = "sports", label = "Спорт"),
    TECHNOLOGY(apiValue = "technology", label = "Технології")
}