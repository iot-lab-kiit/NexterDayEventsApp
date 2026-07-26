package `in`.iotkiit.nexterdayevents.data.model

import com.google.gson.annotations.SerializedName

data class Event(
    @SerializedName("id")
    val id: String,

    @SerializedName("paid")
    val paid: Boolean,

    @SerializedName("paymentQr")
    val paymentQrUrl: String?,

    @SerializedName("name")
    val name: String,

    @SerializedName("societyId")
    val societyId: String,

    @SerializedName("about")
    val about: String,

    @SerializedName("websiteUrl")
    val websiteUrl: String?,

    @SerializedName("emails")
    val emails: List<String>? = null,

    @SerializedName("guidlines")
    val guidelines: List<String>? = null,

    @SerializedName("phoneNumbers")
    val phoneNumbers: List<String>? = null,

    @SerializedName("registrationUrl")
    val registrationUrl: String?,

    @SerializedName("price")
    val price: Double,

    @SerializedName("from")
    val from: String,

    @SerializedName("to")
    val to: String,

    @SerializedName("deadline")
    val deadline: String,

    @SerializedName("maxTeamSize")
    val maxTeamSize: Int,

    @SerializedName("isOutsideParticipantAllowed")
    val isOutsideParticipantAllowed: Boolean,

    @SerializedName("tags")
    val tags: List<String>? = null,

    @SerializedName("teamCount")
    val teamCount: Int,

    @SerializedName("isApproved")
    val isApproved: Boolean,

    @SerializedName("createdAt")
    val createdAt: String,

    @SerializedName("updatedAt")
    val updatedAt: String,

    @SerializedName("society")
    val society: Society,

    @SerializedName("details")
    val details: List<EventDetail>,

    @SerializedName("images")
    val images: List<Image>,

    @SerializedName("joined")
    val joined: Boolean,

    @SerializedName("isFavorite")
    val isFavorite: Boolean,

    @SerializedName("isLeader")
    val isLeader: Boolean,

    @SerializedName("paymentStatus")
    val paymentStatus : String,

)
