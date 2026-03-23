// package declaration
package org.prathmesh.nearby_shopping_assistant_v1

// to manage and access app level resources
// FirebaseApp is Coree Firebase class responsible for init firebase
import android.content.Context
import com.google.firebase.FirebaseApp


// this object is singleton, ie, only one instance exists in the entire application
// This is done once globally so there are no other duplicated left
object FirebaseInitializer {
    fun initialize(context: Context) {
        FirebaseApp.initializeApp(context)
    }
}