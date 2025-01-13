package `in`.iotkiit.nexterdayevents.data.repo

import `in`.iotkiit.nexterdayevents.data.model.CustomResponse
import `in`.iotkiit.nexterdayevents.data.model.Participant
import `in`.iotkiit.nexterdayevents.data.model.ParticipantDetailRequest
import `in`.iotkiit.nexterdayevents.data.remote.ParticipantApi
import `in`.iotkiit.nexterdayevents.state.UiState
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class ParticipantRepo @Inject constructor(
    private val participantApi: ParticipantApi
) {

    suspend fun getProfile(
        accessToken: String
    ): Flow<UiState<CustomResponse<Participant>>> {
        return flow {
            try {
                emit(UiState.Loading)

                val response = participantApi.getProfile(accessToken)

                if (response.success) {
                    emit(UiState.Success(response))
                } else {
                    emit(UiState.Failed(response.message ?: "User Not Found!"))
                }
            } catch (e: Exception) {
                emit(UiState.Failed(e.message ?: "An unexpected error occurred"))
            }
        }
    }

    suspend fun updateProfile(
        accessToken: String,
        participantDetailRequest: ParticipantDetailRequest
    ): Flow<UiState<CustomResponse<Unit>>> {
        return flow {
            try {
                emit(UiState.Loading)

                val response = participantApi.updateProfile(accessToken, participantDetailRequest)

                if (response.success) {
                    emit(UiState.Success(response))
                } else {
                    emit(UiState.Failed(response.message ?: "Failed to update profile"))
                }
            } catch (e: Exception) {
                emit(UiState.Failed(e.message ?: "An unexpected error occurred"))
            }
        }
    }


}