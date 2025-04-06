package `in`.iotkiit.nexterdayevents.data.remote

import `in`.iotkiit.nexterdayevents.data.model.CustomResponse
import `in`.iotkiit.nexterdayevents.data.model.Event
import `in`.iotkiit.nexterdayevents.data.model.GetTeamResponse
import `in`.iotkiit.nexterdayevents.data.model.PaginatedData
import `in`.iotkiit.nexterdayevents.data.model.UpdatePaymentBody
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

interface EventApi {

    @GET("events")
    suspend fun getAllEvents(
        @Query("page") page: Int,
        @Query("field") field: String,
        @Query("direction") direction: String,
        @Header("Authorization") accessToken: String
    ) :CustomResponse<PaginatedData<Event>>

    @GET("events?page=1&field=teamCount&direction=desc")
    suspend fun getAllPopularEvents(
        @Header("Authorization") accessToken: String
    ) : Response<CustomResponse<PaginatedData<Event>>>

    @GET("events")
    suspend fun getTagEvents(
        @Query("page") page: Int,
        @Query("field") field: String,
        @Query("direction") direction: String,
        @Query("tags") tag: String,
        @Header("Authorization") accessToken: String
    ): CustomResponse<PaginatedData<Event>>

    @GET("events?page=1&field=from&direction=asc")
    suspend fun getCarousel(
        @Header("Authorization") accessToken: String
    ) : Response<CustomResponse<PaginatedData<Event>>>

    @GET("events/{id}")
    suspend fun getEventById(
        @Path("id") eventId: String,
        @Header("Authorization") accessToken: String
    ): CustomResponse<Event>

    @GET("events/participants")
    suspend fun getAllJoinedEvents(
        @Query("page") page: Int,
        @Query("field") field: String,
        @Query("direction") direction: String,
        @Header("Authorization") accessToken: String
    ): CustomResponse<PaginatedData<Event>>

    @GET("events/participants/favorite")
    suspend fun getAllFavoriteEvents(
        @Query("page") page: Int,
        @Query("field") field: String,
        @Query("direction") direction: String,
        @Header("Authorization") accessToken: String
    ): CustomResponse<PaginatedData<Event>>

    @POST("events/participants/favorite/{id}")
    suspend fun favoriteEvent(
        @Path("id") eventId: String,
        @Header("Authorization") accessToken: String
    ): CustomResponse<Unit>

    @POST("events/participants/team/updatePayment/{teamId}")
    suspend fun updatePayment(
        @Header("Authorization") accessToken: String,
        @Body updatePaymentBody: UpdatePaymentBody,
        @Path("teamId") teamId: String
    ): CustomResponse<Unit>

    @DELETE("events/participants/favorite/{id}")
    suspend fun unfavoriteEvent(
        @Path("id") eventId: String,
        @Header("Authorization") accessToken: String
    ): CustomResponse<Unit>

}