package `in`.iotkiit.nexterdayevents.data.model

import com.google.gson.annotations.SerializedName

data class Image(
    @SerializedName("url")
    val url: String,

    @SerializedName("key")
    val key: String,

    @SerializedName("eventId")
    val eventId: String
)