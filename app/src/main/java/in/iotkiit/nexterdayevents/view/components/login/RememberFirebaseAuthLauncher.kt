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
import com.google.firebase.auth.AuthResult
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await

@Composable
fun rememberFirebaseAuthLauncher(
    onAuthComplete: (AuthResult) -> Unit,
    onAuthError: (Exception) -> Unit
): ManagedActivityResultLauncher<Intent, androidx.activity.result.ActivityResult> {

    val scope = rememberCoroutineScope()
    return rememberLauncherForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        val task = GoogleSignIn.getSignedInAccountFromIntent(result.data)
        try {
            val account = task.getResult(ApiException::class.java)
                ?: throw ApiException(Status.RESULT_INTERNAL_ERROR)

            val idToken = account.idToken ?: throw ApiException(Status.RESULT_INTERNAL_ERROR)
            val credential = GoogleAuthProvider.getCredential(idToken, null)

            scope.launch {
                try {
                    val authResult = FirebaseAuth.getInstance().signInWithCredential(credential).await()
                    Log.d("Firebase Auth", "Sign-in successful: $authResult")
                    onAuthComplete(authResult)
                } catch (e: Exception) {
                    Log.e("Firebase Auth", "Error during Firebase sign-in", e)
                    onAuthError(e) // Pass actual exception
                }
            }
        } catch (e: ApiException) {
            Log.e("Google Sign-In", "Error during Google Sign-In", e)
            onAuthError(e) // Pass Google sign-in error
        }
    }
}
