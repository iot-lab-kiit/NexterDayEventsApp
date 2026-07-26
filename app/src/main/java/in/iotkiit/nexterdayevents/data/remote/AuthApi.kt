package `in`.iotkiit.nexterdayevents.data.remote

import `in`.iotkiit.nexterdayevents.data.model.CustomResponse
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Query

interface AuthApi {

    @GET("/api/auth/verify")
    suspend fun verifyToken(
        @Header("Authorization") accessToken: String,
        @Query("fcmToken")
        fcmToken: String,

    ): CustomResponse<Unit>

}