package dev.giussepr.finlog.feature_category.presentation.category_create.presentation

sealed interface CategoryCreateUiIntent {
    data class OnIconSelected(val iconName: String) : CategoryCreateUiIntent
    data class OnColorSelected(val color: String): CategoryCreateUiIntent
}
