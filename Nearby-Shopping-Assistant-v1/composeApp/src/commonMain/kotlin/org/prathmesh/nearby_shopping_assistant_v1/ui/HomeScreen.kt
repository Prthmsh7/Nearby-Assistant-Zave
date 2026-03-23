package org.prathmesh.nearby_shopping_assistant_v1.ui

import androidx.compose.foundation.layout.* // helps in layouts and vertical stacking
import androidx.compose.foundation.lazy.LazyColumn // helps in creating scrollable lists
import androidx.compose.foundation.lazy.items // helps in displaying a list of objects


import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.prathmesh.nearby_shopping_assistant_v1.presentation.viewmodel.HomeViewModel
import org.prathmesh.nearby_shopping_assistant_v1.utils.openMap

// this draws the actull list of stores on the device
@Composable
fun HomeScreen(
    userName: String,
    viewModel: HomeViewModel,
    onSignOut: () -> Unit,
    onStoreClick: (String) -> Unit,
    userLat: Double,
    userLng: Double
) {
    val bannerMessage by viewModel.bannerMessage.collectAsState()
    val featuredCategory by viewModel.featuredCategory.collectAsState()
    val searchResults by viewModel.searchResults.collectAsState()
    val searchQuery by viewModel.searchQuery.collectAsState()

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Welcome, $userName", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(8.dp))
        Text(bannerMessage, style = MaterialTheme.typography.bodyMedium)
        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = searchQuery,
            onValueChange = { viewModel.updateSearchQuery(it) },
            label = { Text("Search for $featuredCategory or any product") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(8.dp))
//        Button(onClick = {  onClick = {
//        viewModel.searchStores(
//            query = searchQuery,
//            userLat = 12.933,
//            userLng = 77.616
//        )
//    }}) {
//            Text("Search Nearby Stores")
//        }
        Button(
            onClick = { viewModel.searchStores(searchQuery, userLat, userLng) },
            modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)
        ) {
            Text("Search Nearby Stores")
        }
        
        Spacer(modifier = Modifier.height(16.dp))

        if (searchResults.isEmpty()) {
            // showing this text if we cant find anyting near them
            Text(
                text = if (searchQuery.isNotBlank()) "No results found for '$searchQuery'. Try widening your search or radius." else "Search for stores nearby to see results.",
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.padding(16.dp)
            )
        } else {
            LazyColumn {
                items(searchResults) { store ->
                    Card(modifier = Modifier.fillMaxWidth().padding(8.dp)) {
                        Row(modifier = Modifier.padding(16.dp), verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
                            store.iconUrl?.let { url ->
                                NetworkImage(url = url, modifier = Modifier.size(48.dp).padding(end = 8.dp))
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(store.name, style = MaterialTheme.typography.bodyLarge)
                                Text("${store.distance} km away", style = MaterialTheme.typography.bodySmall)
                            }
                            Button(onClick = { openMap(store.lat, store.lng, store.name) }) {
                                Text("Map")
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.weight(1f))
        Button(onClick = onSignOut) { Text("Sign Out") }
    }
}