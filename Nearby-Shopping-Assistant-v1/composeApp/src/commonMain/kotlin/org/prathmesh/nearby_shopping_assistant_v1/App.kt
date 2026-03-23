
package org.prathmesh.nearby_shopping_assistant_v1


// import androidx.compose.runtime.Composable // instead we used the runtime* so that everything is included
import androidx.compose.runtime.*
import androidx.compose.material3.Text
import androidx.compose.material3.MaterialTheme

import org.prathmesh.nearby_shopping_assistant_v1.ui.AuthScreen
import org.prathmesh.nearby_shopping_assistant_v1.ui.HomeScreen

import org.prathmesh.nearby_shopping_assistant_v1.presentation.viewmodel.HomeViewModel
import org.prathmesh.nearby_shopping_assistant_v1.data.remote.RemoteConfigRepository

// Entry point for our ui
// isLoggedIn is a statevariable with deefault value =  false


// this basicallly controls which ui to show
// defined the inputs for our app
@Composable
fun App(

    isLoggedIn: Boolean,
    userName: String?,
    onGoogleSignIn: () -> Unit,
    onSignOut: () -> Unit,
    onBypassLogin: () -> Unit,
    homeViewModel: HomeViewModel,
    currentLocation: Pair<Double, Double>

) = MaterialTheme {
    if (!isLoggedIn) {
        AuthScreen(onSignInSuccess = onGoogleSignIn, onBypassLogin = onBypassLogin)
    } else {
        HomeScreen(

            userName = userName ?: "User",
            viewModel = homeViewModel,
            onSignOut = onSignOut,
            onStoreClick = { /* TODO */ },
            userLat = currentLocation.first,
            userLng = currentLocation.second
   
)
        
    }
}

// {
//     var isLoggedIn by remember { mutableStateOf(false) } 

//     if (!isLoggedIn) {
//         AuthScreen(onSignInSuccess = { isLoggedIn = true })
//     } else {
//         // TODO: Navigate to HomeScreen
//         Text("Logged In!") // Placeholder
//     }
// }





// Default code 
// import androidx.compose.animation.AnimatedVisibility
// import androidx.compose.foundation.Image
// import androidx.compose.foundation.background
// import androidx.compose.foundation.layout.Column
// import androidx.compose.foundation.layout.fillMaxSize
// import androidx.compose.foundation.layout.fillMaxWidth
// import androidx.compose.foundation.layout.safeContentPadding
// import androidx.compose.material3.Button
// import androidx.compose.material3.MaterialTheme
// import androidx.compose.material3.Text
// import androidx.compose.runtime.*
// import androidx.compose.ui.Alignment
// import androidx.compose.ui.Modifier
// import androidx.compose.ui.tooling.preview.Preview
// import org.jetbrains.compose.resources.painterResource

// import nearby_shopping_assistant_v1.composeapp.generated.resources.Res
// import nearby_shopping_assistant_v1.composeapp.generated.resources.compose_multiplatform

// @Composable
// @Preview
// fun App() {
//     MaterialTheme {
//         var showContent by remember { mutableStateOf(false) }
//         Column(
//             modifier = Modifier
//                 .background(MaterialTheme.colorScheme.primaryContainer)
//                 .safeContentPadding()
//                 .fillMaxSize(),
//             horizontalAlignment = Alignment.CenterHorizontally,
//         ) {
//             Button(onClick = { showContent = !showContent }) {
//                 Text("Click me!")
//             }
//             AnimatedVisibility(showContent) {
//                 val greeting = remember { Greeting().greet() }
//                 Column(
//                     modifier = Modifier.fillMaxWidth(),
//                     horizontalAlignment = Alignment.CenterHorizontally,
//                 ) {
//                     Image(painterResource(Res.drawable.compose_multiplatform), null)
//                     Text("Compose: $greeting")
//                 }
//             }
//         }
//     }
// }