package `in`.iotkiit.nexterdayevents.data.model

import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.Path

interface TeamApi {
    @POST("events/participants/team/create/{id}")
    suspend fun createTeam(
        @Header("Authorization") accessToken: String,
        @Body createTeamBody: CreateTeamBody,
        @Path("id") id: String,
        ): CustomResponse<Unit>

    @POST("events/participants/team/join/{id}")
    suspend fun JoinTeam(
        @Header("Authorization") accessToken: String,
        @Path("id") id: String,
        ): CustomResponse<Unit>

    @GET("events/participants/team/{id}")
    suspend fun getTeam(
        @Header("Authorization") accessToken: String,
        @Path("id") id: String,

        ): CustomResponse<GetTeamResponse>

}