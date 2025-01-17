package `in`.iotkiit.nexterdayevents.data.dummy

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import `in`.iotkiit.nexterdayevents.data.model.Event
import `in`.iotkiit.nexterdayevents.data.model.EventDetail
import `in`.iotkiit.nexterdayevents.data.model.Image
import `in`.iotkiit.nexterdayevents.data.model.Society
import `in`.iotkiit.nexterdayevents.data.model.Venue
import `in`.iotkiit.nexterdayevents.view.components.detail.EventTab

fun getDummyEvents(): List<Event> = listOf(


    Event(
        id = "gap-event",
        paid = false,
        name = "Tech Innovations Week",
        societyId = "tech-society-002",
        about = "A week-long series with workshops, keynotes, and exhibitions.",
        websiteUrl = "https://innovations.example.com",
        emails = listOf("info@innovations.com"),
        guidelines = listOf(
            "Arrive 15 minutes early.",
            "No outside food allowed.",
            "Badge required for entry."
        ),
        phoneNumbers = listOf("9876543333"),
        registrationUrl = "https://innovations.example.com/register",
        price = 0.0,
        from = "2025-03-10T09:00:00.000Z",
        to = "2025-03-10T18:00:00.000Z",
        deadline = "2025-03-09T23:59:00.000Z",
        participationCount = 100,
        createdAt = "2025-01-10T12:00:00.000Z",
        updatedAt = "2025-01-10T12:00:00.000Z",
        society = Society(
            id = "society-002",
            name = "Innovation Society",
            email = "contact@innovations.com",
            phoneNumber = "9876543334",
            websiteUrl = "https://innovations.example.com",
            createdAt = "2024-02-01T00:00:00.000Z",
            updatedAt = "2024-02-01T00:00:00.000Z"
        ),
        details = listOf(
            EventDetail(
                id = "day1",
                name = "Kickoff Keynote",
                from = "2025-03-10T09:00:00.000Z",
                to = "2025-03-10T11:00:00.000Z",
                type = "keynote",
                venueId = "venue-010",
                eventId = "gap-event",
                about = "Kickoff event with an inspiring keynote from industry leaders.",
                createdAt = null,
                updatedAt = null,
                venue = Venue(
                    id = "venue-010",
                    mapUrl = "https://maps.example.com/venue10",
                    name = "Main Auditorium"
                )
            ),
//            EventDetail(
//                id = "day3",
//                name = "Workshop: IoT",
//                from = "2025-03-12T14:00:00.000Z",
//                to = "2025-03-12T17:00:00.000Z",
//                type = "workshop",
//                venueId = "venue-011",
//                eventId = "gap-event",
//                about = "Hands-on workshop on IoT development and prototyping.",
//                createdAt = null,
//                updatedAt = null,
//                venue = Venue(
//                    id = "venue-011",
//                    mapUrl = "https://maps.example.com/venue11",
//                    name = "Tech Lab"
//                )
//            )
        ),
        images = listOf(
            Image(
                url = "https://example.com/innovations.jpg",
                key = "innovations-week"
            )
        ),
        joined = false,
        isFavorite = true
    ),

    // Single day event example (unchanged for reference)
    Event(
        id = "e1b2c3d4",
        paid = false,
        name = "Tech Workshop Series",
        societyId = "tech-society-001",
        about = "Learn the latest in web development technologies through hands-on workshops",
        websiteUrl = "https://workshop.example.com",
        emails = listOf("workshop@example.com", "support@example.com"),
        guidelines = listOf(
            "Bring your own laptop",
            "Install required software beforehand",
            "Basic programming knowledge required"
        ),
        phoneNumbers = listOf("9876543210", "9876543211"),
        registrationUrl = "https://workshop.example.com/register",
        price = 0.0,
        from = "2025-01-20T09:00:00.000Z",
        to = "2025-01-20T17:00:00.000Z",
        deadline = "2025-01-19T23:59:00.000Z",
        participationCount = 45,
        createdAt = "2025-01-15T10:00:00.000Z",
        updatedAt = "2025-01-15T10:00:00.000Z",
        society = Society(
            id = "tech-001",
            name = "Tech Society",
            email = "tech@society.com",
            phoneNumber = "9876543212",
            websiteUrl = "https://techsociety.example.com",
            createdAt = "2024-01-01T00:00:00.000Z",
            updatedAt = "2024-01-01T00:00:00.000Z"
        ),
        details = listOf(
            EventDetail(
                id = "morning-session",
                name = "Morning Session: Frontend Development",
                from = "2025-01-20T09:00:00.000Z",
                to = "2025-01-20T12:00:00.000Z",
                type = "workshop",
                venueId = "venue-001",
                eventId = "e1b2c3d4",
                about = "Introduction to React and modern frontend development practices.",
                createdAt = "2025-01-15T10:00:00.000Z",
                updatedAt = "2025-01-15T10:00:00.000Z",
                venue = Venue(
                    id = "venue-001",
                    mapUrl = "https://maps.example.com/venue1",
                    name = "Campus 17 Lab 1"
                )
            )
        ),
        images = listOf(
            Image(
                url = "https://example.com/workshop1.jpg",
                key = "workshop1"
            )
        ),
        joined = false,
        isFavorite = false
    ),

    // Multi-day event with gaps
    Event(
        id = "gap-event",
        paid = false,
        name = "Tech Innovations Week",
        societyId = "tech-society-002",
        about = "A week-long series with workshops, keynotes, and exhibitions.",
        websiteUrl = "https://innovations.example.com",
        emails = listOf("info@innovations.com"),
        guidelines = listOf(
            "Arrive 15 minutes early",
            "No outside food allowed",
            "Badge required for entry"
        ),
        phoneNumbers = listOf("9876543333"),
        registrationUrl = "https://innovations.example.com/register",
        price = 0.0,
        from = "2025-03-10T09:00:00.000Z",
        to = "2025-03-15T18:00:00.000Z",
        deadline = "2025-03-09T23:59:00.000Z",
        participationCount = 100,
        createdAt = "2025-01-10T12:00:00.000Z",
        updatedAt = "2025-01-10T12:00:00.000Z",
        society = Society(
            id = "tech-002",
            name = "Innovation Society",
            email = "contact@innovations.com",
            phoneNumber = "9876543334",
            websiteUrl = "https://innovations.example.com",
            createdAt = "2024-02-01T00:00:00.000Z",
            updatedAt = "2024-02-01T00:00:00.000Z"
        ),
        details = listOf(
            EventDetail(
                id = "day1",
                name = "Kickoff Keynote",
                from = "2025-03-10T09:00:00.000Z",
                to = "2025-03-10T11:00:00.000Z",
                type = "keynote",
                venueId = "venue-010",
                eventId = "gap-event",
                about = "Kickoff event with an inspiring keynote from industry leaders.",
                createdAt = null,
                updatedAt = null,
                venue = Venue(
                    id = "venue-010",
                    mapUrl = "https://maps.example.com/venue10",
                    name = "Main Auditorium"
                )
            ),
            // No sessions on Day 2
            EventDetail(
                id = "day3",
                name = "Workshop: IoT",
                from = "2025-03-12T14:00:00.000Z",
                to = "2025-03-12T17:00:00.000Z",
                type = "workshop",
                venueId = "venue-011",
                eventId = "gap-event",
                about = "Hands-on workshop on IoT development and prototyping.",
                createdAt = null,
                updatedAt = null,
                venue = Venue(
                    id = "venue-011",
                    mapUrl = "https://maps.example.com/venue11",
                    name = "Tech Lab"
                )
            ),
            // Day 4 with a single networking session
            EventDetail(
                id = "day4-networking",
                name = "Networking Session",
                from = "2025-03-13T16:00:00.000Z",
                to = "2025-03-13T18:00:00.000Z",
                type = "networking",
                venueId = null, // Venue not specified
                eventId = "gap-event",
                about = "Casual networking session to meet like-minded innovators.",
                createdAt = null,
                updatedAt = null,
                venue = null
            )
        ),
        images = listOf(
            Image(
                url = "https://example.com/innovations.jpg",
                key = "innovations-week"
            )
        ),
        joined = false,
        isFavorite = true
    ),

    // Multi-day overlapping sessions
    Event(
        id = "overlap-event",
        paid = true,
        name = "Overlap Festival",
        societyId = "society-003",
        about = "A three-day festival with overlapping talks and workshops.",
        websiteUrl = null,
        emails = listOf(),
        guidelines = listOf(),
        phoneNumbers = listOf(),
        registrationUrl = null,
        price = 500.0,
        from = "2025-04-01T09:00:00.000Z",
        to = "2025-04-03T17:00:00.000Z",
        deadline = "2025-03-31T23:59:00.000Z",
        participationCount = 150,
        createdAt = null.toString(),
        updatedAt = null.toString(),
        society = Society(
            id = "society-003",
            name = "Festival Society",
            email = null,
            phoneNumber = null,
            websiteUrl = null,
            createdAt = null,
            updatedAt = null
        ),
        details = listOf(
            EventDetail(
                id = "day1-session1",
                name = "Session 1: AI Future",
                from = "2025-04-01T09:00:00.000Z",
                to = "2025-04-01T12:00:00.000Z",
                type = "talk",
                venueId = "venue-020",
                eventId = "overlap-event",
                about = "Discussion on the future of AI.",
                createdAt = null,
                updatedAt = null,
                venue = Venue(
                    id = "venue-020",
                    mapUrl = "https://maps.example.com/venue20",
                    name = "Auditorium 1"
                )
            )
        ),
        images = listOf(),
        joined = true,
        isFavorite = false
    )
)

// Example usage:
@Composable
fun EventTabExample() {
    // Get the first event from the dummy data
    val event = getDummyEvents().first()

    EventTab(
        event = event,
        modifier = Modifier.fillMaxSize()
    )
}