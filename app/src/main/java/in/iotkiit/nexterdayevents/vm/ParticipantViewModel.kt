package `in`.iotkiit.nexterdayevents.vm

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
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

    private val _getProfileState =
        MutableStateFlow<UiState<CustomResponse<Participant>>>(UiState.Idle)
    val getProfileState = _getProfileState.asStateFlow()

    var name by mutableStateOf("")
        private set
    var branch by mutableStateOf("")
        private set
    var phoneNumber by mutableStateOf("")
        private set
    var whatsappNumber by mutableStateOf("")
        private set
    var studyYear by mutableStateOf("")
        private set

    fun updateName(value: String) {
        name = value
    }

    fun updateBranch(value: String) {
        branch = value
    }

    fun updatePhoneNumber(value: String) {
        phoneNumber = value
    }

    fun updateWhatsappNumber(value: String) {
        whatsappNumber = value
    }

    fun updateStudyYear(value: String) {
        studyYear = value
    }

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

    private val _updateProfileState =
        MutableStateFlow<UiState<CustomResponse<Unit>>>(UiState.Idle)
    val updateProfileState = _updateProfileState.asStateFlow()

    fun submitProfile() {
        val participantDetailRequest = ParticipantDetailRequest(
            name = name,
            branch = branch,
            phoneNumber = phoneNumber,
            whatsappNumber = whatsappNumber,
            studyYear = studyYear.toIntOrNull() ?: 1
        )

        _updateProfileState.value = UiState.Loading
        viewModelScope.launch {
            try {
                participantRepo.updateProfile(
                    authRepo.getIdToken(),
                    participantDetailRequest
                ).collect { response ->
                    _updateProfileState.value = response
                    Log.d("Update Profile", "$response")
                }
            } catch (e: Exception) {
                _updateProfileState.value = UiState.Failed(e.message ?: "Unable to Update Profile")
            }
        }
    }
}