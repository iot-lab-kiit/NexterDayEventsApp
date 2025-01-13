package `in`.iotkiit.nexterdayevents.data.repo

import android.util.Log
import `in`.iotkiit.nexterdayevents.data.model.CustomResponse
import `in`.iotkiit.nexterdayevents.data.model.Event
import `in`.iotkiit.nexterdayevents.data.model.PaginatedData
import `in`.iotkiit.nexterdayevents.data.remote.EventApi
import `in`.iotkiit.nexterdayevents.state.UiState
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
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

    suspend fun getEventById(
        eventId: String,
        accessToken: String
    ) : Flow<UiState<CustomResponse<Event>>> {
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
            } catch (e: Exception) {
                emit(UiState.Failed(e.message ?: "An unexpected error occurred"))
            }
        }
    }

    suspend fun joinEvent(
        eventId: String,
        accessToken: String
    ) : Flow<UiState<CustomResponse<Unit>>> {
        return flow {
            try {
                emit(UiState.Loading)

                val response = api.joinEvent(eventId, accessToken)

                if(response.success) {
                    emit(UiState.Success(response))
                } else {
                    emit(UiState.Success(response))
                }
            }
            catch (e: Exception) {
                emit(UiState.Failed(e.message ?: "An unexpected error occurred"))
            }
        }
    }
}