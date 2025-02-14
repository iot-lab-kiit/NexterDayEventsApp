package `in`.iotkiit.nexterdayevents.view.util

import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

fun parseDate(dateString: String): LocalDateTime {
    val formatter = DateTimeFormatter.ISO_DATE_TIME
    return LocalDateTime.parse(dateString, formatter)
}