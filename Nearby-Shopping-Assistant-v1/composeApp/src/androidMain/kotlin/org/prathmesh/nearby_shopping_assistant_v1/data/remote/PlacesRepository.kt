package org.prathmesh.nearby_shopping_assistant_v1.data.remote

import android.content.Context
import org.prathmesh.nearby_shopping_assistant_v1.R
import org.prathmesh.nearby_shopping_assistant_v1.domain.model.Store
import kotlin.math.*

actual class PlacesRepository(private val context: Context) {
    private val api = RetrofitProvider.geoapifyApi()

    actual suspend fun searchNearbyStores(query: String, lat: Double, lng: Double, radiusKm: Double): List<Store> {
        val key = context.getString(R.string.geoapify_api_key)
        val category = "commercial" // Geoapify requires strict valid taxonomy
        // Geoapify max limit is 50,000 meters otherwise it crashes lol
        val safeRadiusKm = if (radiusKm > 50.0) 50.0 else radiusKm // Geoapify max limit is 50,000 meters
        val filter = "circle:$lng,$lat,${(safeRadiusKm * 1000).toInt()}"
        val bias = "proximity:$lng,$lat"
        // getting the resposne from the api downloded
        val response = api.searchPlaces(key, category, bias, filter, limit = 500)

        val cleanQuery = query.trim()
        val filteredFeatures = if (cleanQuery.isNotBlank()) {
            // searching the text throug name and address and also inside array
            response.features.filter { feature ->
                val nameMatch = feature.properties.name?.contains(cleanQuery, ignoreCase = true) == true
                val addressMatch = feature.properties.formatted?.contains(cleanQuery, ignoreCase = true) == true
                val categoryMatch = feature.properties.categories?.any { it.contains(cleanQuery, ignoreCase = true) } == true
                nameMatch || addressMatch || categoryMatch
            }
        } else {
            response.features
        }

        return filteredFeatures.mapNotNull {
            val coords = it.geometry.coordinates
            val name = it.properties.name ?: return@mapNotNull null
            Store(
                name = name,
                address = it.properties.formatted.orEmpty(),
                distance = distanceKm(lat, lng, coords[1], coords[0]),
                rating = it.properties.rating,
                iconUrl = "https://api.geoapify.com/v1/icon/?type=material&color=red&icon=shopping-cart&apiKey=$key",
                placeId = it.properties.placeId ?: name + coords.joinToString(),
                lat = coords[1],
                lng = coords[0]
            )
        }
    }

    private fun distanceKm(lat1: Double, lon1: Double, lat2: Double, lon2: Double): Double {
        val dLat = Math.toRadians(lat2 - lat1)
        val dLng = Math.toRadians(lon2 - lon1)
        val a = sin(dLat / 2).pow(2.0) + cos(Math.toRadians(lat1)) * cos(Math.toRadians(lat2)) * sin(dLng / 2).pow(2.0)
        val c = 2.0 * atan2(sqrt(a), sqrt(1 - a))
        return 6371.0 * c
    }
}