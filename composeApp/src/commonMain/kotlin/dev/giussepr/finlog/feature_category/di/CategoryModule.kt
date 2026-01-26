package dev.giussepr.finlog.feature_category.di

import dev.giussepr.finlog.feature_category.presentation.category_create.presentation.CategoryCreateViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val categoryModule = module {
    viewModelOf(::CategoryCreateViewModel)
}