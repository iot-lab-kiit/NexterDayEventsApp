package `in`.iotkiit.nexterdayevents.view.screens

import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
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
import `in`.iotkiit.nexterdayevents.ui.theme.DarkBlack
import `in`.iotkiit.nexterdayevents.ui.theme.Gray
import `in`.iotkiit.nexterdayevents.ui.theme.Purple
import `in`.iotkiit.nexterdayevents.ui.theme.White
import `in`.iotkiit.nexterdayevents.ui.theme.metropolisFamily
import `in`.iotkiit.nexterdayevents.view.components.core.PrimaryButton
import `in`.iotkiit.nexterdayevents.view.components.core.TopBar
import `in`.iotkiit.nexterdayevents.view.components.profile.CustomTextField
import `in`.iotkiit.nexterdayevents.view.util.PaymentStatus
import `in`.iotkiit.nexterdayevents.view.util.downloadImage
import `in`.iotkiit.nexterdayevents.vm.EventsFetchViewModel
import `in`.iotkiit.nexterdayevents.vm.TeamViewModel
import kotlinx.coroutines.launch

@Composable
fun PaymentScreen(
    eventId: String,
    teamId: String,
    navController: NavController,
    eventsFetchViewModel: EventsFetchViewModel = hiltViewModel(),
    teamViewModel: TeamViewModel = hiltViewModel()
) {
    val coroutineScope = rememberCoroutineScope()
    val paymentState = eventsFetchViewModel.eventById.collectAsState().value
    val updatePaymentState = eventsFetchViewModel.updatePaymentState.collectAsState().value

    val loadingLottie by rememberLottieComposition(LottieCompositionSpec.RawRes(R.raw.loading))
    val context = LocalContext.current
    var paymentId by remember { mutableStateOf("") }
    val getTeamState by teamViewModel.getTeamState.collectAsState()
    var hasNavigated by remember { mutableStateOf(false) }

    BackHandler {
        navController.navigate("${Screen.EventDetail.route}/${eventId}") {
            popUpTo("${Screen.EventDetail.route}/$eventId") {
                inclusive = true
            }
        }
    }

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

    LaunchedEffect(updatePaymentState) {
        when (updatePaymentState) {
            is UiState.Success -> {
                Toast.makeText(context, "Payment status sent successfully", Toast.LENGTH_SHORT)
                    .show()
                navController.navigate("${Screen.EventDetail.route}/${eventId}") {
                    popUpTo("${Screen.EventDetail.route}/$eventId") {
                        inclusive = true
                    }
                }
            }

            is UiState.Failed -> {
                Toast.makeText(context, updatePaymentState.message, Toast.LENGTH_SHORT).show()
            }

            else -> {}
        }
    }

    Scaffold(
        topBar = {
            TopBar(
                title = "Payment Screen",
                modifier = Modifier,
                navigationIcon = {
                    IconButton(onClick = {
                        navController.navigate("${Screen.EventDetail.route}/${eventId}") {
                            popUpTo("${Screen.EventDetail.route}/$eventId") {
                                inclusive = true
                            }
                        }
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
                LaunchedEffect(Unit) {
                    eventsFetchViewModel.getEventById(eventId)
                }
            }

            is UiState.Loading -> {
                Column(
                    modifier = Modifier.fillMaxSize().background(DarkBlack),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    LottieAnimation(
                        composition = loadingLottie,
                        modifier = Modifier.size(180.dp),
                        iterations = LottieConstants.IterateForever,
                        speed = 1.5f
                    )
                }
            }

            is UiState.Success -> {

                val paymentQrUrl = paymentState.data.data?.paymentQrUrl
                    ?: "https://upload.wikimedia.org/wikipedia/commons/2/2f/Rickrolling_QR_code.png"

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.SpaceEvenly,
                    modifier = Modifier
                        .padding(innerPadding)
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .background(DarkBlack)
                ) {

                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.SpaceEvenly,
                    ) {
                        Text(
                            text = "Scan QR to pay",
                            fontFamily = metropolisFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 24.sp,
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        Image(
                            painter = rememberAsyncImagePainter(paymentQrUrl),
                            contentDescription = "QR Code",
                            modifier = Modifier.size(269.dp),
                            contentScale = ContentScale.Fit
                        )
                        PrimaryButton(
                            onClick = {
                                coroutineScope.launch {
                                    downloadImage(paymentQrUrl, context)
                                    Toast.makeText(context, "Download started...", Toast.LENGTH_SHORT).show()
                                }
                            },
                            text = "Download QR",
                            shape = RoundedCornerShape(8.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Purple,
                                contentColor = Color.White
                            ),
                            modifier = Modifier
                                .fillMaxWidth(0.75f)
                                .padding(8.dp)
                        )
                    }

                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {

                        CustomTextField(
                            value = paymentId,
                            onValueChange = {
                                paymentId = it
                            },
                            label = "Enter Payment ID",
                            keyboardOptions = KeyboardOptions.Default,
                            modifier = Modifier.padding(16.dp)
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
                                if (paymentId.isNotEmpty()) {
                                    eventsFetchViewModel.updatePayment(
                                        teamId = teamId,
                                        paymentId = paymentId
                                    )
                                } else {
                                    Toast.makeText(
                                        context,
                                        "Please enter a valid Payment ID",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                }
                            }
                        )
                    }

                    if (updatePaymentState is UiState.Loading) {
                        LottieAnimation(
                            composition = loadingLottie,
                            modifier = Modifier.size(180.dp),
                            iterations = LottieConstants.IterateForever,
                            speed = 1.5f
                        )
                    }

                }
            }

            is UiState.Failed -> {

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center,
                    modifier = Modifier
                        .padding(innerPadding)
                        .fillMaxSize()
                ) {
                    Text(
                        text = "Error: ${paymentState.message}",
                        fontFamily = metropolisFamily,
                        modifier = Modifier.padding(16.dp)
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    PrimaryButton(
                        text = "Retry",
                        shape = RoundedCornerShape(8.dp),
                        colors = ButtonColors(
                            containerColor = Purple,
                            contentColor = White,
                            disabledContainerColor = Gray,
                            disabledContentColor = White
                        ),
                        onClick = {
                            eventsFetchViewModel.getEventById(eventId)
                        }
                    )
                }
            }

            else -> {}
        }
    }
}