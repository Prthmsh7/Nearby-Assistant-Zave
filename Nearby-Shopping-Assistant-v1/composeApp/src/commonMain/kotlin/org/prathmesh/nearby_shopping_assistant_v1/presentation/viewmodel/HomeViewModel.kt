package org.prathmesh.nearby_shopping_assistant_v1.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import org.prathmesh.nearby_shopping_assistant_v1.domain.model.Store
import org.prathmesh.nearby_shopping_assistant_v1.data.remote.RemoteConfigRepository
import org.prathmesh.nearby_shopping_assistant_v1.data.remote.PlacesRepository
import org.prathmesh.nearby_shopping_assistant_v1.data.local.LocalStorageRepository

// veiwmodel to control the home screenn data
class HomeViewModel(
    private val remoteConfigRepo: RemoteConfigRepository,
    private val placesRepo: PlacesRepository // expect/actual
) : ViewModel() {

    private val _bannerMessage = MutableStateFlow("Loading...")
    val bannerMessage: StateFlow<String> = _bannerMessage

    private val _featuredCategory = MutableStateFlow("electronics")
    val featuredCategory: StateFlow<String> = _featuredCategory

    private val _searchResults = MutableStateFlow<List<Store>>(emptyList())
    val searchResults: StateFlow<List<Store>> = _searchResults

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery

    private val localStorageRepo = LocalStorageRepository()

    init {
        loadRemoteConfig()
        _searchQuery.value = localStorageRepo.getSearchQuery()
        _searchResults.value = localStorageRepo.getStores()
    }

    private fun loadRemoteConfig() {
        viewModelScope.launch {
            try {
                remoteConfigRepo.fetchAndActivate()
            } catch (e: Exception) {
                e.printStackTrace()
            }
            _bannerMessage.value = remoteConfigRepo.getBannerMessage()
            _featuredCategory.value = remoteConfigRepo.getFeaturedCategory()
        }
    }

    // fun searchStores(query: String) {
    //     // TODO: Call Places API via repository
    //     // For now, mock data
    //     _searchResults.value = listOf(
    //         Store("Mock Store 1", "123 Main St", 1.2, 4.5, null, "1"),
    //         Store("Mock Store 2", "456 Elm St", 2.1, 4.0, null, "2")
    //     )
    // }
    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun searchStores(query: String, userLat: Double, userLng: Double) {
        // save what user typd so we can show it again latter
        localStorageRepo.saveSearchQuery(query)
        viewModelScope.launch {
            try {
                val radius = remoteConfigRepo.getDefaultRadius()
                val stores = placesRepo.searchNearbyStores(query, userLat, userLng, radius)
                _searchResults.value = stores
                localStorageRepo.saveStores(stores)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}