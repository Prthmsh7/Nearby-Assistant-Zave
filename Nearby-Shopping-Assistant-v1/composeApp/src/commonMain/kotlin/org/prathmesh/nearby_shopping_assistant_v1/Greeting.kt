package org.prathmesh.nearby_shopping_assistant_v1

class Greeting {
    private val platform = getPlatform()

    fun greet(): String {
        return "Hello, ${platform.name}!"
    }
}