package `in`.iotkiit.nexterdayevents.data.remote

import `in`.iotkiit.nexterdayevents.data.model.CustomResponse
import retrofit2.http.GET
import retrofit2.http.Header

interface AuthApi {

    @GET("auth/verify")
    suspend fun verifyToken(
        @Header("Authorization") accessToken: String
    ): CustomResponse<Unit>

}