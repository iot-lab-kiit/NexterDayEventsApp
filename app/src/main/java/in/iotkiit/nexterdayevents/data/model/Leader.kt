package `in`.iotkiit.nexterdayevents.data.model

import com.google.gson.annotations.SerializedName

data class Leader(
    @SerializedName("id")
    val id : String,

    @SerializedName("uid" )
    val uid : String,

    @SerializedName("rollNo")
    val rollNo : String,

    @SerializedName("universityEmail")
    val universityEmail : String,

    @SerializedName("isKiitStudent")
    val isKiitStudent   : Boolean,

    @SerializedName("imageUrl")
    val imageUrl : String,

    @SerializedName("fcmToken")
    val fcmToken : String,

    @SerializedName("createdAt")
    val createdAt : String,

    @SerializedName("updatedAt")
    val updatedAt : String,

    @SerializedName("detail")
    val  leaderDetail: ParticipantDetailResponse

)
