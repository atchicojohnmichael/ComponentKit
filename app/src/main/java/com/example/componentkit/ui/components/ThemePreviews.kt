package com.example.componentkit.ui.components

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.componentkit.ui.theme.AppTheme

@Preview(name = "Light", showBackground = true)
@Preview(name = "Dark", uiMode = Configuration.UI_MODE_NIGHT_YES, showBackground =  true)
annotation class ThemePreviews
@ThemePreviews
@Composable
private fun KitButtonPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            Row(Modifier.padding(16.dp), horizontalArrangement =  Arrangement.spacedBy(8.dp)) {
                KitButton("Filled", onClick = {})
                KitButton("Tonal", onClick = {}, style = KitButtonStyle.Tonal)
                KitButton("Outlined", onClick = {}, style = KitButtonStyle.Outlined)
            }
        }
    }
}

@ThemePreviews
@Composable
private fun KitTextFieldPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                KitTextField(
                    value = "Juan",
                    onValueChange = {},
                    label = "Name"
                )
                KitTextField(
                    value = "",
                    onValueChange = {},
                    label = "Email",
                    errorMessage = "Required field"
                )
            }
        }
    }
}

@ThemePreviews
@Composable
private fun StatusChipPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            Row(
                modifier = Modifier.padding(16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                StatusChip(status = Status.Active) // adjust names to match your Status enum
                StatusChip(status = Status.Pending)
                StatusChip(status = Status.Done)
            }
        }
    }
}

@ThemePreviews
@Composable
private fun KitCardPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                KitCard(
                    title = "Collapsed Card",
                    subtitle = "Tap to expand",
                    details = { Text("Extra details go here") },
                    expanded = false,
                    onExpandedChange = {}
                )
                KitCard(
                    title = "Expanded Card",
                    subtitle = "Showing extra details",
                    details = { Text("Expanded details content") },
                    expanded = true,
                    onExpandedChange = {}
                )
            }
        }
    }
}

@Preview(name = "Light", showBackground = true)
@Composable
private fun KitSearchBarLightPreview() {
    AppTheme(dynamicColor = false) {
        KitSearchBar(
            query = "Chip",
            onQueryChange = {},
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Preview(
    name = "Dark",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
private fun KitSearchBarDarkPreview() {
    AppTheme(dynamicColor = false) {
        KitSearchBar(
            query = "",
            onQueryChange = {},
            modifier = Modifier.padding(16.dp)
        )
    }
}