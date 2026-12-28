package ca.aaronarnason.timelesstracker.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import ca.aaronarnason.timelesstracker.model.ClockingStatus
import kotlinx.coroutines.delay
import java.time.ZoneOffset
import kotlin.time.Duration.Companion.seconds
import java.time.Duration

import ca.aaronarnason.timelesstracker.model.WorkSession


private val ClockInColor = Color(0xFFC0392B)
private val ClockOutColor = Color(0xFF2E8B57)
private val EdmontonTimeZone = ZoneOffset.ofHours(-6)


fun CalculateElapsedTime(
    clockIn: LocalDateTime,
    currentTime: LocalDateTime
): String
{
    val duration = Duration.between(clockIn, LocalDateTime.now(EdmontonTimeZone))

    val hours = duration.toHours()
    val minutes = duration.toMinutes() % 60

    return "$hours:${minutes.toString().padStart(2, '0')}"
}

@Composable
fun RecordScreen()
{
    var currentTime by remember {
        mutableStateOf(LocalDateTime.now(EdmontonTimeZone))
    }

    LaunchedEffect(Unit) {
        while (true)
        {
            currentTime = LocalDateTime.now(EdmontonTimeZone)
            delay(1.seconds)
        }
    }

    DisplayCurrentDate(currentTime)
    ClockInOut(currentTime)
}

@Composable
fun ClockInOut(currentTime: LocalDateTime)
{
    var clockingStatus by remember {
        mutableStateOf(ClockingStatus.WAITING)
    }

    var activeSession by remember {
        mutableStateOf<WorkSession?>(null)
    }

    var completedSessions by remember {
        mutableStateOf(listOf<WorkSession>())
    }

    var isClockedIn by remember {
        mutableStateOf(false)
    }

    var pendingConfirmation by remember {
        mutableStateOf(false)
    }

    LaunchedEffect(clockingStatus) {
        if (clockingStatus == ClockingStatus.STARTING)
        {
            delay(3.seconds)
            clockingStatus = ClockingStatus.WAITING
        } else if (clockingStatus == ClockingStatus.CAPTURED) {
            delay(2.seconds)
            clockingStatus = ClockingStatus.WAITING
        }
    }

    LaunchedEffect(pendingConfirmation) {
        if (pendingConfirmation)
        {
            delay(3.seconds)
            pendingConfirmation = false
        }
    }

    val elapsedTime = activeSession?.let {
        CalculateElapsedTime(it.clockIn, currentTime)
    }

    BoxWithConstraints(
        modifier = Modifier.fillMaxSize()
    ) {
        Text (
            text = "Status: ${clockingStatus.name}",
            fontSize = 25.sp,
            modifier = Modifier.align(Alignment.TopCenter)
        )

        Button(
            onClick = {
                when (clockingStatus) {
                    ClockingStatus.WAITING -> {
                        clockingStatus = ClockingStatus.STARTING
                    }

                    ClockingStatus.STARTING -> {
                        activeSession = WorkSession(
                            clockIn = LocalDateTime.now(EdmontonTimeZone)
                        )
                        clockingStatus = ClockingStatus.CLOCKED_IN
                    }

                    ClockingStatus.CLOCKED_IN -> {
                        clockingStatus = ClockingStatus.STOPPING
                    }

                    ClockingStatus.STOPPING -> {
                        activeSession?.let { session ->
                            completedSessions = completedSessions + session.copy(
                                clockOut = LocalDateTime.now(EdmontonTimeZone)
                            )
                        }

                        activeSession = null
                        clockingStatus = ClockingStatus.CAPTURED
                    }

                    ClockingStatus.CAPTURED -> {
                        clockingStatus = ClockingStatus.WAITING
                    }

                }
            },
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .offset(y = -(maxHeight / 5))
                .size(160.dp),
            shape = CircleShape,
            colors = ButtonDefaults.buttonColors(
                containerColor = if (isClockedIn) ClockInColor else ClockOutColor
            )
        )
        {
            Text (
                text = if (isClockedIn) "Clock Out" else "Clock In",
                fontSize = 25.sp
            )
        }

        activeSession?.let { session ->
            Column(
                modifier = Modifier.fillMaxWidth().offset(y = 25.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ){
                Text(
                    text = "Started: ${session.clockIn.format(
                        DateTimeFormatter.ofPattern("h:mm a")
                    )}",
                    modifier = Modifier.offset(y = 25.dp),
                    fontSize = 25.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "Elapsed: ${elapsedTime ?: "0:00"}",
                    modifier = Modifier.offset(y = 25.dp),
                    fontSize = 25.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
fun DisplayCurrentDate(currentTime: LocalDateTime)
{
    val dateFormatter = DateTimeFormatter.ofPattern("EEEE, MMMM d, yyyy")
    val timeFormatter = DateTimeFormatter.ofPattern("h:mm a")
    val formattedDate = currentTime.format(dateFormatter)
    val formattedTime = currentTime.format(timeFormatter)

    BoxWithConstraints(
        modifier = Modifier.fillMaxSize()
    )
    {
        Column(
            modifier = Modifier.align(Alignment.TopCenter).offset(0.dp, maxHeight / 3),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        )
        {
            Text(
                text = formattedDate,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = formattedTime,
                fontSize = 48.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Suppress("unused")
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