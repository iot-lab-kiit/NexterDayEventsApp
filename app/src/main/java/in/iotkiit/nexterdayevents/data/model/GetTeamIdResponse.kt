package `in`.iotkiit.nexterdayevents.data.model

import com.google.gson.annotations.SerializedName

data class GetTeamIdResponse (
    @SerializedName("id")  // TeamID
    val id: String
)