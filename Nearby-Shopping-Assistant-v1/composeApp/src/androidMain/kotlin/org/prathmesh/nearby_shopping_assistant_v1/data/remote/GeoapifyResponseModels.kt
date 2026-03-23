package org.prathmesh.nearby_shopping_assistant_v1.data.remote

import com.google.gson.annotations.SerializedName

data class GeoapifyPlacesResponse(val features: List<GeoapifyFeature>)
data class GeoapifyFeature(val properties: GeoapifyProperties, val geometry: GeoapifyGeometry)
data class GeoapifyProperties(
    val name: String?,
    val formatted: String?,
    @SerializedName("rate") val rating: Double?,
    @SerializedName("place_id") val placeId: String?,
    val icon: String?,
    val categories: List<String>?
)
data class GeoapifyGeometry(val coordinates: List<Double>)