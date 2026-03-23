package org.prathmesh.nearby_shopping_assistant_v1.data.remote


// we're basically declaring what this class should do, but not how it works
expect class RemoteConfigRepository() {
    suspend fun fetchAndActivate(): Boolean
    fun getDefaultRadius(): Double
    fun getFeaturedCategory(): String
    fun getBannerMessage(): String
}