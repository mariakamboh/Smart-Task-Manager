package com.example.smarttaskmanager.data

enum class TaskCategory(val displayName: String) {
    WORK("Work"),
    STUDY("Study"),
    PERSONAL("Personal");

    companion object {
        fun fromDisplayName(value: String): TaskCategory {
            return entries.firstOrNull { it.displayName == value } ?: PERSONAL
        }

        fun allCategories(): List<TaskCategory> = entries
    }
}