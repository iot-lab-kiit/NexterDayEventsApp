package `in`.iotkiit.nexterdayevents.data.model

import com.google.gson.annotations.SerializedName
import java.util.Date

data class Participant(
    @SerializedName("id")
    val id: String,

    @SerializedName("uid")
    val uid: String,

    @SerializedName("rollNo")
    val rollNo: String,

    @SerializedName("universityEmail")
    val universityEmail: String,

    @SerializedName("isKiitStudent")
    val isKiitStudent: Boolean,

    @SerializedName("imageUrl")
    val imageUrl: String?,

    @SerializedName("fcmToken")
    val fcmToken: String?,

    @SerializedName("createdAt")
    val createdAt: Date,

    @SerializedName("updatedAt")
    val updatedAt: Date,

    @SerializedName("detail")
    val detail: ParticipantDetailResponse,

)