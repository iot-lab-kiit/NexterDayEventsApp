package `in`.iotkiit.nexterdayevents.data.model

import com.google.gson.annotations.SerializedName

data class ParticipantDetailRequest(
    @SerializedName("firstname")
    val firstname: String,
    @SerializedName("lastname")
    val lastname: String,
    @SerializedName("countryCode")
    val countryCode: String,
    @SerializedName("branch")
    val branch: String,
    @SerializedName("phoneNumber")
    val phoneNumber: String,
    @SerializedName("whatsappNumber")
    val whatsappNumber: String,
    @SerializedName("countryCodeWhatsapp")
    val countryCodeWhatsapp: String,
    @SerializedName("studyYear")
    val studyYear: Int,
    @SerializedName("personalEmail")
    val personalEmail: String
)