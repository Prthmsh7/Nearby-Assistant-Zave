package org.prathmesh.nearby_shopping_assistant_v1.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp



// hthis function is used to render ui
// this is a reuzable screen component


// onSignInSuccess is a callback used to notify the app when the login is successful
@Composable
fun AuthScreen(onSignInSuccess: () -> Unit, onBypassLogin: () -> Unit) {
    // stacks ui elements vertically
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) { 
        Text("Nearby Shop - Prathmesh", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(32.dp))
        Button(onClick = onSignInSuccess) {
            Text("Sign In with Google")
        }
        Spacer(modifier = Modifier.height(16.dp))
        TextButton(onClick = onBypassLogin) {
            Text("Bypass Login (Dev Only)")
        }
     }
}


// We define what our homescreen looks like when logged in
// here the string cannot be null, also the onSignOut is a callback that gets triggered when user logs out
@Composable
fun HomeScreen(userName: String, onSignOut: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Welcome, $userName", style = androidx.compose.material3.MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = onSignOut) {
            Text("Sign out")
        }
    }
}