package `in`.iotkiit.nexterdayevents.data.repo

import android.util.Log
import com.google.firebase.auth.FirebaseAuth
import `in`.iotkiit.nexterdayevents.data.model.CustomResponse
import `in`.iotkiit.nexterdayevents.data.remote.AuthApi
import `in`.iotkiit.nexterdayevents.state.UiState
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

class AuthRepo @Inject constructor(
    private val authApi: AuthApi,
    private val auth: FirebaseAuth
) {

    suspend fun verifyToken(
        accessToken: String,
        fcmToken: String
    ): Flow<UiState<CustomResponse<Unit>>> {
        return flow {
            try {
                emit(UiState.Loading)

                val response = authApi.verifyToken(accessToken,fcmToken)

                if (response.success) {
                    emit(UiState.Success(response))
                    Log.d("AuthRepo", "Token verified successfully: ${response.data}")
                } else {
                    emit(UiState.Failed(response.message ?: "KIIT Email Not Found!"))
                }
            } catch (e: Exception) {
                emit(UiState.Failed(e.message ?: "An unexpected error occurred"))
            }
        }
    }

    suspend fun getIdToken(): String {
        return try {
            val currentUser = auth.currentUser
            if (currentUser != null) {
                // Force token refresh to get a valid token
                val idTokenResult = currentUser.getIdToken(true).await()
                val token = idTokenResult.token ?: throw Exception("Token is null")
                Log.d("AuthRepo", "New token: $token")
                "Bearer $token"
            } else {
                throw Exception("User not authenticated")
            }
        } catch (e: Exception) {
            Log.e("AuthRepo", "Error getting token: ${e.message}")
            throw e
        }
    }

}
