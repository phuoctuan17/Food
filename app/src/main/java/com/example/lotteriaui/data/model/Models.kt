package com.example.lotteriaui.data.model

data class PromoItem(
    val title: String,
    val descLines: List<String>,
    val price: String,
    val oldPrice: String,
    val imageUrl: String,
    val isNew: Boolean = false,
    val badge: String? = null
)

data class NewsItem(
    val title: String,
    val date: String,
    val imageUrl: String
)

data class HistoryOrder(
    val code: String,
    val time: String,
    val total: String,
    val status: String
)

data class NotificationItem(
    val title: String,
    val content: String,
    val time: String,
    val unread: Boolean
)
