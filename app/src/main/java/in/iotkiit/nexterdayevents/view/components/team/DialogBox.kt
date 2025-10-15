package `in`.iotkiit.nexterdayevents.view.components.team

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import `in`.iotkiit.nexterdayevents.ui.theme.DarkGray
import `in`.iotkiit.nexterdayevents.ui.theme.LightBlack
import `in`.iotkiit.nexterdayevents.ui.theme.Purple
import `in`.iotkiit.nexterdayevents.ui.theme.Red
import `in`.iotkiit.nexterdayevents.ui.theme.White
import `in`.iotkiit.nexterdayevents.ui.theme.metropolisFamily
import `in`.iotkiit.nexterdayevents.view.components.core.PrimaryButton
import `in`.iotkiit.nexterdayevents.view.components.profile.CustomTextField

@Composable
fun DialogBox(
    onDismissRequest: () -> Unit,
    onConfirm: (String) -> Unit,
    title: String,
    placeholder: String = "",
    confirmText: String = "Save",
    dismissText: String = "Cancel",
    textValue: String,
    onTextValueChange: (String) -> Unit,
    validator: (String) -> Boolean = { it.isNotBlank() },
    showTextField: Boolean = true  // New parameter to control TextField visibility
) {

    Dialog(onDismissRequest = onDismissRequest) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = LightBlack
            )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(
                    fontFamily = metropolisFamily,
                    fontWeight = FontWeight.SemiBold,
                    text = title,
                    color = White,
                    style = MaterialTheme.typography.titleLarge,
                )

                // Show TextField only if showTextField is true, otherwise show confirmation text
                if (showTextField) {
                    CustomTextField(
                        value = textValue,
                        onValueChange = onTextValueChange,
                        label = placeholder,
                        keyboardOptions = KeyboardOptions.Default
                    )
                } else {
                    Text(
                        text = textValue,
                        fontFamily = metropolisFamily,
                        fontWeight = FontWeight.Normal,
                        color = White,
                        style = MaterialTheme.typography.bodyLarge,
                        modifier = Modifier.padding(vertical = 8.dp)
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End
                ) {
                    TextButton(onClick = onDismissRequest) {
                        Text(
                            text = dismissText,
                            fontFamily = metropolisFamily,
                            fontWeight = FontWeight.SemiBold,
                            color = Red
                        )
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    PrimaryButton(
                        shape = RoundedCornerShape(12.dp),
                        onClick = {
                            if (validator(textValue)) {
                                onConfirm(textValue)
                            }
                        },
                        text = confirmText,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Purple,
                            contentColor = White,
                            disabledContainerColor = Color.DarkGray,
                            disabledContentColor = DarkGray
                        ),
                        enabled = validator(textValue),
                    )
                }
            }
        }
    }
}
