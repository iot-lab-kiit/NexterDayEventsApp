package `in`.iotkiit.nexterdayevents.data.model

data class CreateTeamResponse(
    val createdAt: String,
    val eventId: String,
    val id: String,
    val leaderId: String,
    val name: String,
    val updatedAt: String
)