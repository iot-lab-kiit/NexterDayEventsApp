package `in`.iotkiit.nexterdayevents.view.components.login

import android.content.Intent
import android.util.Log
import androidx.activity.compose.ManagedActivityResultLauncher
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.common.api.ApiException
import com.google.android.gms.common.api.Status
import com.google.firebase.Firebase
import com.google.firebase.auth.AuthResult
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider
import com.google.firebase.auth.auth
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await

@Composable
fun rememberFirebaseAuthLauncher(
    onAuthComplete: (AuthResult) -> Unit,
    onAuthError: (ApiException) -> Unit
): ManagedActivityResultLauncher<Intent, androidx.activity.result.ActivityResult> {

    val scope = rememberCoroutineScope()
    return rememberLauncherForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        val task = GoogleSignIn.getSignedInAccountFromIntent(result.data)
        try {
            val account = task.getResult(ApiException::class.java) !!
            Log.d("Google Auth","Account : $account")
            val credential = GoogleAuthProvider.getCredential(account.idToken!!, null)
            Log.d("Firebase", "Project ID: ${Firebase.auth.app.options.projectId}")
            Log.d("Firebase", "App ID: ${Firebase.auth.app.options.applicationId}")
            Log.d("Firebase", "Google ID: ${account.id}")
            Log.d("Firebase", "Email: ${account.email}")
            Log.d("Firebase", "Has ID Token: ${account.idToken != null}")

            scope.launch {
                try {
                    val authResult = Firebase.auth.signInWithCredential(credential).await()
                    Log.d("Firebase", "Firebase Sign-In SUCCESS")
                    onAuthComplete(authResult)
                } catch (e: Exception) {
                    Log.e("Firebase", "Firebase Sign-In FAILED", e)
                }
            }
        }catch (e: ApiException) {
            Log.d("Google Auth", e.toString())
            onAuthError(e)
        }
    }
}
