package `in`.iotkiit.nexterdayevents.data.repo

import android.content.Context
import android.content.SharedPreferences
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import dagger.hilt.android.qualifiers.ApplicationContext
import `in`.iotkiit.nexterdayevents.data.model.Event
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ViewedEventsRepository @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val sharedPreferences: SharedPreferences =
        context.getSharedPreferences("viewed_events_prefs", Context.MODE_PRIVATE)
    
    private val gson = Gson()
    private val maxHistorySize = 20

    private val _viewedEventsFlow = MutableStateFlow<List<Event>>(emptyList())
    val viewedEventsFlow: StateFlow<List<Event>> = _viewedEventsFlow.asStateFlow()

    init {
        loadViewedEvents()
    }

    private fun loadViewedEvents() {
        val json = sharedPreferences.getString("viewed_events_list", null)
        if (!json.isNullOrEmpty()) {
            try {
                val type = object : TypeToken<List<Event>>() {}.type
                val list: List<Event> = gson.fromJson(json, type)
                _viewedEventsFlow.value = list
            } catch (e: Exception) {
                e.printStackTrace()
                _viewedEventsFlow.value = emptyList()
            }
        }
    }

    @Synchronized
    fun addViewedEvent(event: Event) {
        val currentList = _viewedEventsFlow.value.toMutableList()
        
        // Remove existing duplicate (if any) to move it to the front
        currentList.removeAll { it.id == event.id }
        
        // Add to the front (index 0)
        currentList.add(0, event)
        
        // Limit history size to last 20 viewed events
        val limitedList = if (currentList.size > maxHistorySize) {
            currentList.take(maxHistorySize)
        } else {
            currentList
        }
        
        _viewedEventsFlow.value = limitedList
        
        // Persist to SharedPreferences
        val json = gson.toJson(limitedList)
        sharedPreferences.edit().putString("viewed_events_list", json).apply()
    }

    fun getViewedEvents(): List<Event> {
        return _viewedEventsFlow.value
    }
}
