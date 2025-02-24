package `in`.iotkiit.nexterdayevents.data.model

import com.google.gson.annotations.SerializedName

data class GetTeamResponse(
    @SerializedName("id")
    val id : String,

    @SerializedName("name")
    val name : String,

    @SerializedName("leaderId")
    val leaderId  : String,

    @SerializedName("eventId")
    val eventId : String,

    @SerializedName("createdAt")
    val createdAt : String,

    @SerializedName("updatedAt")
    val updatedAt : String,

    @SerializedName("leader")
    val leader    : Leader,

    @SerializedName("members")
    val members   : List<Members>
)
