package org.prathmesh.nearby_shopping_assistant_v1.data.remote

import retrofit2.http.GET
import retrofit2.http.Query

interface GeoapifyApi {
    @GET("v2/places")
    suspend fun searchPlaces(
        @Query("apiKey") apiKey: String,
        @Query("categories") categories: String,
        @Query("bias") bias: String,
        @Query("filter") filter: String,
        @Query("limit") limit: Int = 30
    ): GeoapifyPlacesResponse
}