package com.example.smarttaskmanager.data.reminder

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters

class ReminderWorker(
    context: Context,
    workerParameters: WorkerParameters,
) : CoroutineWorker(context, workerParameters) {

    override suspend fun doWork(): Result {
        val taskId = inputData.getLong(KEY_TASK_ID, -1L)
        val title = inputData.getString(KEY_TITLE) ?: "Task Reminder"
        val description = inputData.getString(KEY_DESCRIPTION) ?: "A task deadline is due now."

        if (taskId <= 0L) return Result.failure()

        NotificationHelper.createChannels(applicationContext)
        NotificationHelper.showTaskReminder(
            context = applicationContext,
            taskId = taskId,
            title = title,
            description = description,
        )

        return Result.success()
    }

    companion object {
        const val KEY_TASK_ID = "key_task_id"
        const val KEY_TITLE = "key_title"
        const val KEY_DESCRIPTION = "key_description"
    }
}