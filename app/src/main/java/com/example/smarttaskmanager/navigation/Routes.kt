package com.example.smarttaskmanager.navigation

object Routes {
    const val SPLASH = "splash"
    const val HOME = "home"
    const val SETTINGS = "settings"
    const val TASK_FORM = "task_form"
    const val TASK_DETAIL = "task_detail"

    fun taskFormRoute(taskId: Long? = null): String {
        return if (taskId == null) TASK_FORM else "$TASK_FORM/$taskId"
    }

    fun taskDetailRoute(taskId: Long): String = "$TASK_DETAIL/$taskId"
}