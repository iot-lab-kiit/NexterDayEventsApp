package `in`.iotkiit.nexterdayevents.vm

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.cachedIn
import dagger.hilt.android.lifecycle.HiltViewModel
import `in`.iotkiit.nexterdayevents.data.model.Event
import `in`.iotkiit.nexterdayevents.data.repo.EventsPagingSource
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class EventsFetchViewModel @Inject constructor(
    private val eventsPagingSource: EventsPagingSource
) : ViewModel() {

    private val _eventsResponse: MutableStateFlow<PagingData<Event>> =
        MutableStateFlow(PagingData.empty())
    val eventsResponse = _eventsResponse.asStateFlow()

    init {
        viewModelScope.launch {
            Pager(PagingConfig(pageSize = 10,
                enablePlaceholders = true)) {
                eventsPagingSource
            }.flow.cachedIn(viewModelScope).collect {
                _eventsResponse.value = it
            }
        }
    }

}
