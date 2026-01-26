package dev.giussepr.finlog.di

import dev.giussepr.finlog.feature_category.di.categoryModule
import org.koin.core.context.startKoin
import org.koin.dsl.KoinAppDeclaration

fun initKoin(config: KoinAppDeclaration? = null) {
    startKoin {
        config?.invoke(this)
        modules(appModule, categoryModule)
    }
}
