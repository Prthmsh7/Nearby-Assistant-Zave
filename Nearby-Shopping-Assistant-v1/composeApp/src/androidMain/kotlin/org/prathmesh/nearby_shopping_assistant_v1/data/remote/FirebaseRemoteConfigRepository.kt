package org.prathmesh.nearby_shopping_assistant_v1.data.remote

import com.google.firebase.remoteconfig.FirebaseRemoteConfig
import com.google.firebase.remoteconfig.FirebaseRemoteConfigSettings
import kotlinx.coroutines.tasks.await

class FirebaseRemoteConfigRepository {
    private val remoteConfig = FirebaseRemoteConfig.getInstance().apply {
        val configSettings = FirebaseRemoteConfigSettings.Builder()
            .setMinimumFetchIntervalInSeconds(3600) // 1 hour cache
            .build()
        setConfigSettingsAsync(configSettings)
        setDefaultsAsync(mapOf(
            "default_radius_km" to 10.0,
            "featured_category" to "electronics",
            "banner_message" to "Explore deals near you!"
        ))
    }

    suspend fun fetchAndActivate() {
        remoteConfig.fetchAndActivate().await()
    }

    fun getDefaultRadius(): Double = remoteConfig.getDouble("default_radius_km")
    fun getFeaturedCategory(): String = remoteConfig.getString("featured_category")
    fun getBannerMessage(): String = remoteConfig.getString("banner_message")
}