package `in`.iotkiit.nexterdayevents.data.repo

import android.util.Log.e
import com.google.gson.Gson
import `in`.iotkiit.nexterdayevents.data.model.CustomResponse
import `in`.iotkiit.nexterdayevents.data.model.Event
import `in`.iotkiit.nexterdayevents.data.model.PaginatedData
import `in`.iotkiit.nexterdayevents.data.remote.EventApi
import `in`.iotkiit.nexterdayevents.state.UiState
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import okio.IOException
import retrofit2.HttpException
import javax.inject.Inject

class EventsRepo @Inject constructor(
    private val api: EventApi
) {
    suspend fun fetchAllEvents(
        page: Int,
        field: String,
        direction: String,
        accessToken: String
    ): CustomResponse<PaginatedData<Event>>? {
        return try {
            api.getAllEvents(
                page = page,
                field = field,
                direction = direction,
                accessToken = accessToken
            )
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    suspend fun getPopularEvents(
        accessToken: String
    ): UiState<CustomResponse<PaginatedData<Event>>> {
        val response = api.getAllPopularEvents(
            accessToken = accessToken
        )
        if (response.isSuccessful)
            return UiState.Success(response.body()!!)
        else
            return UiState.Failed(response.message())
    }

    suspend fun getCarousel(
        accessToken: String
    ): UiState<CustomResponse<PaginatedData<Event>>> {
        val response = api.getCarousel(
            accessToken = accessToken
        )
        return if (response.isSuccessful)
            UiState.Success(response.body()!!)
        else
            UiState.Failed(response.message())
    }

    suspend fun getEventById(
        eventId: String,
        accessToken: String
    ): Flow<UiState<CustomResponse<Event>>> {
        return flow {
            try {
                emit(UiState.Loading)

                val response = api.getEventById(
                    eventId = eventId,
                    accessToken = accessToken
                )

                if (response.success) {
                    emit(UiState.Success(response))
                } else {
                    emit(UiState.Failed(response.message ?: "An unexpected error occurred"))
                }
            } catch (e: IOException) {
                emit(UiState.Failed("No internet connection or network error"))
            } catch (e: HttpException) {
                emit(UiState.Failed("HTTP error: ${e.message ?: "Internal Server Error"}"))
            } catch (e: Exception) {
                emit(UiState.Failed("Unexpected error: ${e.message ?: "An unexpected error occurred"}"))
            }
        }
    }

    suspend fun joinEvent(
        eventId: String,
        accessToken: String
    ): Flow<UiState<CustomResponse<Unit>>> {
        return flow {
            try {
                emit(UiState.Loading)

                val response = api.joinEvent(eventId, accessToken)

                if (response.success) {
                    emit(UiState.Success(response))
                } else {
                    emit(UiState.Failed(response.message ?: "An unexpected error occurred"))
                }
            } catch (e: HttpException) {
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
                emit(UiState.Failed(e.message ?: "An unexpected error occurred"))
            }
        }
    }

    suspend fun getAllJoinedEvents(
        page: Int,
        field: String,
        direction: String,
        accessToken: String
    ): CustomResponse<PaginatedData<Event>>? {
        return try {
            api.getAllJoinedEvents(
                page = page,
                field = field,
                direction = direction,
                accessToken = accessToken
            )
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    suspend fun getAllFavoriteEvents(
        page: Int,
        field: String,
        direction: String,
        accessToken: String
    ): CustomResponse<PaginatedData<Event>> {
        return try {
            api.getAllFavoriteEvents(
                page = page,
                field = field,
                direction = direction,
                accessToken = accessToken
            )
        } catch (e: Exception) {
            e.printStackTrace()
            CustomResponse(
                success = false,
                message = e.message ?: "An unexpected error occurred",
                data = null
            )
        }
    }


    suspend fun favoriteEvent(
        eventId: String,
        accessToken: String
    ): Flow<UiState<CustomResponse<Unit>>> {
        return flow {
            try {
                emit(UiState.Loading)
                val response = api.favoriteEvent(eventId, accessToken)
                if (response.success) {
                    emit(UiState.Success(response))
                } else {
                    emit(UiState.Failed(response.message ?: "Failed to favorite event"))
                }
            } catch (e: Exception) {
                emit(UiState.Failed(e.message ?: "An unexpected error occurred"))
            }
        }
    }

    suspend fun unfavoriteEvent(
        eventId: String,
        accessToken: String
    ): Flow<UiState<CustomResponse<Unit>>> {
        return flow {
            try {
                emit(UiState.Loading)
                val response = api.unfavoriteEvent(eventId, accessToken)
                if (response.success) {
                    emit(UiState.Success(response))
                } else {
                    emit(UiState.Failed(response.message ?: "Failed to unfavorite event"))
                }
            } catch (e: Exception) {
                emit(UiState.Failed(e.message ?: "An unexpected error occurred"))
            }
        }
    }

}