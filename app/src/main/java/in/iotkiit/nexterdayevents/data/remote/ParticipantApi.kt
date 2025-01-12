package `in`.iotkiit.nexterdayevents.data.remote

import `in`.iotkiit.nexterdayevents.data.model.CustomResponse
import `in`.iotkiit.nexterdayevents.data.model.Participant
import `in`.iotkiit.nexterdayevents.data.model.ParticipantDetailRequest
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.PATCH

interface ParticipantApi {

    @GET("participants")
    suspend fun getProfile(
        @Header("Authorization") accessToken: String
    ): CustomResponse<Participant>

    @PATCH("participants")
    suspend fun updateProfile(
        @Header("Authorization") accessToken: String,
        @Body participantDetailRequest: ParticipantDetailRequest
    ): CustomResponse<Unit>

}