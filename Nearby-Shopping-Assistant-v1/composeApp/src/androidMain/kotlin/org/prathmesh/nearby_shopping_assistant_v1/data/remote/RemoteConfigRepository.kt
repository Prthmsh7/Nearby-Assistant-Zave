package org.prathmesh.nearby_shopping_assistant_v1.data.remote

import com.google.firebase.remoteconfig.FirebaseRemoteConfig
import com.google.firebase.remoteconfig.FirebaseRemoteConfigSettings
import kotlinx.coroutines.tasks.await

// This is where the actual is 
actual class RemoteConfigRepository actual constructor() {
    private val remoteConfig = FirebaseRemoteConfig.getInstance().apply {
        setConfigSettingsAsync(
            FirebaseRemoteConfigSettings.Builder().setMinimumFetchIntervalInSeconds(3600).build()
        )
        setDefaultsAsync(mapOf(
            "default_radius_km" to 10.0,
            "featured_category" to "electronics",
            "banner_message" to "Explore deals near you!"
        ))
    }

    actual suspend fun fetchAndActivate() = remoteConfig.fetchAndActivate().await()
    actual fun getDefaultRadius(): Double = remoteConfig.getDouble("default_radius_km")
    actual fun getFeaturedCategory(): String = remoteConfig.getString("featured_category")
    actual fun getBannerMessage(): String = remoteConfig.getString("banner_message")
}