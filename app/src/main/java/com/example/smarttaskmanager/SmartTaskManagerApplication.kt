package com.example.smarttaskmanager

import android.app.Application
import com.example.smarttaskmanager.data.AppContainer
import com.example.smarttaskmanager.data.reminder.NotificationHelper

class SmartTaskManagerApplication : Application() {

    val container: AppContainer by lazy {
        AppContainer(this)
    }

    override fun onCreate() {
        super.onCreate()
        NotificationHelper.createChannels(this)
    }
}