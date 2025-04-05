package `in`.iotkiit.nexterdayevents.view.components.profile

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import `in`.iotkiit.nexterdayevents.data.model.Country
import `in`.iotkiit.nexterdayevents.ui.theme.LightGray
import `in`.iotkiit.nexterdayevents.ui.theme.White
import `in`.iotkiit.nexterdayevents.view.util.toFlagEmoji


@Composable
fun CountryCodePicker(
    countryList: List<Country>,
    selectedCountry: Country,
    onCountrySelected: (Country) -> Unit,
    modifier: Modifier = Modifier
) {
    var expanded by remember { mutableStateOf(false) } // State to manage dropdown visibility

    Box(modifier = modifier) {
        OutlinedTextField(
            value = "${selectedCountry.isoCode.toFlagEmoji()} ${selectedCountry.phoneCode}",
            onValueChange = {},
            readOnly = true,
            modifier = Modifier.fillMaxWidth(),

            label = { Text("Country")},
            trailingIcon = {
                IconButton(onClick = { expanded = !expanded }) {
                    Icon(
                        imageVector = Icons.Default.ArrowDropDown,
                        contentDescription = null
                    )
                }
            },

            shape = RoundedCornerShape(8.dp),
            singleLine = true,
            colors = TextFieldDefaults.colors(
                focusedTextColor = White,
                unfocusedTextColor = White,
                focusedContainerColor = Color.Transparent,
                unfocusedContainerColor = Color.Transparent,
                focusedIndicatorColor = White,
                unfocusedIndicatorColor = LightGray,
                focusedLabelColor = White,
                unfocusedLabelColor = LightGray,
                cursorColor = White,
            ),

        )

        DropdownMenu(
            modifier = Modifier
               // .fillMaxWidth()
                .height(300.dp)
                .width(200.dp),
            expanded = expanded,
            onDismissRequest = { expanded = false }

        ) {
            countryList.forEach { country ->
                DropdownMenuItem(
                    text = {
                        Text(
                            text = "${country.isoCode.toFlagEmoji()} ${country.phoneCode} ${country.name}"
                        )
                    },
                    onClick = {
                        onCountrySelected(country)
                        expanded = false
                    })
            }
        }
    }
}


