package com.example.smarttaskmanager.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.navArgument
import androidx.navigation.compose.rememberNavController
import com.example.smarttaskmanager.data.AppContainer
import com.example.smarttaskmanager.ui.screens.HomeScreen
import com.example.smarttaskmanager.ui.screens.SettingsScreen
import com.example.smarttaskmanager.ui.screens.SplashScreen
import com.example.smarttaskmanager.ui.screens.TaskDetailScreen
import com.example.smarttaskmanager.ui.screens.TaskFormScreen
import com.example.smarttaskmanager.viewmodel.SettingsViewModel
import com.example.smarttaskmanager.viewmodel.SettingsViewModelFactory
import com.example.smarttaskmanager.viewmodel.TaskDetailViewModel
import com.example.smarttaskmanager.viewmodel.TaskDetailViewModelFactory
import com.example.smarttaskmanager.viewmodel.TaskFormViewModel
import com.example.smarttaskmanager.viewmodel.TaskFormViewModelFactory
import com.example.smarttaskmanager.viewmodel.TaskListViewModel
import com.example.smarttaskmanager.viewmodel.TaskListViewModelFactory
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun AppNavGraph(
    container: AppContainer,
    initialTaskId: Long?,
    navController: NavHostController = rememberNavController(),
    onThemeChanged: (Boolean) -> Unit,
    onUserNameChanged: (String) -> Unit,
) {
    NavHost(
        navController = navController,
        startDestination = Routes.SPLASH,
    ) {
        composable(Routes.SPLASH) {
            SplashScreen(
                onFinished = {
                    val target = initialTaskId?.let { Routes.taskDetailRoute(it) } ?: Routes.HOME
                    navController.navigate(target) {
                        popUpTo(Routes.SPLASH) { inclusive = true }
                        launchSingleTop = true
                    }
                }
            )
        }

        composable(Routes.HOME) {
            val viewModel: TaskListViewModel = viewModel(
                factory = TaskListViewModelFactory(container)
            )

            HomeScreen(
                viewModel = viewModel,
                userName = container.userPreferences.userName,
                onAddTask = { navController.navigate(Routes.taskFormRoute()) },
                onOpenSettings = { navController.navigate(Routes.SETTINGS) },
                onTaskClick = { task -> navController.navigate(Routes.taskDetailRoute(task.id)) },
                onEditTask = { task -> navController.navigate(Routes.taskFormRoute(task.id)) },
                onCompleteToggle = { task -> viewModel.toggleCompletion(task) },
                onDeleteTask = { task -> viewModel.deleteTask(task) },
            )
        }

        composable(Routes.TASK_FORM) {
            val viewModel: TaskFormViewModel = viewModel(
                factory = TaskFormViewModelFactory(container, null)
            )

            TaskFormScreen(
                viewModel = viewModel,
                onNavigateBack = { navController.popBackStack() },
            )
        }

        composable(
            route = "${Routes.TASK_FORM}/{taskId}",
            arguments = listOf(navArgument("taskId") {
                type = NavType.LongType
                defaultValue = -1L
            })
        ) { backStackEntry ->
            val taskId = backStackEntry.arguments?.getLong("taskId")?.takeIf { it > 0L }
            val viewModel: TaskFormViewModel = viewModel(
                factory = TaskFormViewModelFactory(container, taskId)
            )

            TaskFormScreen(
                viewModel = viewModel,
                onNavigateBack = { navController.popBackStack() },
            )
        }

        composable(
            route = "${Routes.TASK_DETAIL}/{taskId}",
            arguments = listOf(navArgument("taskId") {
                type = NavType.LongType
            })
        ) { backStackEntry ->
            val taskId = backStackEntry.arguments?.getLong("taskId") ?: return@composable
            val viewModel: TaskDetailViewModel = viewModel(
                factory = TaskDetailViewModelFactory(container, taskId)
            )

            TaskDetailScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() },
                onEdit = { navController.navigate(Routes.taskFormRoute(taskId)) },
                onDeleted = { navController.popBackStack(Routes.HOME, false) },
                onOpenSettings = { navController.navigate(Routes.SETTINGS) },
            )
        }

        composable(Routes.SETTINGS) {
            val viewModel: SettingsViewModel = viewModel(
                factory = SettingsViewModelFactory(container)
            )

            SettingsScreen(
                viewModel = viewModel,
                onSaved = { name, darkTheme ->
                    onUserNameChanged(name)
                    onThemeChanged(darkTheme)
                    navController.popBackStack()
                },
                onBack = { navController.popBackStack() },
            )
        }
    }
}