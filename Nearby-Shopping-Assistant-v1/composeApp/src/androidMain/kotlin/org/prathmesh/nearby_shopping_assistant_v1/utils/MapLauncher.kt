package org.prathmesh.nearby_shopping_assistant_v1.utils

import android.content.Intent
import android.net.Uri
import org.prathmesh.nearby_shopping_assistant_v1.AppContextProvider

actual fun openMap(lat: Double, lng: Double, label: String) {
    val context = AppContextProvider.context
    val uri = Uri.parse("geo:$lat,$lng?q=$lat,$lng(${Uri.encode(label)})")
    val intent = Intent(Intent.ACTION_VIEW, uri)
    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    context.startActivity(intent)
}
