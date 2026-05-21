package com.example.smarttaskmanager.ui

import android.app.Activity
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.smarttaskmanager.SmartTaskManagerApplication
import com.example.smarttaskmanager.navigation.AppNavGraph
import com.example.smarttaskmanager.ui.theme.SmartTaskManagerTheme

@Composable
fun SmartTaskManagerApp(
    activity: Activity,
    initialTaskId: Long?,
) {
    val container = (activity.application as SmartTaskManagerApplication).container
    var darkTheme by remember { mutableStateOf(container.userPreferences.darkTheme) }
    var userName by remember { mutableStateOf(container.userPreferences.userName) }

    SmartTaskManagerTheme(darkTheme = darkTheme) {
        AppNavGraph(
            container = container,
            initialTaskId = initialTaskId,
            onThemeChanged = { newTheme ->
                darkTheme = newTheme
            },
            onUserNameChanged = { newUserName ->
                userName = newUserName
            },
        )
    }
}