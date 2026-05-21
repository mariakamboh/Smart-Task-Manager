package com.example.smarttaskmanager.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.smarttaskmanager.data.AppContainer
import com.example.smarttaskmanager.data.TaskCategory
import com.example.smarttaskmanager.data.local.TaskEntity
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class TaskListViewModel(
    private val container: AppContainer,
) : ViewModel() {

    private val selectedCategory = MutableStateFlow<TaskCategory?>(null)

    val tasks: StateFlow<List<TaskEntity>> = selectedCategory
        .flatMapLatest { category -> container.taskRepository.observeTasks(category) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    var currentCategory by mutableStateOf<TaskCategory?>(null)
        private set

    fun selectCategory(category: TaskCategory?) {
        currentCategory = category
        selectedCategory.value = category
    }

    fun toggleCompletion(task: TaskEntity) {
        viewModelScope.launch {
            container.taskRepository.setTaskCompleted(task, !task.isCompleted)
        }
    }

    fun deleteTask(task: TaskEntity) {
        viewModelScope.launch {
            container.taskRepository.deleteTask(task)
        }
    }
}