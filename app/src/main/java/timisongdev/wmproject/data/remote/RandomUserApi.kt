package timisongdev.wmproject.data.remote

import retrofit2.http.GET
import retrofit2.http.Query

interface RandomUserApi {
    @GET("api/")
    suspend fun getRandomUser(
        @Query("gender") gender: String? = null,
        @Query("nat") nat: String? = null
    ): RandomUserResponse
}