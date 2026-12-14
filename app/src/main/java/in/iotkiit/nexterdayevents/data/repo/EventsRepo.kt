package `in`.iotkiit.nexterdayevents.data.repo

import com.google.gson.Gson
import `in`.iotkiit.nexterdayevents.data.model.CarouselData
import `in`.iotkiit.nexterdayevents.data.model.CreateTeamBody
import `in`.iotkiit.nexterdayevents.data.model.CustomResponse
import `in`.iotkiit.nexterdayevents.data.model.Event
import `in`.iotkiit.nexterdayevents.data.model.GetTeamResponse
import `in`.iotkiit.nexterdayevents.data.model.PaginatedData
import `in`.iotkiit.nexterdayevents.data.model.UpdatePaymentBody
import `in`.iotkiit.nexterdayevents.data.remote.EventApi
import `in`.iotkiit.nexterdayevents.data.remote.TeamApi
import `in`.iotkiit.nexterdayevents.state.UiState
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import okio.IOException
import retrofit2.HttpException
import javax.inject.Inject

class EventsRepo @Inject constructor(
    private val eventApi: EventApi, private val teamApi: TeamApi
) {
    private val _eventCache = MutableStateFlow<Map<String, Event>>(emptyMap())
    val eventCache = _eventCache.asStateFlow()

    private val eventCacheTimestamps = java.util.concurrent.ConcurrentHashMap<String, Long>()
    var lastRefreshTime: Long = 0L

    fun cacheEvent(event: Event) {
        synchronized(this) {
            _eventCache.value = _eventCache.value + (event.id to event)
            eventCacheTimestamps[event.id] = System.currentTimeMillis()
        }
    }

    fun cacheEvents(events: List<Event>) {
        synchronized(this) {
            _eventCache.value = _eventCache.value + events.associateBy { it.id }
            val now = System.currentTimeMillis()
            events.forEach { eventCacheTimestamps[it.id] = now }
        }
    }

    fun pruneCache(refreshStartTime: Long) {
        synchronized(this) {
            val currentCache = _eventCache.value.toMutableMap()
            val iterator = currentCache.iterator()
            var modified = false
            while (iterator.hasNext()) {
                val entry = iterator.next()
                val timestamp = eventCacheTimestamps[entry.key] ?: 0L
                if (timestamp < refreshStartTime) {
                    iterator.remove()
                    eventCacheTimestamps.remove(entry.key)
                    modified = true
                }
            }
            if (modified) {
                _eventCache.value = currentCache
            }
        }
    }

    suspend fun fetchAllEvents(
        page: Int,
        field: String,
        direction: String,
        accessToken: String
    ): CustomResponse<PaginatedData<Event>>? {
        return try {
            val response = eventApi.getAllEvents(
                page = page,
                field = field,
                direction = direction,
                accessToken = accessToken
            )
            response.data?.data?.let {
                cacheEvents(it)
                if (page == 1 && lastRefreshTime > 0) {
                    pruneCache(lastRefreshTime)
                }
            }
            response
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    suspend fun getTagEvents(
        page: Int,
        tag: String,
        accessToken: String
    ): CustomResponse<PaginatedData<Event>>? {
        return try {
            val response = eventApi.getTagEvents(
                page = page,
                tag = tag,
                accessToken = accessToken
            )
            response.data?.data?.let {
                cacheEvents(it)
                if (page == 1 && lastRefreshTime > 0) {
                    pruneCache(lastRefreshTime)
                }
            }
            response
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    suspend fun getPopularEvents(
        accessToken: String
    ): UiState<CustomResponse<PaginatedData<Event>>> {
        val response = eventApi.getAllPopularEvents(
            accessToken = accessToken
        )
        if (response.isSuccessful) {
            val body = response.body()!!
            body.data?.data?.let { cacheEvents(it) }
            return UiState.Success(body)
        } else
            return UiState.Failed(response.message())
    }

    suspend fun getCarousel(
        accessToken: String
    ): UiState<CustomResponse<CarouselData>> {
        val response = eventApi.getCarousel(
            accessToken = accessToken
        )
        return if (response.isSuccessful) {
            val body = response.body()!!
            val allCarouselEvents = body.data?.popular.orEmpty() + body.data?.upcoming.orEmpty()
            if (allCarouselEvents.isNotEmpty()) {
                cacheEvents(allCarouselEvents)
            }
            UiState.Success(body)
        } else
            UiState.Failed(response.message())
    }

    suspend fun getEventById(
        eventId: String,
        accessToken: String
    ): Flow<UiState<CustomResponse<Event>>> {
        return flow {
            try {
                emit(UiState.Loading)

                val response = eventApi.getEventById(
                    eventId = eventId,
                    accessToken = accessToken
                )

                if (response.success) {
                    response.data?.let { cacheEvent(it) }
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

    suspend fun updatePayment(
        teamId: String,
        accessToken: String,
        updatePaymentBody: UpdatePaymentBody
    ): Flow<UiState<CustomResponse<Unit>>> {
        return flow {
            try {
                emit(UiState.Loading)
                val response = eventApi.updatePayment(
                    accessToken = accessToken,
                    updatePaymentBody = updatePaymentBody,
                    teamId = teamId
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
        accessToken: String,
        createTeamBody: CreateTeamBody
    ): Flow<UiState<CustomResponse<GetTeamResponse>>> {
        return flow {
            try {
                emit(UiState.Loading)

                val response =
                    teamApi.createTeam(
                        accessToken = accessToken,
                        id = eventId,
                        createTeamBody = createTeamBody
                    )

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
            val response = eventApi.getAllJoinedEvents(
                page = page,
                field = field,
                direction = direction,
                accessToken = accessToken
            )
            response.data?.data?.let { cacheEvents(it) }
            response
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
            val response = eventApi.getAllFavoriteEvents(
                page = page,
                field = field,
                direction = direction,
                accessToken = accessToken
            )
            response.data?.data?.let { cacheEvents(it) }
            response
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
                val response = eventApi.favoriteEvent(eventId, accessToken)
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
                val response = eventApi.unfavoriteEvent(eventId, accessToken)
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