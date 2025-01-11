package `in`.iotkiit.nexterdayevents.view.screens

import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.auth.ktx.auth
import `in`.iotkiit.nexterdayevents.view.components.login.rememberFirebaseAuthLauncher
import `in`.iotkiit.nexterdayevents.BuildConfig
import `in`.iotkiit.nexterdayevents.view.components.login.GoogleOneTapButton

@Composable
fun LoginScreen(onLoginSuccess: () -> Unit) {
    // Track the current user
    var user by remember { mutableStateOf(Firebase.auth.currentUser) }
    val context = LocalContext.current
    val token = BuildConfig.FIREBASE_TOKEN

    // Initialize the Firebase Auth launcher
    val launcher = rememberFirebaseAuthLauncher(onAuthComplete = {result ->
        user = result.user
        val userCurr = FirebaseAuth.getInstance().currentUser
        if (userCurr != null) {
            userCurr.getIdToken(true)
                .addOnSuccessListener { user ->
                    val idToken = user.token
                    if (idToken != null) {
                        Log.d("Google Auth", "Token: $idToken")
                        onLoginSuccess()
                    } else {
                        Toast.makeText(context, "Login Failed!", Toast.LENGTH_LONG).show()
                    }
                }
                .addOnFailureListener { exception ->
                    // Handle any errors in getting the ID token
                    Toast.makeText(context, "Login Failed!", Toast.LENGTH_LONG).show()
                }
        }

    }, onAuthError = {
        user = null
        Toast.makeText(context, "Login Failed!", Toast.LENGTH_LONG).show()
    })



    Column(modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center) {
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

}
