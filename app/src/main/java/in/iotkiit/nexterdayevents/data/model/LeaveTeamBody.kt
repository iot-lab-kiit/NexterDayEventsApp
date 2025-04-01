package `in`.iotkiit.nexterdayevents.data.model

import com.google.gson.annotations.SerializedName

data class LeaveTeamBody (
    @SerializedName("memberId")
    val memberId : String?
)