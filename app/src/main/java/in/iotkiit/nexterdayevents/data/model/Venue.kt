package `in`.iotkiit.nexterdayevents.data.model

import com.google.gson.annotations.SerializedName

data class Venue(
    @SerializedName("id")
    val id: String,

    @SerializedName("mapUrl")
    val mapUrl: String,

    @SerializedName("name")
    val name: String
)