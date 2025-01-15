package `in`.iotkiit.nexterdayevents.view.util

import `in`.iotkiit.nexterdayevents.data.model.Event
import java.time.Instant
import java.time.ZoneId
import java.time.temporal.ChronoUnit

fun Event.calculateEventDuration(): Int {
    val startInstant = Instant.parse(this.from)
    val endInstant = Instant.parse(this.to)

    // Calculate the duration in days, ensuring at least one day is counted
    val startDate = startInstant.atZone(ZoneId.systemDefault()).toLocalDate()
    val endDate = endInstant.atZone(ZoneId.systemDefault()).toLocalDate()

    // Add 1 to include the first day in the duration
    return ChronoUnit.DAYS.between(startDate, endDate).toInt() + 1
}
