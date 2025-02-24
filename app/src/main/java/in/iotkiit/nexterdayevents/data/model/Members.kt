package `in`.iotkiit.nexterdayevents.data.model

import com.google.gson.annotations.SerializedName

data class Members(
    @SerializedName("teamId")
    val teamId : String,

    @SerializedName("participantId" )
    val participantId : String,

    @SerializedName("createdAt")
    val createdAt : String,

    @SerializedName("updatedAt")
    val updatedAt : String,

    @SerializedName("participant")
    val participant  : Participant

)
