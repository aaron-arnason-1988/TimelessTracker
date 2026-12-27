package ca.aaronarnason.timelesstracker.model

import java.time.LocalDateTime

data class WorkSession(
    val clockIn: LocalDateTime,
    val clockOut: LocalDateTime? = null
)

enum class ClockingStatus {
    WAITING,
    STARTING,
    CLOCKED_IN,
    STOPPING,
    CAPTURED
}