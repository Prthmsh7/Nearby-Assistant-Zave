package org.prathmesh.nearby_shopping_assistant_v1.data.local

import org.prathmesh.nearby_shopping_assistant_v1.domain.model.Store

actual class LocalStorageRepository actual constructor() {
    actual fun saveSearchQuery(query: String) { }
    actual fun getSearchQuery(): String = ""
    actual fun saveStores(stores: List<Store>) { }
    actual fun getStores(): List<Store> = emptyList()
}
