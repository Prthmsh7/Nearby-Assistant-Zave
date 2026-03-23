package org.prathmesh.nearby_shopping_assistant_v1.utils

import platform.Foundation.NSURL
import platform.UIKit.UIApplication

actual fun openMap(lat: Double, lng: Double, label: String) {
    val url = NSURL(string = "maps://?q=$lat,$lng")
    UIApplication.sharedApplication.openURL(url)
}
