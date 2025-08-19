package `in`.iotkiit.nexterdayevents.view.util

import java.time.Instant
import java.time.ZoneId
import java.time.ZonedDateTime

fun getEventStatus(fromDateTime: String, toDateTime: String): EventStatus {
    return try {
        val zoneId = ZoneId.of("Asia/Kolkata")

        val eventStartTime = Instant.parse(fromDateTime).atZone(zoneId)
        val eventEndTime = Instant.parse(toDateTime).atZone(zoneId)
        val currentDateTime = ZonedDateTime.now(zoneId)

        when {
            currentDateTime.isBefore(eventStartTime) -> EventStatus.UPCOMING
            currentDateTime.isAfter(eventEndTime) -> EventStatus.ENDED
            else -> EventStatus.LIVE
        }
    } catch (e: Exception) {
        EventStatus.UPCOMING
    }
}