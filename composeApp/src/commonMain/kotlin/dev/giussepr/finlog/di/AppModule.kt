package dev.giussepr.finlog.di

import kotlinx.serialization.json.Json
import org.koin.dsl.module

val appModule = module {
    single { Json { ignoreUnknownKeys = true } }
}
