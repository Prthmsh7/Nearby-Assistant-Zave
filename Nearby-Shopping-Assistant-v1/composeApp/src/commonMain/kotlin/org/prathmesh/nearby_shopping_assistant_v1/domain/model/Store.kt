package org.prathmesh.nearby_shopping_assistant_v1.domain.model


// this is a data class where we tell the structure of our data
data class Store(
    val name: String,
    val address: String,
    val distance: Double,
    val rating: Double? = null,
    val iconUrl: String? = null,
    val placeId: String,
    val lat: Double,
    val lng: Double
)


//  Simplified api response
// {
//   "results": [
//     {
//       "name": "Croma",
//       "vicinity": "Koramangala",
//       "geometry": { "location": { "lat": 12.933, "lng": 77.616 } },
//       "rating": 4.3,
//       "icon": "https://maps.gstatic.com/mapfiles/place_api/icons/shopping-71.png"
//     }
//   ]
// }