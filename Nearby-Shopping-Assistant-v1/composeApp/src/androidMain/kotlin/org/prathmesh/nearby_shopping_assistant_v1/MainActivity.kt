package org.prathmesh.nearby_shopping_assistant_v1

import android.content.Intent // used to launch other screens like google sign in
import android.os.Bundle // for passing data
import androidx.activity.ComponentActivity
import android.widget.Toast // For displaying errors to the user
import androidx.activity.compose.setContent //  entry point for Jetpack Compose UI

// not using it anymore
// import com.google.android.libraries.places.api.Places // for places

import androidx.activity.result.contract.ActivityResultContracts // Handles results from external activities like google's signin
import androidx.compose.runtime.* // state management

import org.prathmesh.nearby_shopping_assistant_v1.AppContextProvider
// import com.google.android.gms.auth.api.signin.GoogleSignIn
// import com.google.android.gms.auth.api.signin.GoogleSignInClient
// import com.google.android.gms.auth.api.signin.GoogleSignInOptions

// All the above imports can be easily replaced by one single import
// import com.google.android.gms.auth.api.signin.*
import com.google.android.gms.auth.api.signin.GoogleSignInClient
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInOptions

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider

import com.google.android.gms.common.api.ApiException // Catching errors in google sign in

import org.prathmesh.nearby_shopping_assistant_v1.presentation.viewmodel.HomeViewModel
import org.prathmesh.nearby_shopping_assistant_v1.data.remote.RemoteConfigRepository
import org.prathmesh.nearby_shopping_assistant_v1.data.remote.PlacesRepository


// basically the entry point, the first screeen that opens
class MainActivity : ComponentActivity() {

    private lateinit var googleSignInClient: GoogleSignInClient
    private val auth: FirebaseAuth by lazy { FirebaseAuth.getInstance() }

    private val signInLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == RESULT_OK) {
            val task = GoogleSignIn.getSignedInAccountFromIntent(result.data)
            try {
                val account = task.getResult(ApiException::class.java)
                val idToken = account?.idToken
                if (!idToken.isNullOrEmpty()) {
                    val credential = GoogleAuthProvider.getCredential(idToken, null)
                    auth.signInWithCredential(credential)
                        .addOnCompleteListener(this) { taskAuth ->
                            if (taskAuth.isSuccessful) {
                                // success: update UI state through Compose variable logic
                                println("LOGIN SUCCESS") // To check whether the login was successful or not
                                onSignInSuccess()
                            } else {
                                println("LOGIN FAILED: ${taskAuth.exception?.message}") // For checking if the login failed 
                                Toast.makeText(this@MainActivity, "Login Failed: ${taskAuth.exception?.message}", Toast.LENGTH_LONG).show()
                            }
                        }
                } else {
                    Toast.makeText(this@MainActivity, "Google Sign-In Failed: ID Token is empty. Check Web Client ID.", Toast.LENGTH_LONG).show()
                }
            } catch (e: ApiException) {
                e.printStackTrace()
                Toast.makeText(this@MainActivity, "Google API Error: ${e.statusCode}. Check SHA-1 in Firebase Console.", Toast.LENGTH_LONG).show()
            }
        } else {
            Toast.makeText(this@MainActivity, "Sign-In Cancelled or Failed (Result Code: ${result.resultCode})", Toast.LENGTH_SHORT).show()
        }
    }
    private var isLoggedIn by mutableStateOf(false)
    private var userName by mutableStateOf<String?>(null)
    private var currentLocation by mutableStateOf(19.0760 to 72.8777)
    private lateinit var homeViewModel: HomeViewModel

    private val locationPermissionRequest = registerForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) { permissions ->
        if (permissions.getOrDefault(android.Manifest.permission.ACCESS_FINE_LOCATION, false) ||
            permissions.getOrDefault(android.Manifest.permission.ACCESS_COARSE_LOCATION, false)) {
            fetchRealLocation()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        FirebaseInitializer.initialize(this)

        locationPermissionRequest.launch(arrayOf(
            android.Manifest.permission.ACCESS_FINE_LOCATION,
            android.Manifest.permission.ACCESS_COARSE_LOCATION
        ))

        AppContextProvider.context = applicationContext

        // Initialize repos and ViewModel
        val placesRepo = PlacesRepository(this)
        val remoteConfigRepo = RemoteConfigRepository()
        homeViewModel = HomeViewModel(remoteConfigRepo, placesRepo)

        // no more useful as we moved to GeoAppify
        // google maps api config

        val gso = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
            .requestIdToken(getString(R.string.default_web_client_id))
            .requestEmail()
            .build()

        googleSignInClient = GoogleSignIn.getClient(this, gso)

        if (auth.currentUser != null) {
            isLoggedIn = true
            userName = auth.currentUser?.displayName
        }

        setContent {
            App(
                isLoggedIn = isLoggedIn,
                userName = userName,
                onGoogleSignIn = { startGoogleSignIn() },
                onSignOut = { performSignOut() },
                onBypassLogin = { bypassLogin() },
                homeViewModel = homeViewModel,
                currentLocation = currentLocation
            )
        }
    }

        private fun startGoogleSignIn() {
            // println("Sign-in button clicked") // for testing purposes
            signInLauncher.launch(googleSignInClient.signInIntent)
        }

        private fun onSignInSuccess() {
            println("onSignInSuccess CALLED")

            isLoggedIn = true
            userName = auth.currentUser?.displayName

            println("STATE UPDATED: $isLoggedIn")
        }

        private fun bypassLogin() {
            isLoggedIn = true
            userName = "Dev User"
            Toast.makeText(this@MainActivity, "Bypassed Login!", Toast.LENGTH_SHORT).show()
        }
        private fun performSignOut() {
            auth.signOut()
            googleSignInClient.signOut().addOnCompleteListener {
                isLoggedIn = false
                userName = null
            }
        }

        private fun fetchRealLocation() {
            val locationManager = getSystemService(android.content.Context.LOCATION_SERVICE) as android.location.LocationManager
            try {
                val location = locationManager.getLastKnownLocation(android.location.LocationManager.NETWORK_PROVIDER)
                    ?: locationManager.getLastKnownLocation(android.location.LocationManager.GPS_PROVIDER)
                location?.let {
                    currentLocation = it.latitude to it.longitude
                }
            } catch (e: SecurityException) {
                e.printStackTrace()
            }
        }
    }




// Default template code

// import android.os.Bundle
// import androidx.activity.ComponentActivity
// import androidx.activity.compose.setContent
// import androidx.activity.enableEdgeToEdge
// import androidx.compose.runtime.Composable
// import androidx.compose.ui.tooling.preview.Preview

// class MainActivity : ComponentActivity() {
//     override fun onCreate(savedInstanceState: Bundle?) {
//         enableEdgeToEdge()
//         super.onCreate(savedInstanceState)

//         setContent {
//             App()
//         }
//     }
// }

// @Preview
// @Composable
// fun AppAndroidPreview() {
//     App()
// }