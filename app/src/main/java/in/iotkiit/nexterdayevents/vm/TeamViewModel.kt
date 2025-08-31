package `in`.iotkiit.nexterdayevents.vm

import android.content.Context
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import `in`.iotkiit.nexterdayevents.data.model.CreateTeamBody
import `in`.iotkiit.nexterdayevents.data.model.CustomResponse
import `in`.iotkiit.nexterdayevents.data.model.GetTeamIdResponse
import `in`.iotkiit.nexterdayevents.data.model.GetTeamResponse
import `in`.iotkiit.nexterdayevents.data.model.LeaveTeamBody
import `in`.iotkiit.nexterdayevents.data.repo.AuthRepo
import `in`.iotkiit.nexterdayevents.data.repo.TeamRepo
import `in`.iotkiit.nexterdayevents.state.UiState
import `in`.iotkiit.nexterdayevents.view.util.NetworkUtils
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TeamViewModel @Inject constructor(
    @ApplicationContext private val context: Context,
    private val teamRepo: TeamRepo,
    private val authRepo: AuthRepo
) : ViewModel() {

    private val _createTeamState: MutableStateFlow<UiState<CustomResponse<GetTeamResponse>>> =
        MutableStateFlow(UiState.Idle)
    val createTeamState = _createTeamState.asStateFlow()
    private val _getTeamIdState: MutableStateFlow<UiState<CustomResponse<GetTeamIdResponse>>> =
        MutableStateFlow(UiState.Idle)
    val getTeamIdState = _getTeamIdState.asStateFlow()

    private val _getTeamState: MutableStateFlow<UiState<CustomResponse<GetTeamResponse>>> =
        MutableStateFlow(UiState.Idle)
    val getTeamState = _getTeamState.asStateFlow()

    private val _joinTeamState: MutableStateFlow<UiState<CustomResponse<Unit>>> =
        MutableStateFlow(UiState.Idle)
    val joinTeamState = _joinTeamState.asStateFlow()

    private val _updateTeamNameState: MutableStateFlow<UiState<CustomResponse<Unit>>> =
        MutableStateFlow(UiState.Idle)
    val updateTeamNameState = _updateTeamNameState.asStateFlow()

    private val _isRefreshing = MutableStateFlow(false)
    val isRefreshing = _isRefreshing.asStateFlow()

    private val _leaveTeamState: MutableStateFlow<UiState<CustomResponse<Unit>>> =
        MutableStateFlow(UiState.Idle)
    val leaveTeamState = _leaveTeamState.asStateFlow()

    fun refreshTeamDetail(teamId: String) {
        _isRefreshing.value = true
        getTeam(teamId)
    }

    fun leaveTeam(teamId: String, memberId: String? = null) {
        _leaveTeamState.value = UiState.Loading
        viewModelScope.launch {
            try {
                if (!NetworkUtils.isInternetAvailable(context)) {
                    _leaveTeamState.value = UiState.InternetError
                    return@launch
                }
                val idToken = authRepo.getIdToken()
                if (idToken == "No Token Found") {
                    Log.e("TeamViewModel", "User not authenticated")
                    _leaveTeamState.value = UiState.Failed("User not authenticated")
                    return@launch
                }
                teamRepo.leaveTeam(idToken, teamId, LeaveTeamBody(memberId)).collect { response ->
                    _leaveTeamState.value = response
                    if (response is UiState.Success) {
                        Log.d("TeamViewModel", " team left successfully: ${response.data}")
                    }
                }
            } catch (e: Exception) {
                Log.e("TeamViewModel", "Unable to leave team: ${e.message}")
                _leaveTeamState.value = UiState.Failed("Please check your internet connection.")
            }
        }
    }

    fun getTeamId(eventId: String) {
        _getTeamIdState.value = UiState.Loading
        viewModelScope.launch {
            try {
                if (!NetworkUtils.isInternetAvailable(context)) {
                    _getTeamIdState.value = UiState.InternetError
                    return@launch
                }
                val idToken = authRepo.getIdToken()
                if (idToken == "No Token Found") {
                    Log.e("TeamViewModel", "User not authenticated")
                    _getTeamIdState.value = UiState.Failed("User not authenticated")
                    return@launch
                }

                teamRepo.getTeamId(idToken, eventId).collect { response ->
                    _getTeamIdState.value = response
                    if (response is UiState.Success) {
                        Log.d("TeamViewModel", "TeamId fetched successfully: ${response.data}")
                    }
                }
            } catch (e: Exception) {
                Log.e("TeamViewModel", "Error getting team: ${e.message}")
                _getTeamIdState.value = UiState.Failed("Error fetching team details")
            }
        }
    }

    fun createTeam(name: String, invitedMember: List<String>, id: String) {
        _createTeamState.value = UiState.Loading
        viewModelScope.launch {
            try {
                if (!NetworkUtils.isInternetAvailable(context)) {
                    _createTeamState.value = UiState.InternetError
                    return@launch
                }
                val idToken = authRepo.getIdToken()
                if (idToken == "No Token Found") {
                    Log.e("TeamViewModel", "User not authenticated")
                    _createTeamState.value = UiState.Failed("User not authenticated")
                    return@launch
                }

                if (name.isNotBlank()) {
                    teamRepo.createTeam(idToken, CreateTeamBody(name, invitedMember), id)
                        .collect { response ->
                            _createTeamState.value = response
                            if (response is UiState.Success) {
                                Log.d(
                                    "TeamViewModel",
                                    "Team created successfully: ${response.data}"
                                )
                            }
                        }
                } else {
                    _createTeamState.value = UiState.Failed("Invalid name")
                }
            } catch (e: Exception) {
                Log.e("TeamViewModel", "Error getting token: ${e.message}")
                _createTeamState.value = UiState.Failed("Error getting authentication token")
            }
        }
    }

    fun getTeam(id: String) {
        _getTeamState.value = UiState.Loading
        viewModelScope.launch {
            try {
                if (!NetworkUtils.isInternetAvailable(context)) {
                    _getTeamState.value = UiState.InternetError
                    return@launch
                }
                val idToken = authRepo.getIdToken()
                if (idToken == "No Token Found") {
                    Log.e("TeamViewModel", "User not authenticated")
                    _getTeamState.value = UiState.Failed("User not authenticated")
                    return@launch
                }

                teamRepo.getTeam(idToken, id).collect { response ->
                    _getTeamState.value = response
                    if (response is UiState.Success) {
                        Log.d("TeamViewModel", "Team fetched successfully: ${response.data}")
                    }
                }
            } catch (e: Exception) {
                Log.e("TeamViewModel", "Error getting team: ${e.message}")
                _getTeamState.value = UiState.Failed("Error fetching team details")
            }
        }
    }

    fun joinTeam(id: String) {
        _joinTeamState.value = UiState.Loading
        viewModelScope.launch {
            try {
                if (!NetworkUtils.isInternetAvailable(context)) {
                    _joinTeamState.value = UiState.InternetError
                    return@launch
                }
                val idToken = authRepo.getIdToken()
                if (idToken == "No Token Found") {
                    Log.e("TeamViewModel", "User not authenticated")
                    _joinTeamState.value = UiState.Failed("User not authenticated")
                    return@launch
                }
                teamRepo.joinTeam(idToken, id).collect { response ->
                    _joinTeamState.value = response
                    Log.d("Join Team", "$response")
                }
            } catch (e: Exception) {
                Log.e("TeamViewModel", "Unable to join team: ${e.message}")
                _joinTeamState.value = UiState.Failed("Please check your internet connection.")
            }
        }

    }

    fun updateTeamName(name: String, id: String) {
        _updateTeamNameState.value = UiState.Loading
        viewModelScope.launch {
            try {
                val idToken = authRepo.getIdToken()
                if (idToken == "No Token Found") {
                    Log.e("TeamViewModel", "User not authenticated")
                    _updateTeamNameState.value = UiState.Failed("User not authenticated")
                    return@launch
                }
                if (name.isNotBlank()) {
                    teamRepo.updateTeamName(idToken, CreateTeamBody(name), id)
                        .collect { response ->
                            _updateTeamNameState.value = response
                            if (response is UiState.Success) {
                                Log.d(
                                    "TeamViewModel",
                                    "Team name update ${response.data}"
                                )
                            }
                        }
                } else {
                    _updateTeamNameState.value = UiState.Failed("Invalid name")
                }
            } catch (e: Exception) {
                Log.e("TeamViewModel", "Error getting token: ${e.message}")
                _updateTeamNameState.value = UiState.Failed("Error getting authentication token")
            }
        }
    }

    fun resetGetTeamState() {
        _getTeamState.value = UiState.Idle
    }

    fun resetCreateTeamState() {
        _createTeamState.value = UiState.Idle
    }

    fun resetJoinTeamState() {
        _joinTeamState.value = UiState.Idle
    }

    fun resetUpdateTeamNameState() {
        _updateTeamNameState.value = UiState.Idle
    }
}
