package `in`.iotkiit.nexterdayevents.vm

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import `in`.iotkiit.nexterdayevents.data.model.CustomResponse
import `in`.iotkiit.nexterdayevents.data.model.ParticipantDetailRequest
import `in`.iotkiit.nexterdayevents.data.repo.AuthRepo
import `in`.iotkiit.nexterdayevents.state.UiState
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class JoinTeamViewModel @Inject constructor(
    private var joinTeamRepo : JoinTeamRepo,
    private val authRepo: AuthRepo
) : ViewModel() {

    // List of participants (email IDs)
    //var participantDetail by mutableStateOf(JoinTeam(emptyList()))
    var participantDetail by mutableStateOf(JoinTeam())
        private set

//    private val _updateProfileState =
//        MutableStateFlow<UiState<CustomResponse<Unit>>>(UiState.Idle)
//    val updateProfileState = _updateProfileState.asStateFlow()

    // IF AUTH NOT REQUIRED
//    fun addParticipant(emailId: String) {
//        if (emailId.isNotBlank() && emailId !in participantDetail.emailIds) {
//            participantDetail = participantDetail.copy(emailIds = participantDetail.emailIds + emailId)
//        }
//    }

    // IF AUTH IS REQUIRED
    fun addParticipant(emailId: String) {
        viewModelScope.launch {
            try {
                val idToken = authRepo.getIdToken() // Get authentication token
                if (idToken == "No Token Found") {
                    Log.e("JoinTeamViewModel", "User not authenticated")
                    return@launch
                }

                if (emailId.isNotBlank() && emailId !in participantDetail.getEmailIds()) {
                    participantDetail.addEmail(emailId)
                }
            } catch (e: Exception) {
                Log.e("JoinTeamViewModel", "Error getting token: ${e.message}")
            }
        }
    }


//    fun removeParticipant(emailId: String) {
//        participantDetail = participantDetail.copy(emailIds = participantDetail.emailIds - emailId)
//    }

//    fun updateAllParticipants() {
//        _updateProfileState.value = UiState.Loading
//        viewModelScope.launch {
//            try {
//                JoinTeamRepo.updateProfile(authRepo.getIdToken(), participantDetail).collect { response ->
//                    _updateProfileState.value = response
//                    Log.d("Update Profile", "Updated participants: $response")
//                }
//            } catch (e: Exception) {
//                _updateProfileState.value = UiState.Failed(e.message ?: "Unable to Update Participants")
//            }
//        }
//    }

//    private val _getProfileState =
//        MutableStateFlow<UiState<CustomResponse<ParticipantDetailRequest>>>(UiState.Idle)
//    val getProfileState = _getProfileState.asStateFlow()

//    fun getAllParticipants() {
//        _getProfileState.value = UiState.Loading
//        viewModelScope.launch {
//            try {
//                JoinTeamRepo.getProfile(authRepo.getIdToken()).collect { response ->
//                    response.data?.let { participant ->
//                        participantDetail = participant
//                        _getProfileState.value = UiState.Success(CustomResponse(//))
//                    }
//                }
//            } catch (e: Exception) {
//                _getProfileState.value = UiState.Failed(e.message ?: "Unable to get Participants")
//            }
//        }
//    }
}

//// JoinTeam as a normal class with mutable email list
//class JoinTeam @Inject constructor(
//    //private val joinTeamApi: JoinTeamApi
//) {
//    private val emailIds: MutableList<String> = mutableListOf()
//
//    fun getEmailIds(): List<String> = emailIds
//
//    fun addEmail(email: String) {
//        emailIds.add(email)
//    }
//}
//
//interface JoinTeamApi {
//
//}
//
////data class JoinTeam(
////    val emailIds: List<String>
////)
//
//interface JoinTeamRepo {
//    fun updateProfile(idToken: String, request: ParticipantDetailRequest): Flow<UiState<CustomResponse<Unit>>>
//    fun getProfile(idToken: String): Flow<UiState<CustomResponse<ParticipantDetailRequest>>>
//}

