package `in`.iotkiit.nexterdayevents.view.screens

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.provider.Settings
import android.util.Log
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineBreak
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.LottieConstants
import com.airbnb.lottie.compose.rememberLottieComposition
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.ktx.auth
import com.google.firebase.ktx.Firebase
import com.google.firebase.messaging.FirebaseMessaging
import `in`.iotkiit.nexterdayevents.BuildConfig
import `in`.iotkiit.nexterdayevents.R
import `in`.iotkiit.nexterdayevents.state.UiState
import `in`.iotkiit.nexterdayevents.ui.theme.White
import `in`.iotkiit.nexterdayevents.ui.theme.metropolisFamily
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


    //Notification permission for individual device
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
        val notificationPermissionLauncher = rememberLauncherForActivityResult(
            contract = ActivityResultContracts.RequestPermission(),
            onResult = { isGranted ->
                if (!isGranted) {
                    Toast.makeText(
                        context,
                        "Please enable notification permissions to receive updates.",
                        Toast.LENGTH_LONG
                    ).show()
                    val intent = Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
                        data = Uri.fromParts("package", context.packageName, null)
                    }
                    context.startActivity(intent)
                }
            }
        )

        LaunchedEffect(Unit) {
            val permissionCheck = ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.POST_NOTIFICATIONS
            )
            if (permissionCheck != PackageManager.PERMISSION_GRANTED) {
                notificationPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
            }
        }
    }

    val googleLoading by rememberLottieComposition(LottieCompositionSpec.RawRes(R.raw.google_loading))

    val launcher = rememberFirebaseAuthLauncher(onAuthComplete = { result ->
        user = result.user
        val userCurr = FirebaseAuth.getInstance().currentUser
        if (userCurr != null) {
            userCurr.getIdToken(true)
                .addOnSuccessListener { tokenResult ->
                    val idToken = tokenResult.token
                    if (idToken != null) {
                        Log.d("Google Auth", "Token: $idToken")

                        // 🔹 Fetch FCM Token
                        FirebaseMessaging.getInstance().token
                            .addOnCompleteListener { task ->
                                if (task.isSuccessful) {
                                    val fcmToken = task.result
                                    Log.d("FCM", "FCM Token: $fcmToken")

                                    // ✅ both fcm and id token sent to backend
                                    loginViewModel.verifyToken(idToken, fcmToken)
                                } else {
                                    Log.e("FCM", "Fetching FCM token failed", task.exception)
                                }
                            }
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
            Unit
        }

        is UiState.Success -> {
            LaunchedEffect(verifyTokenState) {
                if (!navigated) {
                    navigated = true
                    onLoginSuccess()
                    loginViewModel.resetState()
                }
            }
        }

        is UiState.Failed -> {
            Firebase.auth.signOut()
            Toast.makeText(context, "Login Failed!", Toast.LENGTH_LONG).show()
        }

        else -> Unit
    }

    val composition by rememberLottieComposition(
        LottieCompositionSpec.RawRes(R.raw.loginlottie),
    )

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.surfaceContainerLowest
    ) {
        Column(
            modifier = Modifier.fillMaxSize().safeContentPadding(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.SpaceEvenly,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    modifier = Modifier.padding(1.dp),
                    text = "Welcome to NexterDay",
                    color = White,
                    textAlign = TextAlign.Center,
                    fontSize = 36.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = metropolisFamily,
                    lineHeight = 36.sp,
                )
                LottieAnimation(
                    modifier = Modifier.size(360.dp),
                    composition = composition,
                    iterations = LottieConstants.IterateForever,
                    isPlaying = true,
                    reverseOnRepeat = false
                )
                GoogleOneTapButton {
                    val gso = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
                        .requestIdToken(token)
                        .requestEmail()
                        .build()

                    val googleSignInClient = GoogleSignIn.getClient(context, gso)

                    googleSignInClient.signOut().addOnCompleteListener {
                        googleSignInClient.revokeAccess().addOnCompleteListener {
                            Log.d("LoginScreen", "Signed out and access revoked.")
                            launcher.launch(googleSignInClient.signInIntent)
                        }
                    }
                }

                if (verifyTokenState is UiState.Loading) {
                    LottieAnimation(
                        modifier = Modifier.size(120.dp),
                        composition = googleLoading,
                        iterations = LottieConstants.IterateForever,
                        contentScale = ContentScale.Fit
                    )
                }
            }
        }
    }
}
