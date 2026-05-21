package com.example.smarttaskmanager.ui.util

import java.time.Instant
import java.time.LocalDateTime
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.Locale

private val formatter = DateTimeFormatter.ofPattern("EEE, MMM d • h:mm a", Locale.getDefault())

fun formatDateTime(epochMillis: Long): String {
    return formatter.format(Instant.ofEpochMilli(epochMillis).atZone(ZoneId.systemDefault()))
}

fun combineDateAndTime(dateMillis: Long, hour: Int, minute: Int): Long {
    val zoneId = ZoneId.systemDefault()
    val dateTime = Instant.ofEpochMilli(dateMillis)
        .atZone(zoneId)
        .toLocalDate()
        .atTime(hour, minute)
    return dateTime.atZone(zoneId).toInstant().toEpochMilli()
}