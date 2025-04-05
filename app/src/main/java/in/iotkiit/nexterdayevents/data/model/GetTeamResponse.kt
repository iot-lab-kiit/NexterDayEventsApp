package `in`.iotkiit.nexterdayevents.data.model

import com.google.gson.annotations.SerializedName

data class GetTeamResponse(
    @SerializedName("id")  // TeamID
    val id: String,
    @SerializedName("name")
    val name: String,

    @SerializedName("leaderId")
    val leaderId: String,

    @SerializedName("eventId")
    val eventId: String,

    @SerializedName("createdAt")
    val createdAt: String,

    @SerializedName("updatedAt")
    val updatedAt: String,

    @SerializedName("payment_status")
    val paymentStatus: String?,

    @SerializedName("leader")
    val leader: Leader,

    @SerializedName("members")
    val members: List<Member>
)
