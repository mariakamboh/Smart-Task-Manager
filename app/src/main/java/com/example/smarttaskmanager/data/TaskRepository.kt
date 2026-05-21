package com.example.smarttaskmanager.data

import com.example.smarttaskmanager.data.local.TaskDao
import com.example.smarttaskmanager.data.local.TaskEntity
import com.example.smarttaskmanager.data.reminder.ReminderScheduler
import kotlinx.coroutines.flow.Flow

class TaskRepository(
    private val taskDao: TaskDao,
    private val reminderScheduler: ReminderScheduler,
) {

    fun observeTasks(category: TaskCategory?): Flow<List<TaskEntity>> {
        return if (category == null) {
            taskDao.observeAllTasks()
        } else {
            taskDao.observeTasksByCategory(category.displayName)
        }
    }

    fun observeTask(taskId: Long): Flow<TaskEntity?> {
        return taskDao.observeTask(taskId)
    }

    suspend fun saveTask(task: TaskEntity): Long {
        val now = System.currentTimeMillis()
        val cleanedTask = task.copy(updatedAt = now)

        val taskId = if (cleanedTask.id == 0L) {
            taskDao.insertTask(cleanedTask.copy(createdAt = now))
        } else {
            taskDao.updateTask(cleanedTask)
            cleanedTask.id
        }

        val scheduledTask = cleanedTask.copy(id = taskId)
        if (scheduledTask.isCompleted) {
            reminderScheduler.cancelReminder(taskId)
        } else {
            reminderScheduler.scheduleReminder(scheduledTask)
        }
        return taskId
    }

    suspend fun deleteTask(task: TaskEntity) {
        reminderScheduler.cancelReminder(task.id)
        taskDao.deleteTask(task)
    }

    suspend fun setTaskCompleted(task: TaskEntity, completed: Boolean) {
        saveTask(task.copy(isCompleted = completed))
    }
}