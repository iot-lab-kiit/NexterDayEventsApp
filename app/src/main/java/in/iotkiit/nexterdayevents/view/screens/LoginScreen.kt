package `in`.iotkiit.nexterdayevents.view.screens

import android.util.Log
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.firebase.auth.ktx.auth
import com.google.firebase.ktx.Firebase
import `in`.iotkiit.nexterdayevents.view.components.login.rememberFirebaseAuthLauncher
import `in`.iotkiit.nexterdayevents.BuildConfig
import `in`.iotkiit.nexterdayevents.view.components.login.GoogleOneTapButton

@Composable
fun LoginScreen(onLoginSuccess: () -> Unit) {
    // Track the current user
    var user by remember { mutableStateOf(Firebase.auth.currentUser) }

    // Initialize the Firebase Auth launcher
    val launcher = rememberFirebaseAuthLauncher(
        onAuthComplete = { result ->
            user = result.user
            if (user != null) {
                user?.getIdToken(true)?.addOnSuccessListener { tokenResult ->
                    Log.d("Google Auth", "Token: ${tokenResult.token}") // Access token here
                    onLoginSuccess()
                }?.addOnFailureListener { exception ->
                    Log.e("LoginScreen", "Error getting ID token: ${exception.message}")
                }
            }
        },
        onAuthError = { error ->
            Log.e("LoginScreen", "Authentication error: ${error.message}")
            user = null
        }
    )

    val token = BuildConfig.FIREBASE_TOKEN
    val context = LocalContext.current

    // Google One-Tap Login Button
    GoogleOneTapButton {
        val gso = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
            .requestIdToken(token)
            .requestEmail()
            .build()

        val googleSignInClient = GoogleSignIn.getClient(context, gso)

        // Ensure complete logout before logging in
        googleSignInClient.signOut().addOnCompleteListener {
            googleSignInClient.revokeAccess().addOnCompleteListener {
                Log.d("LoginScreen", "Signed out and access revoked.")
                launcher.launch(googleSignInClient.signInIntent)
            }
        }
    }
}
