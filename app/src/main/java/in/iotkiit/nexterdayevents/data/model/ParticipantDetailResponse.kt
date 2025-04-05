package `in`.iotkiit.nexterdayevents.data.model

import com.google.gson.annotations.SerializedName
import java.util.Date

data class ParticipantDetailResponse(
    @SerializedName("id")
    val id : String,

    @SerializedName("firstname")
    val firstname : String,

    @SerializedName("lastname")
    val lastname : String,

    @SerializedName("branch")
    val branch : String,

    @SerializedName("phoneNumber")
    val phoneNumber : String,

    @SerializedName("countryCode")
    val countryCode : String,

    @SerializedName("whatsappNumber")
    val whatsappNumber : String,

    @SerializedName("countryCodeWhatsapp")
    val countryCodeWhatsapp: String,

    @SerializedName("studyYear")
    val studyYear : Int,

    @SerializedName("personalEmail")
    val personalEmail : String,

    @SerializedName("participantId")
    val participantId : String,

    @SerializedName("createdAt")
    val createdAt : String,

    @SerializedName("updatedAt")
    val updatedAt : String
)
