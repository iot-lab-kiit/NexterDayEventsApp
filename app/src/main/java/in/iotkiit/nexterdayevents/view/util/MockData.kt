package `in`.iotkiit.nexterdayevents.view.util

import `in`.iotkiit.nexterdayevents.data.model.Event
import `in`.iotkiit.nexterdayevents.data.model.EventDetail
import `in`.iotkiit.nexterdayevents.data.model.GetTeamResponse
import `in`.iotkiit.nexterdayevents.data.model.Image
import `in`.iotkiit.nexterdayevents.data.model.Leader
import `in`.iotkiit.nexterdayevents.data.model.Member
import `in`.iotkiit.nexterdayevents.data.model.Participant
import `in`.iotkiit.nexterdayevents.data.model.ParticipantDetailResponse
import `in`.iotkiit.nexterdayevents.data.model.Society
import `in`.iotkiit.nexterdayevents.data.model.Venue
import `in`.iotkiit.nexterdayevents.data.model.Country
import `in`.iotkiit.nexterdayevents.data.model.ParticipantDetailRequest
import java.util.Date

/**
 * Providing Mock Data for Compose Previews and Testing.
 * This object contains dummy instances of models used across the app.
 */
object MockData {

    val mockSociety = Society(
        id = "soc1",
        name = "IoT KIIT",
        email = "contact@iotkiit.in",
        phoneNumber = "+91 9876543210",
        websiteUrl = "https://iotkiit.in",
        createdAt = "2026-01-01T00:00:00Z",
        updatedAt = "2026-01-01T00:00:00Z"
    )

    val mockVenue = Venue(
        id = "v1",
        mapUrl = "https://maps.google.com",
        name = "Campus 6 Auditorium"
    )

    val mockEventDetail = EventDetail(
        id = "d1",
        name = "Day 1: Exhibition",
        from = "2026-07-25T10:00:00Z",
        to = "2026-07-25T18:00:00Z",
        type = "Exhibition",
        venueId = "v1",
        eventId = "1",
        about = "Full day exhibition of projects",
        createdAt = "2026-01-01T00:00:00Z",
        updatedAt = "2026-01-01T00:00:00Z",
        venue = mockVenue
    )

    val mockImage = Image(
        url = "https://via.placeholder.com/800x400",
        key = "img1"
    )

    val mockEvent = Event(
        id = "1",
        paid = true,
        paymentQrUrl = "https://upload.wikimedia.org/wikipedia/commons/2/2f/Rickrolling_QR_code.png",
        name = "NexterDay Tech Expo",
        societyId = "soc1",
        about = "A grand exhibition of technology and innovations. Join us for a day of learning and networking.",
        websiteUrl = "https://iotkiit.in",
        emails = listOf("contact@iotkiit.in"),
        guidelines = listOf("Bring your ID card", "Laptops are recommended"),
        phoneNumbers = listOf("+91 9876543210"),
        registrationUrl = "https://iotkiit.in/register",
        price = 299.0,
        from = "2026-07-25T10:00:00Z",
        to = "2026-07-25T18:00:00Z",
        deadline = "2026-07-24T23:59:59Z",
        maxTeamSize = 3,
        isOutsideParticipantAllowed = true,
        tags = listOf("Technology", "IoT"),
        teamCount = 12,
        isApproved = true,
        createdAt = "2026-01-01T00:00:00Z",
        updatedAt = "2026-01-01T00:00:00Z",
        society = mockSociety,
        details = listOf(mockEventDetail),
        images = listOf(mockImage),
        joined = false,
        isFavorite = true,
        isLeader = false,
        paymentStatus = "UNPAID"
    )

    val mockParticipantDetail = ParticipantDetailResponse(
        id = "pd1",
        firstname = "John",
        lastname = "Doe",
        branch = "Computer Science",
        phoneNumber = "9876543210",
        countryCode = "+91",
        whatsappNumber = "9876543210",
        countryCodeWhatsapp = "+91",
        studyYear = 3,
        personalEmail = "john.doe@example.com",
        participantId = "p1",
        createdAt = "2026-01-01T00:00:00Z",
        updatedAt = "2026-01-01T00:00:00Z"
    )

    val mockParticipant = Participant(
        id = "p1",
        uid = "uid1",
        rollNo = "2105123",
        universityEmail = "2105123@kiit.ac.in",
        isKiitStudent = true,
        imageUrl = "https://via.placeholder.com/150",
        fcmToken = "fcm_token",
        createdAt = Date(),
        updatedAt = Date(),
        detail = mockParticipantDetail
    )

    val mockLeader = Leader(
        id = "l1",
        uid = "uid1",
        rollNo = "2105123",
        universityEmail = "2105123@kiit.ac.in",
        isKiitStudent = true,
        imageUrl = "https://via.placeholder.com/150",
        fcmToken = "fcm_token",
        createdAt = "2026-01-01T00:00:00Z",
        updatedAt = "2026-01-01T00:00:00Z",
        leaderDetail = mockParticipantDetail
    )

    val mockMember = Member(
        teamId = "t1",
        participantId = "p2",
        createdAt = "2026-01-01T00:00:00Z",
        updatedAt = "2026-01-01T00:00:00Z",
        participant = mockParticipant.copy(id = "p2", detail = mockParticipantDetail.copy(firstname = "Jane", lastname = "Smith"))
    )

    val mockTeamResponse = GetTeamResponse(
        id = "t1",
        name = "The Innovators",
        leaderId = "l1",
        eventId = "1",
        createdAt = "2026-01-01T00:00:00Z",
        updatedAt = "2026-01-01T00:00:00Z",
        paymentStatus = "UNPAID",
        leader = mockLeader,
        members = listOf(mockMember)
    )

    val mockParticipantDetailRequest = ParticipantDetailRequest(
        firstname = "John",
        lastname = "Doe",
        countryCode = "+91",
        branch = "Computer Science",
        whatsappNumber = "9876543210",
        studyYear = 3,
        phoneNumber = "9876543210",
        countryCodeWhatsapp = "+91",
        personalEmail = "john.doe@example.com"
    )

    val mockCountry = Country(
        name = "India",
        phoneCode = "+91",
        isoCode = "IN",
        maxPhoneLength = 10
    )
}
