package `in`.iotkiit.nexterdayevents.vm

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import `in`.iotkiit.nexterdayevents.data.model.CreateTeamBody
import `in`.iotkiit.nexterdayevents.data.model.CustomResponse
import `in`.iotkiit.nexterdayevents.data.model.GetTeamIdResponse
import `in`.iotkiit.nexterdayevents.data.model.GetTeamResponse
import `in`.iotkiit.nexterdayevents.data.repo.AuthRepo
import `in`.iotkiit.nexterdayevents.data.repo.TeamRepo
import `in`.iotkiit.nexterdayevents.state.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TeamViewModel @Inject constructor(
    private val teamRepo: TeamRepo,
    private val authRepo: AuthRepo
) : ViewModel() {

    private val _createTeamState: MutableStateFlow<UiState<CustomResponse<GetTeamResponse>>> =
        MutableStateFlow(UiState.Idle)
    val createTeamState = _createTeamState.asStateFlow()
    private val _getTeamIdState: MutableStateFlow<UiState<CustomResponse<GetTeamIdResponse>>> =
        MutableStateFlow(UiState.Idle)
    val getTeamStateId = _getTeamIdState.asStateFlow()

    private val _getTeamState: MutableStateFlow<UiState<CustomResponse<GetTeamResponse>>> =
        MutableStateFlow(UiState.Idle)
    val getTeamState = _getTeamState.asStateFlow()

    private val _joinTeamState: MutableStateFlow<UiState<CustomResponse<Unit>>> =
        MutableStateFlow(UiState.Idle)
    val joinTeamState = _joinTeamState.asStateFlow()

    private val _updateTeamNameState: MutableStateFlow<UiState<CustomResponse<Unit>>> =
        MutableStateFlow(UiState.Idle)
    val updateTeamNameState = _updateTeamNameState.asStateFlow()

    private fun validatePersonalEmail(personalEmail: String): Boolean {
        if (personalEmail.isBlank()) {
            return false
        }
        // Basic email pattern validation
        val emailRegex = Regex(
            "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\$"
        )
        if (!personalEmail.matches(emailRegex)) {
            return false
        }
        val disposableDomains = listOf(
            "mailinator.com", "tempmail.com", "guerrillamail.com",
            "10minutemail.com", "throwawaymail.com", "fakeinbox.com"
        )
        val domain = personalEmail.substringAfterLast('@').lowercase()
        if (disposableDomains.any { domain == it }) {
            return false
        }
        val validTlds = listOf("com", "org", "net", "edu", "gov", "in", "co", "io")
        val tld = domain.substringAfterLast('.', "")
        if (tld.isEmpty() || !validTlds.contains(tld)) {
            return false
        }
        return true
    }

    private val _isRefreshing = MutableStateFlow(false)
    val isRefreshing = _isRefreshing.asStateFlow()
    fun getTeamId(eventId: String){
        _getTeamIdState.value = UiState.Loading
        viewModelScope.launch {
            try {
                val idToken = authRepo.getIdToken()
                if(idToken == "No Token Found"){
                    Log.e("TeamViewModel","User not autheticated")
                    _getTeamIdState.value = UiState.Failed("User not authenticated")
                    return@launch
                }
                else{
                    teamRepo.getTeamId(idToken,eventId)
                        .collect { response ->
                            _getTeamIdState.value = response
                            if (response is UiState.Success) {
                                Log.d(
                                    "TeamViewModel",
                                    "Team created successfully: ${response.data}"
                                )
                            }
                        }
                }
            }catch (e: Exception) {
                Log.e("TeamViewModel", "Error getting token: ${e.message}")
                _getTeamIdState.value = UiState.Failed("Error getting authentication token")
            }
        }
    }

    fun refreshTeamData(id: String) {
        _isRefreshing.value = true
        getTeam(id)
    }

    fun createTeam(name: String, invitedMember: List<String>, id: String) {
        _createTeamState.value = UiState.Loading
        viewModelScope.launch {
            try {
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
                val idToken = authRepo.getIdToken()
                if (idToken == "No Token Found") {
                    Log.e("TeamViewModel", "User not authenticated")
                    _getTeamState.value = UiState.Failed("User not authenticated")
                    return@launch
                }

                teamRepo.getTeam(idToken, id).collect { response ->
                    _getTeamState.value = response
                    _isRefreshing.value = false
                    if (response is UiState.Success) {
                        Log.d("TeamViewModel", "Team fetched successfully: ${response.data}")
                    }
                }
            } catch (e: Exception) {
                Log.e("TeamViewModel", "Error getting team: ${e.message}")
                _getTeamState.value = UiState.Failed("Error fetching team details")
                _isRefreshing.value = false
            }
        }
    }

    fun joinTeam(id: String) {
        _joinTeamState.value = UiState.Loading
        viewModelScope.launch {
            try {
                val idToken = authRepo.getIdToken()
                if (idToken == "No Token Found") {
                    Log.e("TeamViewModel", "User not authenticated")
                    _joinTeamState.value = UiState.Failed("User not authenticated")
                    return@launch
                }

                teamRepo.joinTeam(idToken, id).collect { response ->
                    _joinTeamState.value = response
                    if (response is UiState.Success) {
                        Log.d("TeamViewModel", "Team joined successfully: ${response.data}")
                    }
                }
            } catch (e: Exception) {
                Log.e("TeamViewModel", "Error joining team: ${e.message}")
                _joinTeamState.value = UiState.Failed("Error joining the team")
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
                                    "Team name updated successfully: ${response.data}"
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