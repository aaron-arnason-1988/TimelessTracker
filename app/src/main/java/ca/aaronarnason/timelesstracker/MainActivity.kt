package ca.aaronarnason.timelesstracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Analytics
import androidx.compose.material.icons.filled.FileDownload

import ca.aaronarnason.timelesstracker.ui.theme.TimelessTrackerTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TimelessTrackerTheme {
                MainScreen()
            }
        }
    }
}

@Composable
fun MainScreen() {
    var selectedTab by remember { mutableIntStateOf(0) }

    Scaffold(
        bottomBar = {
            AppNavigationBar(selectedTab) {
                selectedTab = it
            }
        }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding))
        {
            when (selectedTab)
            {
                0 -> RecordScreen()
                1 -> AnalyticsScreen()
                2 -> HistoryScreen()
                3 -> ExportScreen()
            }
        }
    }
}

@Composable
fun AppNavigationBar(
    selectedTab: Int,
    onTabSelected: (Int) -> Unit
)
{
    NavigationBar {
        NavigationBarItem(
            selected = selectedTab == 0,
            onClick = { onTabSelected(0) },
            icon = { Icon(Icons.Default.Edit, contentDescription = "Record") },
            label = { Text("Record") }
        )

        NavigationBarItem(
            selected = selectedTab == 1,
            onClick = { onTabSelected(1) },
            icon = { Icon(Icons.Default.Analytics, contentDescription = "Analytics") },
            label = { Text("Analytics") }
        )

        NavigationBarItem(
            selected = selectedTab == 2,
            onClick = { onTabSelected(2) },
            icon = { Icon(Icons.Default.History, contentDescription = "History") },
            label = { Text("History") }
        )

        NavigationBarItem(
            selected = selectedTab == 3,
            onClick = { onTabSelected(3) },
            icon = { Icon(Icons.Default.FileDownload, contentDescription = "Export") },
            label = { Text("Export") }
        )
    }
}

@Composable
fun RecordScreen() {}

@Composable
fun HistoryScreen() {}

@Composable
fun AnalyticsScreen() {}

@Composable
fun ExportScreen() {}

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
        Text("Work Date")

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