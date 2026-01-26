package dev.giussepr.finlog.feature_category.presentation.category_create.presentation

data class CategoryCreateUiState(
    val defaultIcons: Map<String, List<String>> = emptyMap(),
    val iconSelected: String = "",
    val defaultColors: Map<String, List<String>> = emptyMap(),
    val colorSelected: String = "",
    val shuffleColor: String = ""
)
