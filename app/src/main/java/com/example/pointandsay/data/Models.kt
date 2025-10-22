package com.example.pointandsay.data


data class DetectedItemUI(
    val displayName: String,
    val translation: String? = null,
    val confidence: Int = 95
)


data class SessionStatsUI(
    val durationSec: Int = 0,
    val itemsFound: Int = 0,
    val uniqueItems: Int = 0,
    val stickers: List<String> = emptyList() // names or emoji placeholders
)