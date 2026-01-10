package io.github.andersonfds.breakingnews

import android.app.Application
import io.github.andersonfds.breakingnews.di.appModule
import io.github.andersonfds.breakingnews.di.networkModule
import io.github.andersonfds.breakingnews.di.userModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class MainApp : Application() {

    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@MainApp)
            modules(appModule, networkModule, userModule)
        }
    }

}