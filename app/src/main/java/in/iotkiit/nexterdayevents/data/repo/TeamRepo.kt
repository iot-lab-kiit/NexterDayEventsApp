package `in`.iotkiit.nexterdayevents.data.repo

import coil.network.HttpException
import com.google.gson.Gson
import `in`.iotkiit.nexterdayevents.data.model.CreateTeamBody
import `in`.iotkiit.nexterdayevents.data.model.CustomResponse
import `in`.iotkiit.nexterdayevents.data.model.GetTeamIdResponse
import `in`.iotkiit.nexterdayevents.data.model.GetTeamResponse
import `in`.iotkiit.nexterdayevents.data.model.LeaveTeamBody
import `in`.iotkiit.nexterdayevents.data.remote.TeamApi
import `in`.iotkiit.nexterdayevents.state.UiState
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import java.net.UnknownHostException
import javax.inject.Inject

class TeamRepo @Inject constructor(
    private val api: TeamApi
) {
    suspend fun getTeamId(
        accessToken: String,
        eventId: String
    ): Flow<UiState<CustomResponse<GetTeamIdResponse>>> {
        return flow {
            try {
                emit(UiState.Loading)
                val response = api.getTeamId(accessToken, eventId)
                if (response.success) {
                    emit(UiState.Success(response))
                } else {
                    emit(UiState.Failed(response.message ?: "Failed to get Team Id"))
                }
            } catch (e: UnknownHostException) {
                emit(UiState.Failed("No internet connection"))
            } catch (e: HttpException) {
                emit(UiState.Failed("Server error please try later! "))
            } catch (e: Exception) {
                emit(UiState.Failed(e.message.toString()))
            }
        }
    }

    suspend fun getTeam(
        accessToken: String,
        id: String
    ): Flow<UiState<CustomResponse<GetTeamResponse>>> {
        return flow {
            try {
                emit(UiState.Loading)
                val response = api.getTeam(accessToken, id)
                if (response.success) {
                    emit(UiState.Success(response))
                } else {
                    emit(UiState.Failed(response.message ?: "Failed to get team"))
                }
            } catch (e: UnknownHostException) {
                emit(UiState.Failed("No internet connection"))
            } catch (e: HttpException) {
                emit(UiState.Failed("Server error please try later! "))
            } catch (e: Exception) {
                emit(UiState.Failed(e.message.toString()))
            }
        }
    }

    suspend fun createTeam(
        accessToken: String,
        createBody: CreateTeamBody,
        id: String
    ): Flow<UiState<CustomResponse<GetTeamResponse>>> {
        return flow {
            try {
                emit(UiState.Loading)
                val response = api.createTeam(accessToken, createBody, id)
                if (response.success) {
                    emit(UiState.Success(response))
                } else {
                    emit(UiState.Failed(response.message ?: "Failed to create team"))
                }
            } catch (e: UnknownHostException) {
                emit(UiState.Failed("No internet connection"))
            } catch (e: HttpException) {
                emit(UiState.Failed("Server error please try later! "))
            } catch (e: Exception) {
                emit(UiState.Failed(e.message.toString()))
            } catch (e: retrofit2.HttpException) {
                // Parse error body if available
                val errorBody = e.response()?.errorBody()?.string()
                val errorMessage = try {
                    // Deserialize the error body to get the message
                    val errorResponse = Gson().fromJson(errorBody, CustomResponse::class.java)
                    errorResponse.message ?: "An unexpected error occurred"
                } catch (parseException: Exception) {
                    "An unexpected error occurred"
                }
                emit(UiState.Failed(errorMessage))
            }
        }
    }

    suspend fun joinTeam(accessToken: String, id: String): Flow<UiState<CustomResponse<Unit>>> {
        return flow {
            try {
                emit(UiState.Loading)
                val response = api.joinTeam(accessToken, id)
                if (response.success) {
                    emit(UiState.Success(response))
                } else {
                    emit(UiState.Failed(response.message ?: "Could not join team"))
                }
            } catch (e: UnknownHostException) {
                emit(UiState.Failed("No internet connection"))
            } catch (e: retrofit2.HttpException) {
                // Parse error body if available
                val errorBody = e.response()?.errorBody()?.string()
                val errorMessage = try {
                    // Deserialize the error body to get the message
                    val errorResponse = Gson().fromJson(errorBody, CustomResponse::class.java)
                    errorResponse.message ?: "An unexpected error occurred"
                } catch (parseException: Exception) {
                    "An unexpected error occurred"
                }
                emit(UiState.Failed(errorMessage))
            } catch (e: Exception) {
                emit(UiState.Failed(e.message.toString()))
            }
        }
    }

    suspend fun leaveTeam(
        accessToken: String,
        teamId: String,
        leaveTeamBody: LeaveTeamBody
    ): Flow<UiState<CustomResponse<Unit>>> {
        return flow {
            try {
                emit(UiState.Loading)
                val response = api.leaveTeam(accessToken, leaveTeamBody, teamId)
                if (response.success) {
                    emit(UiState.Success(response))
                } else {
                    emit(UiState.Failed(response.message ?: "Failed to leave team"))
                }
            } catch (e: UnknownHostException) {
                emit(UiState.Failed("No internet connection"))
            } catch (e: HttpException) {
                emit(UiState.Failed("Server error please try later! "))
            } catch (e: Exception) {
                emit(UiState.Failed(e.message.toString()))
            }
        }
    }

    suspend fun updateTeamName(
        accessToken: String,
        createBody: CreateTeamBody,
        id: String
    ): Flow<UiState<CustomResponse<Unit>>> {
        return flow {
            try {
                emit(UiState.Loading)
                val response = api.updateTeamName(accessToken, id, createBody)
                if (response.success) {
                    emit(UiState.Success(response))
                } else {
                    emit(UiState.Failed(response.message ?: "Failed to update team name"))
                }
            } catch (e: UnknownHostException) {
                emit(UiState.Failed("No internet connection"))
            } catch (e: HttpException) {
                emit(UiState.Failed("Server error please try later! "))
            } catch (e: Exception) {
                emit(UiState.Failed(e.message.toString()))
            }
        }
    }
}