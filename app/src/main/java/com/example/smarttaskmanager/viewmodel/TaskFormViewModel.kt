package com.example.smarttaskmanager.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.smarttaskmanager.data.AppContainer
import com.example.smarttaskmanager.data.TaskCategory
import com.example.smarttaskmanager.data.local.TaskEntity
import kotlinx.coroutines.launch

data class TaskFormUiState(
    val id: Long = 0,
    val title: String = "",
    val description: String = "",
    val category: TaskCategory = TaskCategory.WORK,
    val deadlineMillis: Long = System.currentTimeMillis() + 60 * 60 * 1000,
    val isCompleted: Boolean = false,
    val isLoaded: Boolean = false,
    val errorMessage: String? = null,
)

class TaskFormViewModel(
    private val container: AppContainer,
    private val taskId: Long?,
) : ViewModel() {

    var uiState by mutableStateOf(TaskFormUiState())
        private set

    private var loadedTask: TaskEntity? = null

    init {
        taskId?.let { loadTask(it) }
    }

    private fun loadTask(id: Long) {
        viewModelScope.launch {
            container.taskRepository.observeTask(id).collect { task ->
                task?.let {
                    loadedTask = it
                    uiState = uiState.copy(
                        id = it.id,
                        title = it.title,
                        description = it.description,
                        category = TaskCategory.fromDisplayName(it.category),
                        deadlineMillis = it.deadlineAt,
                        isCompleted = it.isCompleted,
                        isLoaded = true,
                        errorMessage = null,
                    )
                }
            }
        }
    }

    fun updateTitle(value: String) {
        uiState = uiState.copy(title = value, errorMessage = null)
    }

    fun updateDescription(value: String) {
        uiState = uiState.copy(description = value)
    }

    fun updateCategory(value: TaskCategory) {
        uiState = uiState.copy(category = value)
    }

    fun updateDeadline(value: Long) {
        uiState = uiState.copy(deadlineMillis = value)
    }

    fun updateCompletion(value: Boolean) {
        uiState = uiState.copy(isCompleted = value)
    }

    fun saveTask(onSaved: (Long) -> Unit) {
        val title = uiState.title.trim()
        if (title.isBlank()) {
            uiState = uiState.copy(errorMessage = "Please enter a task title.")
            return
        }

        viewModelScope.launch {
            val existingTask = loadedTask
            val task = if (existingTask != null) {
                existingTask.copy(
                    title = title,
                    description = uiState.description.trim(),
                    category = uiState.category.displayName,
                    deadlineAt = uiState.deadlineMillis,
                    isCompleted = uiState.isCompleted,
                )
            } else {
                TaskEntity(
                    title = title,
                    description = uiState.description.trim(),
                    category = uiState.category.displayName,
                    deadlineAt = uiState.deadlineMillis,
                    isCompleted = uiState.isCompleted,
                )
            }

            val savedId = container.taskRepository.saveTask(task)
            onSaved(savedId)
        }
    }
}