package `in`.iotkiit.nexterdayevents.view.screens

import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.IosShare
import androidx.compose.material.icons.outlined.AlternateEmail
import androidx.compose.material.icons.outlined.Badge
import androidx.compose.material.icons.outlined.Link
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material.icons.outlined.Timer
import androidx.compose.material.icons.outlined.Translate
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.core.content.FileProvider
import `in`.iotkiit.nexterdayevents.view.components.core.Header
import com.omsharma.eventsapp.view.components.core.TopBar
import com.omsharma.eventsapp.view.components.detail.EventDescriptionCard
import com.omsharma.eventsapp.view.components.detail.EventTimeDateVenueCard
import com.omsharma.eventsapp.view.components.detail.TextBody
import com.omsharma.eventsapp.view.components.detail.VenueCard
import `in`.iotkiit.nexterdayevents.data.list.eventDetailList
import `in`.iotkiit.nexterdayevents.data.model.EventDetails
import `in`.iotkiit.nexterdayevents.ui.theme.Gray
import `in`.iotkiit.nexterdayevents.ui.theme.LightGray
import `in`.iotkiit.nexterdayevents.view.components.core.BottomRegistrationBar
import java.io.File
import java.io.FileOutputStream

@Composable
fun EventDetailScreen(
    onBackClick: () -> Unit = {},
    eventId: Int,
    modifier: Modifier = Modifier
) {

    val context = LocalContext.current


    // Fetch the event details using the eventId
    val eventDetails =
        eventDetailList.find { it.id == eventId } ?: return

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),

        topBar = {
            TopBar(
                modifier = modifier,

                navigationIcon = {
                    IconButton(
                        onClick = { onBackClick() }
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = null
                        )
                    }
                },

                actions = {
                    IconButton(
                        onClick = { }
                    ) {
                        Icon(
                            imageVector = Icons.Default.FavoriteBorder,
                            contentDescription = "Favourite"
                        )
                    }
                    IconButton(
                        onClick = {
                            val intent = createWhatsAppIntent(eventDetails, context = context)
                            context.startActivity(intent)
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Default.IosShare,
                            contentDescription = "Share"
                        )
                    }
                },

                title = eventDetails.title
            )
        },

        bottomBar = {
            BottomRegistrationBar(
                onRegisterClick = { }
            )
        }
    ) { innerPadding ->
        Surface(
            modifier = Modifier.padding(innerPadding)
        ) {
            EventDetailBody(eventDetails = eventDetails)
        }
    }
}


@Composable
fun EventDetailBody(
    eventDetails: EventDetails,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = Modifier
            .background(MaterialTheme.colorScheme.surfaceContainerLowest)
            .padding(horizontal = 16.dp)
            .fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .verticalScroll(rememberScrollState())
                .fillMaxSize()
        ) {
            Image(
                painter = painterResource(id = eventDetails.posterImage),
                contentDescription = "Event Poster",
                modifier = Modifier
                    .padding(top = 16.dp, bottom = 4.dp, start = 4.dp, end = 4.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .align(Alignment.CenterHorizontally)
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = eventDetails.title,
                style = MaterialTheme.typography.displayMedium,
                textAlign = TextAlign.Start,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
            )

            Spacer(modifier = Modifier.height(20.dp))

            EventTimeDateVenueCard(
                date = eventDetails.date,
                time = eventDetails.time,
                venue = eventDetails.venue
            )

            Spacer(modifier = Modifier.height(48.dp))

            Header(
                text = "About the event",
                modifier = Modifier
            )

            eventDetails.description?.let {
                TextBody(it)
            }

            Spacer(modifier = Modifier.height(24.dp))

            EventDescriptionCard(
                icon = Icons.Outlined.Translate,
                iconColor = LightGray,
                shape = RoundedCornerShape(12.dp),
                backgroundColor = Gray,
                label = "Language",
                description = eventDetails.language
            )

            EventDescriptionCard(
                icon = Icons.Outlined.Schedule,
                iconColor = LightGray,
                shape = RoundedCornerShape(12.dp),
                backgroundColor = Gray,
                label = "Time",
                description = eventDetails.time
            )

            eventDetails.duration?.let {
                EventDescriptionCard(
                    icon = Icons.Outlined.Timer,
                    iconColor = LightGray,
                    shape = RoundedCornerShape(12.dp),
                    backgroundColor = Gray,
                    label = "Duration",
                    description = it
                )
            }

            EventDescriptionCard(
                icon = Icons.Outlined.Badge,
                iconColor = LightGray,
                shape = RoundedCornerShape(12.dp),
                backgroundColor = Gray,
                label = "Organizer",
                description = eventDetails.organizer
            )

            EventDescriptionCard(
                icon = Icons.Outlined.Link,
                iconColor = LightGray,
                shape = RoundedCornerShape(12.dp),
                backgroundColor = Gray,
                label = "Website",
                description = "https://innovance.iotkiit.in"
            )

            eventDetails.contactInfo?.let {
                EventDescriptionCard(
                    icon = Icons.Outlined.AlternateEmail,
                    iconColor = LightGray,
                    shape = RoundedCornerShape(12.dp),
                    backgroundColor = Gray,
                    label = "Email",
                    description = it
                )
            }

            Spacer(modifier = Modifier.height(40.dp))

            Header("Venue")

            eventDetails.address?.let {
                VenueCard(
                    modifier = Modifier.padding(top = 16.dp),
                    venue = eventDetails.venue,
                    address = eventDetails.address
                )
            }

            Spacer(modifier = Modifier.height(40.dp))

            Header("Guidelines")

            eventDetails.guidelines?.let {
                TextBody(it)
            }
        }
    }
}

fun createWhatsAppIntent(
    eventDetails: EventDetails,
    context: Context
): Intent {
    val message = """
            Event: ${eventDetails.title}
            Date: ${eventDetails.date}
            Time: ${eventDetails.time}
            Venue: ${eventDetails.venue}
        """.trimIndent()

    // Convert drawable resource to bitmap
    val bitmap = BitmapFactory.decodeResource(context.resources, eventDetails.posterImage)

    // Save bitmap to a file
    val file = File(context.cacheDir, "images")
    file.mkdirs()
    val imageFile = File(file, "shared_image.png")
    val fos = FileOutputStream(imageFile)
    bitmap.compress(Bitmap.CompressFormat.PNG, 100, fos)
    fos.close()

    // Get URI for the image file
    val imageUri: Uri =
        FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", imageFile)

    return Intent().apply {
        action = Intent.ACTION_SEND
        putExtra(Intent.EXTRA_TEXT, message)
        putExtra(Intent.EXTRA_STREAM, imageUri)
        type = "image/png"
//        setPackage("com.whatsapp")
        addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
    }
}
