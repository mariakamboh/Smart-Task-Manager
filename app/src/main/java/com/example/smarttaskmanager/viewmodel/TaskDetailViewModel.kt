package com.example.smarttaskmanager.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.smarttaskmanager.data.AppContainer
import com.example.smarttaskmanager.data.local.TaskEntity
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class TaskDetailViewModel(
    private val container: AppContainer,
    taskId: Long,
) : ViewModel() {

    val task: StateFlow<TaskEntity?> = container.taskRepository.observeTask(taskId)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)

    fun toggleCompletion(taskEntity: TaskEntity) {
        viewModelScope.launch {
            container.taskRepository.setTaskCompleted(taskEntity, !taskEntity.isCompleted)
        }
    }

    fun deleteTask(taskEntity: TaskEntity, onDeleted: () -> Unit) {
        viewModelScope.launch {
            container.taskRepository.deleteTask(taskEntity)
            onDeleted()
        }
    }
}