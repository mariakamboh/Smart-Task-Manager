package com.example.smarttaskmanager.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.smarttaskmanager.data.AppContainer

class SettingsViewModel(
    private val container: AppContainer,
) : ViewModel() {

    var userName by mutableStateOf(container.userPreferences.userName)
        private set

    var darkTheme by mutableStateOf(container.userPreferences.darkTheme)
        private set

    fun updateUserName(value: String) {
        userName = value
    }

    fun updateDarkTheme(value: Boolean) {
        darkTheme = value
    }

    fun save() {
        container.userPreferences.userName = userName
        container.userPreferences.darkTheme = darkTheme
    }
}