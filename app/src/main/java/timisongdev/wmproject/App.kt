package timisongdev.wmproject

import android.app.Application
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.GlobalContext.startKoin
import timisongdev.wmproject.module.appModule
import timisongdev.wmproject.module.databaseModule
import timisongdev.wmproject.module.networkModule

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@App)
            modules(appModule, databaseModule, networkModule)
        }
    }
}