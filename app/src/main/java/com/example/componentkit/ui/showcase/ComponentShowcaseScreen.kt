package com.example.componentkit.ui.showcase

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.componentkit.ui.components.KitButton
import com.example.componentkit.ui.components.KitCard
import com.example.componentkit.ui.components.KitTextField
import com.example.componentkit.ui.components.Status
import com.example.componentkit.ui.components.StatusChip

@Composable
fun ComponentShowcaseScreen(
    dynamicColor: Boolean = true,
    onDynamicColorChange: (Boolean) -> Unit = {},
    modifier: Modifier = Modifier
) {
    var text by remember { mutableStateOf("") }
    var expanded by remember { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Dynamic color")
            Switch(
                checked = dynamicColor,
                onCheckedChange = onDynamicColorChange
            )
        }

        KitButton(text = "Action", onClick = {})
        KitTextField(value = text, onValueChange = { text = it }, label = "Label")

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            StatusChip(status = Status.Pending)
            StatusChip(status = Status.Active)
            StatusChip(status = Status.Done)
        }

        KitCard(
            title = "KitCard",
            subtitle = if (expanded) "Tap to collapse" else "Tap to expand",
            expanded = expanded,
            onExpandedChange = { expanded = it },
            details = { Text("Expanded details") }
        )
    }
}