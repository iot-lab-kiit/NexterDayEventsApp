package `in`.iotkiit.nexterdayevents.data.model

import com.google.gson.annotations.SerializedName

data class ParticipantDetailRequest(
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

)