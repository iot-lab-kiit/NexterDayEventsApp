package `in`.iotkiit.nexterdayevents.data.model

import com.google.gson.annotations.SerializedName

data class UpdatePaymentResponse(
    @SerializedName("payment_status")
    val paymentStatus: String
)
