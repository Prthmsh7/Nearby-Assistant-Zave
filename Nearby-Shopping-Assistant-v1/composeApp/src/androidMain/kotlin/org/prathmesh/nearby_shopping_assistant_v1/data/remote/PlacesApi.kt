package org.prathmesh.nearby_shopping_assistant_v1.data.remote

// import com.google.android.libraries.places.api.Places
import org.prathmesh.nearby_shopping_assistant_v1.AppContextProvider
import org.prathmesh.nearby_shopping_assistant_v1.domain.model.Store

actual class PlacesApi{

    // private val placesClient = Places.createClient(AppContextProvider.context)
    // private val api = GooglePlacesApi(placesClient)

    actual suspend fun searchNearbyStores(
        query: String,
        lat: Double,
        lng: Double,
        radius: Double
    ): List<Store> {
        // return api.searchNearbyStores(query, lat, lng, radius)
        return emptyList()
    }
}

