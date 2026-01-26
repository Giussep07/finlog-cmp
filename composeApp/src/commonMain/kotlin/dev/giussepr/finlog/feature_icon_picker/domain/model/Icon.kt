package dev.giussepr.finlog.feature_icon_picker.domain.model

data class Icon(
    val id: Int,
    val name: String,
    val popularity: Int,
    val categories: List<String>,
    val tags: List<String>
)
