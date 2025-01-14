package `in`.iotkiit.nexterdayevents.vm

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import `in`.iotkiit.nexterdayevents.data.model.CustomResponse
import `in`.iotkiit.nexterdayevents.data.model.Participant
import `in`.iotkiit.nexterdayevents.data.model.ParticipantDetailRequest
import `in`.iotkiit.nexterdayevents.data.repo.AuthRepo
import `in`.iotkiit.nexterdayevents.data.repo.ParticipantRepo
import `in`.iotkiit.nexterdayevents.state.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ParticipantViewModel @Inject constructor(
    private val participantRepo: ParticipantRepo,
    private val authRepo: AuthRepo
) : ViewModel() {

    private val _getProfileState: MutableStateFlow<UiState<CustomResponse<Participant>>> =
        MutableStateFlow(UiState.Idle)
    val getProfileState = _getProfileState.asStateFlow()

    fun getUserProfile() {
        _getProfileState.value = UiState.Loading

        viewModelScope.launch {
            try {
                participantRepo.getProfile(
                    authRepo.getIdToken()
                ).collect { response ->
                    _getProfileState.value = response
                }
            } catch (e: Exception) {
                _getProfileState.value = UiState.Failed(e.message ?: "Unable to get the Profile")
            }
        }
    }

    private val _updateProfileState: MutableStateFlow<UiState<CustomResponse<Participant>>> =
        MutableStateFlow(UiState.Idle)
    val updateProfileState = _updateProfileState.value

    fun updateUserProfile(
        participantDetailRequest: ParticipantDetailRequest
    ) {
        _updateProfileState.value = UiState.Loading
        viewModelScope.launch {
            try {
                participantRepo.updateProfile(
                    authRepo.getIdToken(),
                    participantDetailRequest
                ).collect { response ->
                    Log.d("Update Profile", "$response")
                }
            } catch (e: Exception) {
                _updateProfileState.value = UiState.Failed(e.message ?: "Unable to Update Profile")
            }
        }
    }

}