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

    private val _viewedEventIdsFlow = MutableStateFlow<List<String>>(emptyList())
    val viewedEventIdsFlow: StateFlow<List<String>> = _viewedEventIdsFlow.asStateFlow()

    init {
        loadViewedEventIds()
    }

    private fun loadViewedEventIds() {
        val idsJson = sharedPreferences.getString("viewed_events_ids", null)
        if (!idsJson.isNullOrEmpty()) {
            try {
                val type = object : TypeToken<List<String>>() {}.type
                val list: List<String> = gson.fromJson(idsJson, type)
                _viewedEventIdsFlow.value = list
            } catch (e: Exception) {
                e.printStackTrace()
                _viewedEventIdsFlow.value = emptyList()
            }
        } else {
            // Migration: if there is old viewed_events_list, extract their IDs
            val listJson = sharedPreferences.getString("viewed_events_list", null)
            if (!listJson.isNullOrEmpty()) {
                try {
                    val type = object : TypeToken<List<Event>>() {}.type
                    val list: List<Event> = gson.fromJson(listJson, type)
                    val ids = list.map { it.id }
                    _viewedEventIdsFlow.value = ids
                    saveViewedEventIds(ids)
                    // Clear the old list JSON
                    sharedPreferences.edit().remove("viewed_events_list").apply()
                } catch (e: Exception) {
                    e.printStackTrace()
                    _viewedEventIdsFlow.value = emptyList()
                }
            } else {
                _viewedEventIdsFlow.value = emptyList()
            }
        }
    }

    private fun saveViewedEventIds(ids: List<String>) {
        val json = gson.toJson(ids)
        sharedPreferences.edit().putString("viewed_events_ids", json).apply()
    }

    @Synchronized
    fun addViewedEvent(eventId: String) {
        val currentIds = _viewedEventIdsFlow.value.toMutableList()
        
        // Remove existing duplicate (if any) to move it to the front
        currentIds.remove(eventId)
        
        // Add to the front (index 0)
        currentIds.add(0, eventId)
        
        // Limit history size to last 20 viewed events
        val limitedIds = if (currentIds.size > maxHistorySize) {
            currentIds.take(maxHistorySize)
        } else {
            currentIds
        }
        
        _viewedEventIdsFlow.value = limitedIds
        saveViewedEventIds(limitedIds)
    }

    fun clearViewedEvents() {
        _viewedEventIdsFlow.value = emptyList()
        sharedPreferences.edit().remove("viewed_events_ids").apply()
        // Also remove old key if it existed
        sharedPreferences.edit().remove("viewed_events_list").apply()
    }
}
