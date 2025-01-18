package `in`.iotkiit.nexterdayevents.view.screens

import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.google.firebase.auth.FirebaseAuth
import `in`.iotkiit.nexterdayevents.state.UiState
import `in`.iotkiit.nexterdayevents.ui.theme.DarkBlack
import `in`.iotkiit.nexterdayevents.ui.theme.Purple
import `in`.iotkiit.nexterdayevents.ui.theme.metropolisFamily
import `in`.iotkiit.nexterdayevents.view.components.core.PrimaryButton
import `in`.iotkiit.nexterdayevents.view.components.core.ShimmerImage
import `in`.iotkiit.nexterdayevents.view.components.core.TopBar
import `in`.iotkiit.nexterdayevents.view.components.profile.CustomTextField
import `in`.iotkiit.nexterdayevents.view.components.profile.DropdownTextField
import `in`.iotkiit.nexterdayevents.view.components.profile.ProfileCardWithShimmer
import `in`.iotkiit.nexterdayevents.vm.ParticipantViewModel

@Composable
fun ParticipantFormScreen(
    navController: NavController,
    viewModel: ParticipantViewModel = hiltViewModel(),
    onBackClick: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val auth = FirebaseAuth.getInstance()
    val currentUser = auth.currentUser


    val participant = viewModel.participant
    val updateProfileState by viewModel.updateProfileState.collectAsState()
    val context = LocalContext.current

    val userName = currentUser?.displayName ?: "KIIT Student"
    val userEmail = currentUser?.email ?: "No Email"
    val image = currentUser?.photoUrl?.toString() ?: "drawable://profile"


    LaunchedEffect(updateProfileState) {
        when (updateProfileState) {
            is UiState.Success -> {
                Toast.makeText(context, "Profile Updated Successfully!", Toast.LENGTH_SHORT).show()
                navController.popBackStack()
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

    Scaffold(
        topBar = {
            TopBar(
                title = "Edit Details",
                modifier = Modifier,
                navigationIcon = {
                    IconButton(onClick = {
                        onBackClick()
                    }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = null
                        )
                    }
                },
            )
        }
    ) { paddingValues ->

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

                ProfileCardWithShimmer(
                    userName = userName,
                    userEmail = userEmail,
                    imgUrl = image,
                    navController = navController
                )

                Spacer(modifier = Modifier.height(12.dp))

                CustomTextField(
                    value = participant.name,
                    onValueChange = { viewModel.updateField("name", it) },
                    label = "Name",
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                )

                Spacer(modifier = Modifier.height(8.dp))

                CustomTextField(
                    value = participant.branch,
                    onValueChange = { viewModel.updateField("branch", it) },
                    label = "Branch",
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                )

                Spacer(modifier = Modifier.height(8.dp))

                DropdownTextField(
                    options = options,
                    label = "Year of Study",
                )
                Spacer(modifier = Modifier.height(8.dp))


                OutlinedTextField(
                    value = participant.phoneNumber,
                    onValueChange = { viewModel.updateField("phoneNumber", it) },
                    label = { Text("Phone Number", fontFamily = metropolisFamily) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                    isError = viewModel.phoneError != null,
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                if (viewModel.phoneError != null) {
                    Text(
                        text = viewModel.phoneError ?: "",
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(start = 16.dp, top = 4.dp)
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = participant.whatsappNumber,
                    onValueChange = { viewModel.updateField("whatsappNumber", it) },
                    label = { Text("WhatsApp Number", fontFamily = metropolisFamily) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                    isError = viewModel.whatsappError != null,
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                if (viewModel.whatsappError != null) {
                    Text(
                        text = viewModel.whatsappError ?: "",
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(start = 16.dp, top = 4.dp)
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))


//                    OutlinedTextField(
//                        value = participant.studyYear.toString(),
//                        onValueChange = {},
//                        label = { Text("Select Year", fontFamily = metropolisFamily) },
//                        readOnly = true,
//                        trailingIcon = {
//                            Icon(
//                                imageVector = if (expanded) Icons.Default.ArrowDropUp else Icons.Default.ArrowDropDown,
//                                contentDescription = "Toggle dropdown"
//                            )
//                        },
//                        modifier = Modifier
//                            .fillMaxWidth()
//                            .clickable { expanded = !expanded }
//                    )


                Spacer(modifier = Modifier.height(16.dp))

                if (updateProfileState is UiState.Loading) {
                    CircularProgressIndicator()
                } else {
                    PrimaryButton(
                        onClick = { viewModel.updateUserProfile() },
                        text = "Save",
                        shape = MaterialTheme.shapes.medium,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Purple,
                            contentColor = Color.White,
                            disabledContainerColor = Color.Gray,
                            disabledContentColor = Color.Black
                        ),
                        modifier = Modifier.fillMaxWidth()
                    )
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
    "Above"
)
