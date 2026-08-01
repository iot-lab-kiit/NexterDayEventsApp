import java.time.Instant

/**
 * Parse a backend ISO-8601 timestamp into an [Instant].
 *
 * The backend returns UTC timestamps with a "Z" suffix (e.g. "2026-07-25T10:00:00Z").
 * The previous implementation used [java.time.LocalDateTime.parse] with
 * [java.time.format.DateTimeFormatter.ISO_DATE_TIME], which throws
 * [java.time.format.DateTimeParseException] on any "Z" or offset string
 * because [java.time.LocalDateTime] does not carry zone information.
 *
 * Returning [Instant] (and comparing against [Instant.now] in callers) is
 * both crash-safe and timezone-correct: a "Z" timestamp is anchored to
 * UTC, and comparisons against the current instant are unambiguous.
 */
fun parseDate(dateString: String): Instant {
    return Instant.parse(dateString)
}
