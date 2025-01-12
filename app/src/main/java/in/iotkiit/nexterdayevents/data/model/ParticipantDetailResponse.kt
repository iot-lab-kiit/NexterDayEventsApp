package `in`.iotkiit.nexterdayevents.data.model

import com.google.gson.annotations.SerializedName
import java.util.Date

data class ParticipantDetailResponse(
    @SerializedName("id")
    val id: String,
    @SerializedName("name")
    val name: String,
    @SerializedName("branch")
    val branch: String,
    @SerializedName("phoneNumber")
    val phoneNumber: String,
    @SerializedName("whatsappNumber")
    val whatsappNumber: String,
    @SerializedName("studyYear")
    val studyYear: Int,
    @SerializedName("participantId")
    val participantId: String,
    @SerializedName("createdAt")
    val createdAt: Date,
    @SerializedName("updatedAt")
    val updatedAt: Date
)
