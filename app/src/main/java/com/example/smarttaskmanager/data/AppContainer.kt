package com.example.smarttaskmanager.data

import android.content.Context
import com.example.smarttaskmanager.data.local.TaskDatabase
import com.example.smarttaskmanager.data.preferences.UserPreferences
import com.example.smarttaskmanager.data.reminder.ReminderScheduler

class AppContainer(context: Context) {

    private val database = TaskDatabase.getInstance(context)
    private val scheduler = ReminderScheduler(context)

    val userPreferences = UserPreferences(context)
    val taskRepository = TaskRepository(
        taskDao = database.taskDao(),
        reminderScheduler = scheduler
    )
}