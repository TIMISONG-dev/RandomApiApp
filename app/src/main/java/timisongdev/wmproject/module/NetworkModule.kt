package timisongdev.wmproject.module

import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import timisongdev.wmproject.data.UserRepositoryImpl
import timisongdev.wmproject.data.remote.RandomUserApi
import timisongdev.wmproject.domain.UserRepository

val networkModule = module {
    single {
        Retrofit.Builder()
            .baseUrl("https://randomuser.me/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(RandomUserApi::class.java)
    }
    single<UserRepository> { UserRepositoryImpl(get(), get()) }
}