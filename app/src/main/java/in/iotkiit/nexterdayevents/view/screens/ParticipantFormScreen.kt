package `in`.iotkiit.nexterdayevents.view.screens

import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.LottieConstants
import com.airbnb.lottie.compose.rememberLottieComposition
import com.google.firebase.auth.FirebaseAuth
import `in`.iotkiit.nexterdayevents.R
import `in`.iotkiit.nexterdayevents.navigation.Screen
import `in`.iotkiit.nexterdayevents.state.UiState
import `in`.iotkiit.nexterdayevents.ui.theme.DarkBlack
import `in`.iotkiit.nexterdayevents.ui.theme.Purple
import `in`.iotkiit.nexterdayevents.ui.theme.metropolisFamily
import `in`.iotkiit.nexterdayevents.view.components.core.PrimaryButton
import `in`.iotkiit.nexterdayevents.view.components.core.ShimmerImage
import `in`.iotkiit.nexterdayevents.view.components.core.TopBar
import `in`.iotkiit.nexterdayevents.view.components.profile.CountryCodePicker
import `in`.iotkiit.nexterdayevents.view.components.profile.CustomTextField
import `in`.iotkiit.nexterdayevents.view.components.profile.DropdownTextField
import `in`.iotkiit.nexterdayevents.vm.ParticipantViewModel


@Composable
fun ParticipantFormScreen(
    navController: NavController,
    viewModel: ParticipantViewModel = hiltViewModel(),
    modifier: Modifier = Modifier
) {
    val auth = FirebaseAuth.getInstance()
    val currentUser = auth.currentUser

    val participant = viewModel.participant
    val updateProfileState by viewModel.updateProfileState.collectAsState()
    val context = LocalContext.current

    val image = currentUser?.photoUrl?.toString() ?: "drawable://profile"

    val loadingLottie by rememberLottieComposition(LottieCompositionSpec.RawRes(R.raw.loading))

    val sameAsPhone = remember { mutableStateOf(false) }

    val returnDestination = navController.previousBackStackEntry
        ?.savedStateHandle
        ?.get<String>("returnDestination")

    BackHandler {
        if (returnDestination == Screen.EventDetail.route || returnDestination == Screen.CreateTeam.route) {
            navController.navigate(Screen.EventList.route) {
                popUpTo(Screen.EventList.route) {
                    inclusive = true
                }
            }
        } else
            navController.navigateUp()
    }

    LaunchedEffect(updateProfileState) {
        viewModel.loadCountries(context)
        when (updateProfileState) {
            is UiState.Success -> {
                Toast.makeText(context, "Profile Updated Successfully!", Toast.LENGTH_SHORT).show()
                if (returnDestination == Screen.EventDetail.route) {
                    navController.navigate(Screen.EventList.route) {
                        popUpTo(Screen.EventList.route) {
                            inclusive = true
                        }
                    }
                } else
                    navController.navigateUp()
            }

            is UiState.Failed -> {
                Toast.makeText(
                    context,
                    (updateProfileState as UiState.Failed).message,
                    Toast.LENGTH_SHORT
                ).show()
            }

            else -> Unit
        }
    }

    Scaffold(topBar = {
        TopBar(
            title = "Edit Details",
            modifier = Modifier,
            navigationIcon = {
                IconButton(onClick = {
                    if (returnDestination == Screen.EventDetail.route) {
                        navController.navigate(Screen.EventList.route) {
                            popUpTo(Screen.EventList.route) {
                                inclusive = true
                            }
                        }
                    } else
                        navController.navigateUp()
                }) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = null
                    )
                }
            },
        )
    }) { paddingValues ->

        val scrollState = rememberScrollState()

        Surface(
            modifier = modifier
                .verticalScroll(scrollState)
                .fillMaxSize()
                .padding(paddingValues),
            color = DarkBlack
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                ShimmerImage(
                    imgUrl = image,
                    modifier = Modifier
                        .padding(16.dp)
                        .size(96.dp)
                        .clip(CircleShape)
                )

                Spacer(modifier = Modifier.height(12.dp))

                CustomTextField(
                    value = participant.firstname,
                    onValueChange = { viewModel.updateField("firstname", it) },
                    label = "First Name",
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                    keyboardOptions = KeyboardOptions.Default
                )

                Spacer(modifier = Modifier.height(8.dp))

                CustomTextField(
                    value = participant.lastname,
                    onValueChange = { viewModel.updateField("lastname", it) },
                    label = "Last Name",
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                    keyboardOptions = KeyboardOptions.Default
                )

                Spacer(modifier = Modifier.height(8.dp))



                Spacer(modifier = Modifier.height(8.dp))

                CustomTextField(
                    value = participant.branch,
                    onValueChange = { viewModel.updateField("branch", it) },
                    label = "Branch",
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                    keyboardOptions = KeyboardOptions.Default
                )
                Spacer(modifier = Modifier.height(8.dp))

                DropdownTextField(
                    options = options,
                    label = "Year of Study",
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                    selectedOption = options[viewModel.participant.studyYear - 1], // Bind to ViewModel's studyYear
                    onOptionSelected = { selectedOption ->
                        val index =
                            options.indexOf(selectedOption) + 1 // Convert option to index (1-based)
                        viewModel.updateField(
                            "studyYear",
                            index.toString()
                        ) // Update studyYear in ViewModel
                    }
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    CountryCodePicker(
                        countryList = viewModel.countryList,
                        selectedCountry = viewModel.selectedCountry,
                        onCountrySelected = { viewModel.updateCountry(it) },
                        modifier = Modifier
                            .weight(1.2f)
                            .height(64.dp)
                    )


                    Spacer(modifier = Modifier.width(8.dp))

                    CustomTextField(
                        value = participant.phoneNumber,
                        onValueChange = {
                            if (it.length <= viewModel.selectedCountry.maxPhoneLength) {
                                viewModel.updateField("phoneNumber", it)
                                if (sameAsPhone.value) {
                                    viewModel.updateField("whatsappNumber", it)
                                }
                            }
                        },
                        label = "Phone Number",
                        modifier = Modifier.weight(2f),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                    )

                }

                if (viewModel.phoneError != null) {
                    Text(
                        text = viewModel.phoneError ?: "",
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(start = 16.dp, top = 4.dp)
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    CountryCodePicker(
                        countryList = viewModel.countryList,
                        selectedCountry = viewModel.selectedWpCountry,
                        onCountrySelected = { viewModel.updateWpCountry(it) },
                        modifier = Modifier
                            .weight(1.2f)
                            .height(64.dp)
                    )


                    Spacer(modifier = Modifier.width(8.dp))

                    CustomTextField(
                        value = participant.whatsappNumber,
                        onValueChange = {
                            if (!sameAsPhone.value) {
                                if (it.length <= viewModel.selectedWpCountry.maxPhoneLength) {
                                    viewModel.updateField("whatsappNumber", it)
                                }
                            }
                        },
                        label = "Whatsapp Number",
                        modifier = Modifier.weight(2f),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                        enabled = !sameAsPhone.value
                    )

                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp),
                    horizontalArrangement = Arrangement.Start,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Checkbox(
                        checked = sameAsPhone.value,
                        onCheckedChange = { isChecked ->
                            if (isChecked != null) {
                                sameAsPhone.value = isChecked
                                if (isChecked) {
                                    viewModel.updateField("whatsappNumber", participant.phoneNumber)
                                    viewModel.updateWpCountry(viewModel.selectedCountry)
                                }
                            }
                        }
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Same as Phone Number",
                        fontFamily = metropolisFamily,
                        fontWeight = FontWeight.SemiBold,
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.clickable {
                            sameAsPhone.value = !sameAsPhone.value
                            if (sameAsPhone.value) {
                                viewModel.updateField("whatsappNumber", participant.phoneNumber)
                                viewModel.updateWpCountry(viewModel.selectedCountry)
                            }
                        }
                    )
                }


                if (viewModel.whatsappError != null) {
                    Text(
                        text = viewModel.whatsappError ?: "",
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(start = 16.dp, top = 4.dp)
                    )
                }



                CustomTextField(
                    value = participant.personalEmail,
                    onValueChange = { viewModel.updateField("personalEmail", it) },
                    label = "Personal Email ID",
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                    keyboardOptions = KeyboardOptions.Default
                )

                if (viewModel.emailError != null) {
                    Text(
                        text = viewModel.emailError ?: "",
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(start = 16.dp, top = 4.dp)
                    )
                }

                if (updateProfileState is UiState.Loading) {
                    Column(
                        modifier = Modifier
                            .fillMaxHeight()
                            .fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        LottieAnimation(
                            composition = loadingLottie,
                            modifier = Modifier.size(180.dp),
                            contentScale = ContentScale.Fit,
                            iterations = LottieConstants.IterateForever,
                            speed = 1.5f
                        )
                    }
                } else {

                    if (participant.firstname.isEmpty() ||
                        participant.lastname.isEmpty() ||
                        participant.branch.isEmpty() ||
                        participant.phoneNumber.isEmpty() ||
                        participant.whatsappNumber.isEmpty() ||
                        participant.personalEmail.isEmpty()

                    ) {

                        PrimaryButton(
                            enabled = false,
                            onClick = {
                                viewModel.updateUserProfile()

                            },

                            text = "Save",
                            shape = RoundedCornerShape(8.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Purple,
                                contentColor = Color.White,
                                disabledContainerColor = Color.Gray,
                                disabledContentColor = Color.White
                            ),

                            modifier = Modifier
                                .padding(top = 64.dp, bottom = 64.dp)
                                .fillMaxWidth(0.75f),


                            )

                    } else {
                        if (participant.firstname.isEmpty() ||
                            participant.lastname.isEmpty() ||
                            participant.branch.isEmpty() ||
                            participant.phoneNumber.isEmpty() ||
                            participant.whatsappNumber.isEmpty() ||
                            participant.personalEmail.isEmpty()

                        ) {

                            PrimaryButton(
                                enabled = false,
                                onClick = {
                                    viewModel.updateUserProfile()

                                },

                                text = "Save",
                                shape = MaterialTheme.shapes.medium,
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Purple,
                                    contentColor = Color.White,
                                    disabledContainerColor = Color.Gray,
                                    disabledContentColor = Color.White
                                ),

                                modifier = Modifier
                                    .padding(top = 64.dp, bottom = 64.dp)
                                    .fillMaxWidth(0.75f),


                                )

                        } else {
                            PrimaryButton(
                                enabled = true,
                                onClick = {
                                    viewModel.updateUserProfile()

                                },

                                text = "Save",
                                shape = MaterialTheme.shapes.medium,
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Purple,
                                    contentColor = Color.White,
                                    disabledContainerColor = Color.Gray,
                                    disabledContentColor = Color.Black
                                ),

                                modifier = Modifier
                                    .padding(top = 64.dp, bottom = 64.dp)
                                    .fillMaxWidth(0.75f),


                                )
                        }
                    }
                }

            }
        }
    }
}

val options = listOf(
    "First Year",
    "Second Year",
    "Third Year",
    "Fourth Year",
    "Fifth Year"
)