package `in`.iotkiit.nexterdayevents.data.model

import com.google.gson.annotations.SerializedName

data class EventDetail(
    @SerializedName("id")
    val id: String?,

    @SerializedName("name")
    val name: String?,

    @SerializedName("from")
    val from: String?,

    @SerializedName("to")
    val to: String?,

    @SerializedName("type")
    val type: String?,

    @SerializedName("venueId")
    val venueId: String?,

    @SerializedName("eventId")
    val eventId: String?,

    @SerializedName("about")
    val about: String?,

    @SerializedName("createdAt")
    val createdAt: String?,

    @SerializedName("updatedAt")
    val updatedAt: String?,

    @SerializedName("venue")
    val venue: Venue?
)
