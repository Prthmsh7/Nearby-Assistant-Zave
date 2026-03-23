package org.prathmesh.nearby_shopping_assistant_v1.data.remote

import retrofit2.http.GET
import retrofit2.http.Query

interface GeoapifyService {

    @GET("v2/places")
    suspend fun getNearbyPlaces(
        @Query("categories") category: String,
        @Query("filter") filter: String,
        @Query("apiKey") apiKey: String
    ): GeoapifyPlacesResponse
}