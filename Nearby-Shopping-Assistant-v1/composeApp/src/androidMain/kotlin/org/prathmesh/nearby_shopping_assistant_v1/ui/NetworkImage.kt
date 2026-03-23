package org.prathmesh.nearby_shopping_assistant_v1.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import coil.compose.AsyncImage

@Composable
actual fun NetworkImage(url: String, modifier: Modifier) {
    AsyncImage(
        model = url,
        contentDescription = "Store Image",
        modifier = modifier
    )
}
