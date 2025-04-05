package `in`.iotkiit.nexterdayevents.vm

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import `in`.iotkiit.nexterdayevents.data.model.CustomResponse
import `in`.iotkiit.nexterdayevents.data.repo.AuthRepo
import `in`.iotkiit.nexterdayevents.state.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val authRepo: AuthRepo
) : ViewModel() {

    private val _verifyTokenState: MutableStateFlow<UiState<CustomResponse<Unit>>> =
        MutableStateFlow(UiState.Idle)
    val verifyTokenState = _verifyTokenState.asStateFlow()

    fun resetState() {
        _verifyTokenState.value = UiState.Idle
    }

    fun verifyToken(accessToken: String, fcmToken: String) {
        _verifyTokenState.value = UiState.Loading
        viewModelScope.launch {
            try {
                authRepo.verifyToken("Bearer $accessToken", fcmToken).collect { response ->
                    _verifyTokenState.value = response
                    if (response is UiState.Success) {
                        Log.d("LoginViewModel","FCMToken $fcmToken")
                        Log.d("LoginViewModel", "Token verified successfully: ${response.data}")
                    }
                }
            } catch (e: Exception) {
                Log.e("LoginViewModel", "Token verification failed: ${e.message}")
                _verifyTokenState.value = UiState.Failed(e.message ?: "Unknown error occurred")
            }

        }
    }

}