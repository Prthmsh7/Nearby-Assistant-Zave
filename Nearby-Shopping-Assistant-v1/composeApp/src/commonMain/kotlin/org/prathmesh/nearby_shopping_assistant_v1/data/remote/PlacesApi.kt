package org.prathmesh.nearby_shopping_assistant_v1.data.remote

import org.prathmesh.nearby_shopping_assistant_v1.domain.model.Store

expect class PlacesApi() {
    suspend fun searchNearbyStores(
        query: String,
        lat: Double,
        lng: Double,
        radius: Double
    ): List<Store>
}