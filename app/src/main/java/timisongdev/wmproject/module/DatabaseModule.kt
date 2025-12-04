package timisongdev.wmproject.module

import androidx.room.Room
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module
import timisongdev.wmproject.data.local.UserDatabase

val databaseModule = module {
    single {
        Room.databaseBuilder(androidContext(),
            UserDatabase::class.java, "user_db")
            .fallbackToDestructiveMigration(false)
            .build()
    }
    single {
        get<UserDatabase>().userDao()
    }
}