package vn.edu.vlsc.lab6.model

import com.google.gson.annotations.SerializedName

/**
 * Product rating information returned by FakeStoreAPI.
 */
data class Rating(
    @SerializedName("rate") val rate: Double = 0.0,
    @SerializedName("count") val count: Int = 0
)

/**
 * Data transfer object mapped from FakeStoreAPI JSON responses using Gson.
 */
data class Product(
    @SerializedName("id") val id: Int,
    @SerializedName("title") val title: String,
    @SerializedName("price") val price: Double,
    @SerializedName("image") val imageUrl: String,
    @SerializedName("description") val description: String = "",
    @SerializedName("category") val category: String = "",
    @SerializedName("rating") val rating: Rating? = null
)
