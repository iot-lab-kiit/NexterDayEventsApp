package `in`.iotkiit.nexterdayevents.data.model

data class EventDetails(
    val id: Int = 0,

    // About the event
    val title: String,
    val posterImage: Int,
    val description: String?,

    // Location and date
    val venue: String,
    val address: String?,
    val date: String,
    val time: String,
    val duration: String?,
    val language: String,

    // More info
    val organizer: String,
    val ticketPrice: Int?,
    val categories: List<String>?,
    val contactInfo: String?,
    val guidelines: String?,

    val isFavorite: Boolean = false,
)