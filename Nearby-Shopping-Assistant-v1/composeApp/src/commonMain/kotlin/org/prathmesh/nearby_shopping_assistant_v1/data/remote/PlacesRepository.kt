package org.prathmesh.nearby_shopping_assistant_v1.data.remote

import org.prathmesh.nearby_shopping_assistant_v1.domain.model.Store

expect class PlacesRepository {
    suspend fun searchNearbyStores(query: String, lat: Double, lng: Double, radiusKm: Double): List<Store>
}