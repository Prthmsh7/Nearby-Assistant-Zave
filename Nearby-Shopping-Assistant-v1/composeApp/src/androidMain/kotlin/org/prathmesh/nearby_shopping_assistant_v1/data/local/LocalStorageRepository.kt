package org.prathmesh.nearby_shopping_assistant_v1.data.local

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import org.prathmesh.nearby_shopping_assistant_v1.AppContextProvider
import org.prathmesh.nearby_shopping_assistant_v1.domain.model.Store

actual class LocalStorageRepository actual constructor() {
    private val prefs = AppContextProvider.context.getSharedPreferences("NearbyShopping", Context.MODE_PRIVATE)
    private val gson = Gson()

    actual fun saveSearchQuery(query: String) {
        prefs.edit().putString("last_query", query).apply()
    }

    actual fun getSearchQuery(): String {
        return prefs.getString("last_query", "") ?: ""
    }

    actual fun saveStores(stores: List<Store>) {
        val json = gson.toJson(stores)
        prefs.edit().putString("saved_stores", json).apply()
    }

    actual fun getStores(): List<Store> {
        val json = prefs.getString("saved_stores", null) ?: return emptyList()
        val type = object : TypeToken<List<Store>>() {}.type
        return gson.fromJson(json, type) ?: emptyList()
    }
}
