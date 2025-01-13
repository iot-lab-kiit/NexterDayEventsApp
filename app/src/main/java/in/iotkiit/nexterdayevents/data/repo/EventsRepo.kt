package `in`.iotkiit.nexterdayevents.data.repo

import android.util.Log
import `in`.iotkiit.nexterdayevents.data.model.CustomResponse
import `in`.iotkiit.nexterdayevents.data.model.Event
import `in`.iotkiit.nexterdayevents.data.model.PaginatedData
import `in`.iotkiit.nexterdayevents.data.remote.EventApi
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
}