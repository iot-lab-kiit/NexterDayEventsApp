package `in`.iotkiit.nexterdayevents.data.model

import com.google.gson.annotations.SerializedName

data class PaginatedData<T>(
    @SerializedName("currentPage")
    val currentPage: Int,
    @SerializedName("nextPage")
    val nextPage: Int?,
    @SerializedName("totalItems")
    val totalItems: Int,
    @SerializedName("totalPages")
    val totalPages: Int,
    @SerializedName("data")
    val data: List<T>
)
