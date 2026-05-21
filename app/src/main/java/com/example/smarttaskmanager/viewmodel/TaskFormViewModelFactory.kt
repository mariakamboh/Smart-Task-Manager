package com.example.smarttaskmanager.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.smarttaskmanager.data.AppContainer

class TaskFormViewModelFactory(
    private val container: AppContainer,
    private val taskId: Long?,
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(TaskFormViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return TaskFormViewModel(container, taskId) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}