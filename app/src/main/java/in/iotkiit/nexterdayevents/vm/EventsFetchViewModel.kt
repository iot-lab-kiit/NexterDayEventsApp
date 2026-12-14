package `in`.iotkiit.nexterdayevents.vm

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.PagingSource
import androidx.paging.PagingState
import androidx.paging.cachedIn
import dagger.hilt.android.lifecycle.HiltViewModel
import `in`.iotkiit.nexterdayevents.data.model.CarouselData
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
import `in`.iotkiit.nexterdayevents.data.repo.TagEventsPagingSourceFactory
import `in`.iotkiit.nexterdayevents.data.repo.ViewedEventsRepository
import `in`.iotkiit.nexterdayevents.state.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.launch
import okio.IOException
import retrofit2.HttpException
import javax.inject.Inject

@HiltViewModel
class EventsFetchViewModel @Inject constructor(
    private val eventsPagingSource: EventsPagingSource,
    private val joinedEventsPagingSource: JoinedEventsPagingSource,
    private val favouriteEventsPagingSource: FavoriteEventsPagingSource,
    private val repository: EventsRepo,
    private val tagEventsPagingSourceFactory: TagEventsPagingSourceFactory,
    private val authRepo: AuthRepo,
    private val eventsRepo: EventsRepo,
    private val viewedEventsRepository: ViewedEventsRepository
) : ViewModel() {

    val viewedEvents = combine(
        viewedEventsRepository.viewedEventIdsFlow,
        eventsRepo.eventCache
    ) { ids, cache ->
        ids.mapNotNull { id -> cache[id] }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    private val _eventsResponse: MutableStateFlow<PagingData<Event>> =
        MutableStateFlow(PagingData.empty())
    val eventsResponse = _eventsResponse.asStateFlow()
    init{
        fetchAllEvents()
    }
    fun fetchAllEvents() {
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

    private val _isRefreshing = MutableStateFlow(false)
    val isRefreshing = _isRefreshing.asStateFlow()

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
    fun refreshEvents() {
        eventsRepo.lastRefreshTime = System.currentTimeMillis()
        if (_selectedTag.value != null) {
            fetchTaggedEvents(_selectedTag.value!!)
        } else {
            fetchAllEvents()
        }
    }

    private val _currentTag = MutableStateFlow<String?>(null)
    val tagEvents = _currentTag.flatMapLatest { tag ->
        if (tag == null) {
            // Return empty flow or default events when no tag is selected
            // Implement based on your app's requirements
            Pager(PagingConfig(pageSize = 10)) {
                // Return an empty paging source or default events source
                EmptyPagingSource()
            }.flow.cachedIn(viewModelScope)
        } else {
            Pager(PagingConfig(pageSize = 10)) {
                tagEventsPagingSourceFactory.create(tag)
            }.flow.cachedIn(viewModelScope)
        }
    }

    // Add to EventsFetchViewModel
    private val _selectedTag = MutableStateFlow<String?>(null)
    val selectedTag = _selectedTag.asStateFlow()

    fun setSelectedTag(tag: String?) {
        if (_selectedTag.value != tag) {
            _selectedTag.value = tag

            if (tag != null) {
                fetchTaggedEvents(tag)
            } else {
                fetchAllEvents()
            }
        }
    }


    fun setTag(tag: String) {
        _currentTag.value = tag
    }
    private class EmptyPagingSource : PagingSource<Int, Event>() {
        override fun getRefreshKey(state: PagingState<Int, Event>): Int? = null
        override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Event> =
            LoadResult.Page(emptyList(), null, null)
    }

    private val _tagEventResponse: MutableStateFlow<PagingData<Event>> =
        MutableStateFlow(PagingData.empty())
    val tagEventResponse = _tagEventResponse.asStateFlow()
    fun fetchTaggedEvents(tag: String) {
        setTag(tag)  // Use your existing setTag method
        viewModelScope.launch {
            Pager(
                PagingConfig(
                    pageSize = 10,
                    enablePlaceholders = true
                )
            ) {
                tagEventsPagingSourceFactory.create(tag)
            }.flow.cachedIn(viewModelScope).collect {
                _tagEventResponse.value = it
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

    private val _carouselEvents: MutableStateFlow<UiState<CustomResponse<CarouselData>>> =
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
                    if (response is UiState.Success) {
                        response.data.data?.let { event ->
                            viewedEventsRepository.addViewedEvent(event.id)
                        }
                    }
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

    fun clearViewedEvents() {
        viewedEventsRepository.clearViewedEvents()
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
