package `in`.iotkiit.nexterdayevents.view.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.IosShare
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.rememberImagePainter
import `in`.iotkiit.nexterdayevents.view.components.core.TopBar
import `in`.iotkiit.nexterdayevents.data.model.Event
import `in`.iotkiit.nexterdayevents.ui.theme.Gray
import `in`.iotkiit.nexterdayevents.ui.theme.LightGray
import `in`.iotkiit.nexterdayevents.view.components.core.BottomRegistrationBar
import `in`.iotkiit.nexterdayevents.view.components.core.Header
import `in`.iotkiit.nexterdayevents.view.components.detail.EventDescriptionCard
import `in`.iotkiit.nexterdayevents.view.components.detail.TextBody
import `in`.iotkiit.nexterdayevents.view.components.detail.VenueCard

@Composable
fun EventDetailScreen(
    event: Event,
    navController: NavController,
    modifier: Modifier = Modifier,
    onRegisterClick: ((String?) -> Unit)? = null
) {
    val context = LocalContext.current

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),

        topBar = {
            TopBar(
                modifier = modifier,
                navigationIcon = {
                    IconButton(
                        onClick = { navController.popBackStack() }
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = null
                        )
                    }
                },
                actions = {
                    IconButton(onClick = { }) {
                        Icon(
                            imageVector = Icons.Default.FavoriteBorder,
                            contentDescription = "Favourite"
                        )
                    }
                    IconButton(onClick = {
//                        val intent = createWhatsAppIntent(event, context = context)
//                        context.startActivity(intent)
                    }) {
                        Icon(
                            imageVector = Icons.Default.IosShare,
                            contentDescription = "Share"
                        )
                    }
                },
                title = event.name
            )
        },

        bottomBar = {
            BottomRegistrationBar(
                price = event.price,
                onRegisterClick = {
                    onRegisterClick?.invoke(event.registrationUrl)
                }
            )
        }
    ) { innerPadding ->
        Surface(
            modifier = Modifier.padding(innerPadding)
        ) {
            EventDetailBody(event = event)
        }
    }
}

@Composable
fun EventDetailBody(
    event: Event,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .background(MaterialTheme.colorScheme.surfaceContainerLowest)
            .padding(horizontal = 16.dp)
            .fillMaxSize()
    ) {

        Column(
            modifier = Modifier
                .verticalScroll(rememberScrollState())
                .fillMaxSize()
        ) {
            // Display event poster
            event.images.firstOrNull()?.url?.let { imageUrl ->
                Image(
                    painter = rememberImagePainter(data = imageUrl),
                    contentDescription = "Event Poster",
                    modifier = Modifier
                        .padding(top = 16.dp, bottom = 4.dp, start = 4.dp, end = 4.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .align(Alignment.CenterHorizontally),
                    contentScale = ContentScale.Crop
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = event.name,
                style = MaterialTheme.typography.displayMedium,
                textAlign = TextAlign.Start,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
            )

            Spacer(modifier = Modifier.height(20.dp))

            // Display event time and venue
            EventDescriptionCard(
                icon = Icons.Outlined.Schedule,
                iconColor = LightGray,
                shape = RoundedCornerShape(12.dp),
                backgroundColor = Gray,
                label = "Time",
                description = "${event.from} - ${event.to}"
            )

            EventDescriptionCard(
                icon = Icons.Outlined.Place,
                iconColor = LightGray,
                shape = RoundedCornerShape(12.dp),
                backgroundColor = Gray,
                label = "Venue",
                description = event.details.firstOrNull()?.venue?.name ?: "Unknown"
            )

            Spacer(modifier = Modifier.height(48.dp))

            Header(
                text = "About the event",
                modifier = Modifier
            )

            TextBody(event.about)

            Spacer(modifier = Modifier.height(24.dp))

            event.emails.forEach { email ->
                EventDescriptionCard(
                    icon = Icons.Outlined.Email,
                    iconColor = LightGray,
                    shape = RoundedCornerShape(12.dp),
                    backgroundColor = Gray,
                    label = "Email",
                    description = email
                )
            }

            event.phoneNumbers.forEach { phoneNumber ->
                EventDescriptionCard(
                    icon = Icons.Outlined.Phone,
                    iconColor = LightGray,
                    shape = RoundedCornerShape(12.dp),
                    backgroundColor = Gray,
                    label = "Phone",
                    description = phoneNumber
                )
            }

            Spacer(modifier = Modifier.height(40.dp))

            Header("Venue")

            event.details.firstOrNull()?.venue?.let { venue ->
                VenueCard(
                    modifier = Modifier.padding(top = 16.dp),
                    venue = venue.name,
                    mapUrl = venue.mapUrl
                )
            }

            Spacer(modifier = Modifier.height(40.dp))

            Header("Guidelines")

            event.guidelines.forEach { guideline ->
                TextBody(guideline)
            }
        }
    }
}

//fun createWhatsAppIntent(
//    event: Event,
//    context: Context
//): Intent {
//    val message = """
//        Event: ${event.name}
//        Date: ${event.from} - ${event.to}
//        Venue: ${event.details.firstOrNull()?.venue?.name ?: "Unknown"}
//    """.trimIndent()
//
//    // Convert first image URL to bitmap if available
//    val bitmap = BitmapFactory.decodeResource(context.resources, R.drawable.poster1) // Fallback image
//
//    val file = File(context.cacheDir, "images")
//    file.mkdirs()
//    val imageFile = File(file, "shared_image.png")
//    val fos = FileOutputStream(imageFile)
//    bitmap.compress(Bitmap.CompressFormat.PNG, 100, fos)
//    fos.close()
//
//    val imageUri: Uri =
//        FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", imageFile)
//
//    return Intent().apply {
//        action = Intent.ACTION_SEND
//        putExtra(Intent.EXTRA_TEXT, message)
//        putExtra(Intent.EXTRA_STREAM, imageUri)
//        type = "image/png"
//        addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
//    }
//}
