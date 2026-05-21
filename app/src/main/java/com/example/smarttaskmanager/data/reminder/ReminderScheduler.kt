package com.example.smarttaskmanager.data.reminder

import android.content.Context
import androidx.work.ExistingWorkPolicy
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.workDataOf
import com.example.smarttaskmanager.data.local.TaskEntity
import java.util.concurrent.TimeUnit

class ReminderScheduler(private val context: Context) {

    fun scheduleReminder(task: TaskEntity) {
        val delayMillis = (task.deadlineAt - System.currentTimeMillis()).coerceAtLeast(0L)
        val workRequest = OneTimeWorkRequestBuilder<ReminderWorker>()
            .setInitialDelay(delayMillis, TimeUnit.MILLISECONDS)
            .setInputData(
                workDataOf(
                    ReminderWorker.KEY_TASK_ID to task.id,
                    ReminderWorker.KEY_TITLE to task.title,
                    ReminderWorker.KEY_DESCRIPTION to task.description,
                )
            )
            .addTag(reminderTag(task.id))
            .build()

        WorkManager.getInstance(context).enqueueUniqueWork(
            reminderWorkName(task.id),
            ExistingWorkPolicy.REPLACE,
            workRequest
        )
    }

    fun cancelReminder(taskId: Long) {
        WorkManager.getInstance(context).cancelUniqueWork(reminderWorkName(taskId))
    }

    private fun reminderWorkName(taskId: Long): String = "task_reminder_$taskId"

    private fun reminderTag(taskId: Long): String = "task_reminder_tag_$taskId"
}