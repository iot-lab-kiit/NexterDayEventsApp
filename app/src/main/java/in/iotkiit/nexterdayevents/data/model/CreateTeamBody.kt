package `in`.iotkiit.nexterdayevents.data.model

import com.google.gson.annotations.SerializedName

data class CreateTeamBody(

    @SerializedName("teamName")
    val teamName: String,

    @SerializedName("invitedMembers")
    val invitedMembers: List<String>? = null

)
