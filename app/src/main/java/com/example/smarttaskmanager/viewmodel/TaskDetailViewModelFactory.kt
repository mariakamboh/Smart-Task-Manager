package com.example.smarttaskmanager.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.smarttaskmanager.data.AppContainer

class TaskDetailViewModelFactory(
    private val container: AppContainer,
    private val taskId: Long,
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(TaskDetailViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return TaskDetailViewModel(container, taskId) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}