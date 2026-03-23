package org.prathmesh.nearby_shopping_assistant_v1

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform