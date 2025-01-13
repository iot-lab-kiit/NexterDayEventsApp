package `in`.iotkiit.nexterdayevents.view.screens

import android.R.attr.data
import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.ktx.auth
import com.google.firebase.ktx.Firebase
import `in`.iotkiit.nexterdayevents.BuildConfig
import `in`.iotkiit.nexterdayevents.state.UiState
import `in`.iotkiit.nexterdayevents.view.components.login.GoogleOneTapButton
import `in`.iotkiit.nexterdayevents.view.components.login.rememberFirebaseAuthLauncher
import `in`.iotkiit.nexterdayevents.vm.LoginViewModel

@Composable
fun LoginScreen(
    onLoginSuccess: () -> Unit,
    loginViewModel: LoginViewModel
) {
    var user by remember { mutableStateOf(Firebase.auth.currentUser) }
    val context = LocalContext.current
    val token = BuildConfig.FIREBASE_TOKEN
    val verifyTokenState = loginViewModel.verifyTokenState.collectAsState().value
    var navigated by remember { mutableStateOf(false) }

    val launcher = rememberFirebaseAuthLauncher(onAuthComplete = { result ->
        user = result.user
        val userCurr = FirebaseAuth.getInstance().currentUser
        if (userCurr != null) {
            userCurr.getIdToken(true)
                .addOnSuccessListener { tokenResult ->
                    val idToken = tokenResult.token
                    if (idToken != null) {
                        Log.d("Google Auth", "Token: $idToken")
                        loginViewModel.verifyToken(idToken)
                    } else {
                        Toast.makeText(context, "Login Failed!", Toast.LENGTH_LONG).show()
                    }
                }
                .addOnFailureListener {
                    Toast.makeText(context, "Failed to fetch ID token!", Toast.LENGTH_LONG).show()
                }
        }
    }, onAuthError = {
        user = null
        Toast.makeText(context, "Login Failed!", Toast.LENGTH_LONG).show()
    })

    when (verifyTokenState) {
        is UiState.Loading -> {
            Toast.makeText(context, "Verifying...", Toast.LENGTH_SHORT).show()
        }
        is UiState.Success -> {
            LaunchedEffect(verifyTokenState) {
                if (!navigated) {
                    navigated = true // Mark navigation as done
                    onLoginSuccess()
                    Toast.makeText(context, "Login successful!", Toast.LENGTH_SHORT).show()
                }
            }

        }
        is UiState.Failed -> {
            val errorMessage = (verifyTokenState as UiState.Failed).message
            Toast.makeText(context, "Error: $errorMessage", Toast.LENGTH_LONG).show()
        }
        else -> Unit
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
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
