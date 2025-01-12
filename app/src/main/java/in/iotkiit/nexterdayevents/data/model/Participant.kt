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
    @SerializedName("email")
    val email: String,
    @SerializedName("imageUrl")
    val imageUrl: String?,
    @SerializedName("createdAt")
    val createdAt: Date,
    @SerializedName("updatedAt")
    val updatedAt: Date,
    @SerializedName("detail")
    val detail: ParticipantDetailResponse
)