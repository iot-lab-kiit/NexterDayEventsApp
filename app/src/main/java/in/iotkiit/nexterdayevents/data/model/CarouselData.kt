package `in`.iotkiit.nexterdayevents.data.model

import com.google.gson.annotations.SerializedName

data class CarouselData(
    @SerializedName("popular")
    val popular: List<Event>? = null,

    @SerializedName(value = "upcomming", alternate = ["upcoming"])
    val upcoming: List<Event>? = null
)
