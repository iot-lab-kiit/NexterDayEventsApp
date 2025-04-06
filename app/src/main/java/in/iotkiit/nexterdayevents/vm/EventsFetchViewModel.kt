package `in`.iotkiit.nexterdayevents.vm

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.cachedIn
import androidx.paging.log
import dagger.hilt.android.lifecycle.HiltViewModel
import `in`.iotkiit.nexterdayevents.data.model.CreateTeamBody
import `in`.iotkiit.nexterdayevents.data.model.CustomResponse
import `in`.iotkiit.nexterdayevents.data.model.Event
import `in`.iotkiit.nexterdayevents.data.model.GetTeamResponse
import `in`.iotkiit.nexterdayevents.data.model.PaginatedData
import `in`.iotkiit.nexterdayevents.data.model.UpdatePaymentBody
import `in`.iotkiit.nexterdayevents.data.repo.AuthRepo
import `in`.iotkiit.nexterdayevents.data.repo.EventsPagingSource
import `in`.iotkiit.nexterdayevents.data.repo.EventsRepo
import `in`.iotkiit.nexterdayevents.data.repo.FavoriteEventsPagingSource
import `in`.iotkiit.nexterdayevents.data.repo.JoinedEventsPagingSource
import `in`.iotkiit.nexterdayevents.data.repo.TagEventsPagingSource
import `in`.iotkiit.nexterdayevents.state.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import okio.IOException
import retrofit2.HttpException
import javax.inject.Inject

@HiltViewModel
class EventsFetchViewModel @Inject constructor(
    private val eventsPagingSource: EventsPagingSource,
    private val joinedEventsPagingSource: JoinedEventsPagingSource,
    private val favouriteEventsPagingSource: FavoriteEventsPagingSource,
    private val authRepo: AuthRepo,
    private val eventsRepo: EventsRepo
) : ViewModel() {

    private val _eventsResponse: MutableStateFlow<PagingData<Event>> =
        MutableStateFlow(PagingData.empty())
    val eventsResponse = _eventsResponse.asStateFlow()

    init {
        fetchAllEvents()
    }

    private fun fetchAllEvents() {
        viewModelScope.launch {
            Pager(
                PagingConfig(
                    pageSize = 10,
                    enablePlaceholders = true
                )
            ) {
                eventsPagingSource
            }.flow.cachedIn(viewModelScope).collect {
                _eventsResponse.value = it
            }
        }
    }

    private val _updatePaymentState: MutableStateFlow<UiState<CustomResponse<Unit>>> =
        MutableStateFlow(UiState.Idle)
    val updatePaymentState = _updatePaymentState.asStateFlow()

    fun updatePayment(teamId: String, paymentId: String) {
        _updatePaymentState.value = UiState.Loading
        viewModelScope.launch {
            try {
                eventsRepo.updatePayment(
                    teamId = teamId,
                    accessToken = authRepo.getIdToken(),
                    UpdatePaymentBody(paymentId)
                ).collect { response ->
                    _updatePaymentState.value = response
                    Log.d("Updated Payment", "$response")
                }
            } catch (e: Exception) {
                _updatePaymentState.value =
                    UiState.Failed(e.message ?: "Unable to update the payment")
            }
        }
    }


    private val _joinEventState: MutableStateFlow<UiState<CustomResponse<GetTeamResponse>>> =
        MutableStateFlow(UiState.Idle)
    val joinEventState = _joinEventState.asStateFlow()

    fun joinEvent(eventId: String, name: String) {
        _joinEventState.value = UiState.Loading
        viewModelScope.launch {
            try {
                eventsRepo.joinEvent(
                    eventId = eventId,
                    accessToken = authRepo.getIdToken(),
                    CreateTeamBody(name)
                ).collect { response ->
                    _joinEventState.value = response
                    Log.d("Join Event", "$response")
                    getEventById(eventId)
                }
            } catch (e: Exception) {
                _joinEventState.value = UiState.Failed(e.message ?: "Unable to join event!")
            }
        }
    }

    private val _taggedEventsState: MutableStateFlow<PagingData<Event>> =
        MutableStateFlow(PagingData.empty())
    val taggedEventsState = _taggedEventsState.asStateFlow()

    fun fetchTaggedEvents(tag: String) {
        viewModelScope.launch {
            Pager(
                PagingConfig(
                    pageSize = 10,
                    enablePlaceholders = true
                )
            ) {
                TagEventsPagingSource(eventsRepo, authRepo, tag)
            }.flow.cachedIn(viewModelScope).collect {
                _taggedEventsState.value = it
            }
        }
    }


    private val _popularEvents: MutableStateFlow<UiState<CustomResponse<PaginatedData<Event>>>> =
        MutableStateFlow(UiState.Idle)
    val popularEvents = _popularEvents.asStateFlow()

    fun getPopularEventList() {
        getPopularEvents()
    }

    private fun getPopularEvents() {
        _popularEvents.value = UiState.Loading

        viewModelScope.launch {
            try {
                _popularEvents.value = eventsRepo.getPopularEvents(
                    accessToken = authRepo.getIdToken()
                )
            } catch (e: Exception) {
                _popularEvents.value = UiState.Failed(e.message ?: "Unable to Fetch Popular Events")
            }
        }
    }

    private val _carouselEvents: MutableStateFlow<UiState<CustomResponse<PaginatedData<Event>>>> =
        MutableStateFlow(UiState.Idle)
    val carouselEvents = _carouselEvents.asStateFlow()

    fun getCarouselEventList() {
        getCarouselEvents()
    }

    private fun getCarouselEvents() {
        _carouselEvents.value = UiState.Loading

        viewModelScope.launch {
            try {
                _carouselEvents.value = eventsRepo.getCarousel(
                    accessToken = authRepo.getIdToken()
                )
            } catch (e: Exception) {
                _carouselEvents.value =
                    UiState.Failed(e.message ?: "Unable to Fetch Carousel Events")
            }
        }
    }

    private val _eventById: MutableStateFlow<UiState<CustomResponse<Event>>> =
        MutableStateFlow(UiState.Idle)
    val eventById = _eventById.asStateFlow()

    fun getEventById(eventId: String) {
        _eventById.value = UiState.Loading
        viewModelScope.launch {
            try {
                eventsRepo.getEventById(
                    eventId = eventId,
                    accessToken = authRepo.getIdToken()
                ).collect { response ->
                    _eventById.value = response
                    Log.d("Event By Id", "$response")
                }
            } catch (e: IOException) {
                _eventById.value =
                    UiState.Failed("Network error: ${e.message ?: "No internet connection or network error"}")
            } catch (e: HttpException) {
                _eventById.value =
                    UiState.Failed("HTTP error: ${e.message ?: "Internal Server Error"}")
            } catch (e: Exception) {
                _eventById.value =
                    UiState.Failed("Unexpected error: ${e.message ?: "Unable to Fetch Event By Id"}")
            }
        }
    }

    private val _favoriteEventState: MutableStateFlow<UiState<CustomResponse<Unit>>> =
        MutableStateFlow(UiState.Idle)
    val favoriteEventState = _favoriteEventState.asStateFlow()

    fun favoriteEvent(eventId: String) {
        _favoriteEventState.value = UiState.Loading
        viewModelScope.launch {
            try {
                eventsRepo.favoriteEvent(
                    eventId = eventId,
                    accessToken = authRepo.getIdToken()
                ).collect { response ->
                    _favoriteEventState.value = response
                    Log.d("Favorite Event", "$response")
                }
            } catch (e: Exception) {
                _unfavoriteEventState.value =
                    UiState.Failed(e.message ?: "Unable to Unfavorite Event")
            }
        }
    }

    private val _unfavoriteEventState: MutableStateFlow<UiState<CustomResponse<Unit>>> =
        MutableStateFlow(UiState.Idle)
    val unfavoriteEventState = _unfavoriteEventState.asStateFlow()

    fun unfavoriteEvent(eventId: String) {
        _unfavoriteEventState.value = UiState.Loading
        viewModelScope.launch {
            try {
                eventsRepo.unfavoriteEvent(
                    eventId = eventId,
                    accessToken = authRepo.getIdToken()
                ).collect { response ->
                    _unfavoriteEventState.value = response
                    Log.d("Unfavorite Event", "$response")
                }
            } catch (e: Exception) {
                _unfavoriteEventState.value =
                    UiState.Failed(e.message ?: "Unable to Unfavorite Event")
            }
        }
    }

    private val _joinedEventsState: MutableStateFlow<PagingData<Event>> =
        MutableStateFlow(PagingData.empty())
    val joinedEventsState = _joinedEventsState.asStateFlow()

    fun fetchJoinedEvents() {
        viewModelScope.launch {
            Pager(
                PagingConfig(
                    pageSize = 10,
                    enablePlaceholders = true
                )
            ) {
                joinedEventsPagingSource
            }.flow.cachedIn(viewModelScope).collect {
                _joinedEventsState.value = it
            }
        }
    }

    private val _fetchFavoriteEventsState: MutableStateFlow<PagingData<Event>> =
        MutableStateFlow(PagingData.empty())
    val fetchFavoriteEventsState = _fetchFavoriteEventsState.asStateFlow()

    fun fetchFavoriteEvents() {
        viewModelScope.launch {
            Pager(
                PagingConfig(
                    pageSize = 10,
                    enablePlaceholders = true
                )
            ) {
                favouriteEventsPagingSource
            }.flow.cachedIn(viewModelScope).collect {
                _fetchFavoriteEventsState.value = it
            }
        }
    }

}
