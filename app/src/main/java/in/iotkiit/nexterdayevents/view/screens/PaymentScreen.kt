package `in`.iotkiit.nexterdayevents.view.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.LottieConstants
import com.airbnb.lottie.compose.rememberLottieComposition
import `in`.iotkiit.nexterdayevents.R
import `in`.iotkiit.nexterdayevents.navigation.Screen
import `in`.iotkiit.nexterdayevents.state.UiState
import `in`.iotkiit.nexterdayevents.ui.theme.Gray
import `in`.iotkiit.nexterdayevents.ui.theme.Purple
import `in`.iotkiit.nexterdayevents.ui.theme.White
import `in`.iotkiit.nexterdayevents.view.components.core.PrimaryButton
import `in`.iotkiit.nexterdayevents.view.components.core.TopBar
import `in`.iotkiit.nexterdayevents.view.components.profile.CustomTextField
import `in`.iotkiit.nexterdayevents.view.util.PaymentStatus
import `in`.iotkiit.nexterdayevents.vm.EventsFetchViewModel
import `in`.iotkiit.nexterdayevents.vm.TeamViewModel

@Composable
fun PaymentScreen(
    eventId: String,
    teamId: String,
    navController: NavController,
    eventsFetchViewModel: EventsFetchViewModel = hiltViewModel(),
    teamViewModel: TeamViewModel = hiltViewModel()
) {
    val paymentState = eventsFetchViewModel.eventById.collectAsState().value

    val loadingLottie by rememberLottieComposition(LottieCompositionSpec.RawRes(R.raw.loading))

    var paymentId by remember { mutableStateOf("") }

    val getTeamState by teamViewModel.getTeamState.collectAsState()
    var hasNavigated by remember { mutableStateOf(false) }

    LaunchedEffect(getTeamState) {
        if (!hasNavigated && getTeamState is UiState.Success) {
            val paymentStatus = (getTeamState as UiState.Success).data.data?.paymentStatus
            if (paymentStatus == PaymentStatus.VERIFIED) {
                hasNavigated = true
                navController.navigate(Screen.EventDetail.route + "$eventId") {
                    popUpTo("paymentScreen") { inclusive = true }
                }
            }
        }
    }
    Scaffold(
        topBar = {
            TopBar(
                title = "View Team",
                modifier = Modifier,
                navigationIcon = {
                    IconButton(onClick = {
                        navController.navigateUp()
                    }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
            )
        },
    ) { innerPadding ->
        when (paymentState) {

            is UiState.Idle -> {
                eventsFetchViewModel.getEventById(eventId)

            }

            is UiState.Loading -> {
                LottieAnimation(
                    composition = loadingLottie,
                    modifier = Modifier.size(180.dp),
                    contentScale = ContentScale.Fit,
                    iterations = LottieConstants.IterateForever
                )
            }

            is UiState.Success -> {

                val paymentQrUrl = paymentState.data.data?.paymentQrUrl


                Column(
                    modifier = Modifier
                        .padding(innerPadding)
                        .verticalScroll(rememberScrollState())
                ) {
                    Image(
                        painter = rememberAsyncImagePainter(paymentQrUrl),
                        contentDescription = "QR Code",
                        modifier = Modifier.size(32.dp)
                    )
                }

                CustomTextField(
                    value = paymentId,
                    onValueChange = {
                        paymentId = it
                    },
                    label = "Enter Payment ID",
                    keyboardOptions = KeyboardOptions.Default,
                )

                PrimaryButton(
                    text = "Submit",
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonColors(
                        containerColor = Purple,
                        contentColor = White,
                        disabledContainerColor = Gray,
                        disabledContentColor = White
                    ),
                    onClick = {
                        eventsFetchViewModel.updatePayment(teamId = teamId, paymentId = paymentId)
                    }
                )
            }
            else -> {}
        }
    }
}