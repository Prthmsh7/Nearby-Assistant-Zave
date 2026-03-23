package org.prathmesh.nearby_shopping_assistant_v1.data.local

import org.prathmesh.nearby_shopping_assistant_v1.domain.model.Store

expect class LocalStorageRepository() {
    fun saveSearchQuery(query: String)
    fun getSearchQuery(): String
    fun saveStores(stores: List<Store>)
    fun getStores(): List<Store>
}
