package `in`.iotkiit.nexterdayevents.view.util

import `in`.iotkiit.nexterdayevents.data.model.EventDetails


fun updateEventBookmark(
    events: List<EventDetails>,
    eventId: Int,
    isBookmarked: Boolean
): List<EventDetails> {
    return events.map { event ->
        if (event.id == eventId) {
            event.copy(isFavorite = isBookmarked)
        } else {
            event
        }
    }
}
