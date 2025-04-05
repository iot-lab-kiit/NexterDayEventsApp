package `in`.iotkiit.nexterdayevents.data.remote

import `in`.iotkiit.nexterdayevents.data.model.CreateTeamBody
import `in`.iotkiit.nexterdayevents.data.model.CustomResponse
import `in`.iotkiit.nexterdayevents.data.model.GetTeamIdResponse
import `in`.iotkiit.nexterdayevents.data.model.GetTeamResponse
import `in`.iotkiit.nexterdayevents.data.model.LeaveTeamBody
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.Path
interface TeamApi {
    @POST("events/participants/team/leave/{teamId}")
    suspend fun leaveTeam(
        @Header("Authorization") accessToken: String,
        @Body leaveTeamBody: LeaveTeamBody,
        @Path("teamId") teamId: String,
    ): CustomResponse<Unit>

    @POST("events/participants/team/create/{id}") // id = EventId
    suspend fun createTeam(
        @Header("Authorization") accessToken: String,
        @Body createTeamBody: CreateTeamBody,
        @Path("id") id: String,
    ): CustomResponse<GetTeamResponse>

    @GET("events/participants/team/{id}") // id = TeamId
    suspend fun getTeam(
        @Header("Authorization") accessToken: String,
        @Path("id") id: String,
    ): CustomResponse<GetTeamResponse>

    @GET("events/participants/teamId/{eventId}")
    suspend fun getTeamId(
        @Header("Authorization") accessToken: String,
        @Path("eventId") eventId: String
    ): CustomResponse<GetTeamIdResponse>

    @POST("events/participants/team/updateName/{id}") // id = TeamId
    suspend fun updateTeamName(
        @Header("Authorization") accessToken: String,
        @Path("id") id: String,
        @Body createTeamBody: CreateTeamBody
    ): CustomResponse<Unit>

    @POST("events/participants/team/join/{id}") // id = TeamId
    suspend fun joinTeam(
        @Header("Authorization") accessToken: String,
        @Path("id") id: String,
    ): CustomResponse<Unit>

}