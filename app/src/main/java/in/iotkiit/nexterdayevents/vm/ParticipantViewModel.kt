package `in`.iotkiit.nexterdayevents.vm

import android.content.Context
import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import `in`.iotkiit.nexterdayevents.data.model.Country
import `in`.iotkiit.nexterdayevents.data.model.CustomResponse
import `in`.iotkiit.nexterdayevents.data.model.Participant
import `in`.iotkiit.nexterdayevents.data.model.ParticipantDetailRequest
import `in`.iotkiit.nexterdayevents.data.repo.AuthRepo
import `in`.iotkiit.nexterdayevents.data.repo.ParticipantRepo
import `in`.iotkiit.nexterdayevents.state.UiState
import `in`.iotkiit.nexterdayevents.view.util.loadCountryList

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ParticipantViewModel @Inject constructor(
    private val participantRepo: ParticipantRepo,
    private val authRepo: AuthRepo
) : ViewModel() {



    var phoneError by mutableStateOf<String?>(null)
    var whatsappError by mutableStateOf<String?>(null)
    var selectedCountry by mutableStateOf(Country("India", "+91", "IN", 10))// Default to India
    var selectedWpCountry by mutableStateOf(Country("India", "+91", "IN", 10))
    var emailError by mutableStateOf<String?>(null)
    private val _updateProfileState =
        MutableStateFlow<UiState<CustomResponse<Unit>>>(UiState.Idle)
    val updateProfileState = _updateProfileState.asStateFlow()
    private val countryCode =selectedCountry.phoneCode
    private val whatsappCode = selectedWpCountry.phoneCode

    var participant by mutableStateOf(
        ParticipantDetailRequest(
            firstname = "",
            lastname = "",
            countryCode = countryCode,
            branch = "",
            whatsappNumber = "",
            studyYear = 1,
            phoneNumber = "",
            countryCodeWhatsapp = whatsappCode,
            personalEmail = ""
        )
    )
        private set

    var countryList by mutableStateOf<List<Country>>(emptyList())

    fun loadCountries(context: Context) {
        viewModelScope.launch {
            countryList = loadCountryList(context)
            Log.d("ParticipantViewModel", "Loaded ${countryList.size} countries")
        }
    }




    private fun validatePersonalEmail(email: String) {
        emailError = when {
            email.isBlank() -> "Email cannot be empty"
            !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches() -> "Invalid email address"
            else -> null
        }
    }

    private fun validatePhoneNumber(phoneNumber: String) {
        phoneError = if (phoneNumber.length <= selectedCountry.maxPhoneLength && phoneNumber.all { it.isDigit() }) {
            null
        } else {
            "Phone number must be up to ${selectedCountry.maxPhoneLength} digits"
        }
    }
    private fun validateWhatsAppNumber(whatsappNumber: String) {
        whatsappError = if (whatsappNumber.length <= selectedWpCountry.maxPhoneLength && whatsappNumber.all { it.isDigit() }) {
            null
        } else {
            "WhatsApp number must be up to ${selectedWpCountry.maxPhoneLength} digits"
        }
    }

    fun updateCountry(country: Country) {
        selectedCountry = country
        participant = participant.copy(countryCode = country.phoneCode)
        Log.d("ParticipantViewModel", "Selected country updated to ${country.name}")
    }
    fun updateWpCountry(country: Country){
        selectedWpCountry = country
        participant = participant.copy(countryCodeWhatsapp = country.phoneCode)
        Log.d("ParticipantViewModel", "Selected WP country updated to ${country.name}")
    }


    fun updateField(field: String, value: String) {
        participant = when (field) {
            "firstname" -> participant.copy(firstname = value)
            "lastname" -> participant.copy(lastname = value)
            "branch" -> participant.copy(branch = value)
            "phoneNumber" -> {
                validatePhoneNumber(value)
                participant.copy(phoneNumber = value,countryCode = selectedCountry.phoneCode)
            }

            "whatsappNumber" -> {
                validateWhatsAppNumber(value)
                participant.copy(whatsappNumber = value,countryCodeWhatsapp = selectedWpCountry.phoneCode )
            }

            "studyYear" -> participant.copy(studyYear = value.toIntOrNull() ?: 1)
            "personalEmail" -> {
                validatePersonalEmail(value)
                participant.copy(personalEmail = value)
            }

            else -> participant
        }
    }

    fun updateUserProfile() {
        _updateProfileState.value = UiState.Loading
        viewModelScope.launch {
            try {
                participantRepo.updateProfile(
                    authRepo.getIdToken(),
                    participant
                ).collect { response ->
                    _updateProfileState.value = response
                    Log.d("Update Profile", "$response")
                }
            } catch (e: Exception) {
                _updateProfileState.value = UiState.Failed("Please check your internet connection." ?: "Unable to Update Profile")
            }
        }
    }

    private val _getProfileState =
        MutableStateFlow<UiState<CustomResponse<Participant>>>(UiState.Idle)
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
}