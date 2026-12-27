package ca.aaronarnason.timelesstracker.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier

@Composable
fun DateDropdownSelection(modifier: Modifier = Modifier) {
    val year = remember { mutableIntStateOf(2026) }
    val month = remember { mutableStateOf("December") }
    val day = remember { mutableIntStateOf(26) }

    val months = listOf(
        "January", "February", "March", "April",
        "May", "June", "July", "August", "September",
        "October", "November", "December"
    )

    Row(modifier = modifier) {

        DateDropdown (
            "Year", year.intValue.toString(),
            (2020..2035).map { it.toString() }
        ) { year.intValue = it.toInt() }

        DateDropdown (
            "Month", month.value, months,
        ) { month.value = it }

        DateDropdown (
            "Day", day.intValue.toString(),
            (1..31).map { it.toString() }
        ) { day.intValue = it.toInt() }
    }
}

@Composable
fun DateDropdown(label: String, selected: String, options: List<String>, onSelect: (String) -> Unit) {
    val expanded = remember { mutableStateOf(false) }

    Box {
        TextButton(onClick = {expanded.value = true} ) {
            Text("$label: $selected ▼")
        }
    }

    DropdownMenu(expanded = expanded.value, onDismissRequest = { expanded.value = false} ) {
        options.forEach { option ->
            DropdownMenuItem(
                text = { Text(option) },
                onClick = {
                    onSelect(option)
                    expanded.value = false
                }
            )
        }
    }
}