package dev.giussepr.finlog

import android.app.Application
import dev.giussepr.finlog.di.initKoin
import org.koin.android.ext.koin.androidContext

class FinlogApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        initKoin {
            androidContext(this@FinlogApplication)
        }
    }
}
