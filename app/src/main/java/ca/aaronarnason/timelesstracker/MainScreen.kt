package ca.aaronarnason.timelesstracker

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Analytics
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.FileDownload
import androidx.compose.material.icons.filled.History
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import ca.aaronarnason.timelesstracker.screens.DateDropdownSelection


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
fun RecordScreen() {
    Text("Record")
    DateDropdownSelection()
}

@Composable
fun HistoryScreen() {
    Text("History")
}

@Composable
fun AnalyticsScreen() {
    Text("Analytics")
}

@Composable
fun ExportScreen() {
    Text("Export")
}