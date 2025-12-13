/*
 * Copyright (C) 2022 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.techbol.test.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.techbol.test.ui.task.TaskItemScreen

@Composable
fun MainNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Screen.TaskListScreen.route) {
        composable(Screen.TaskListScreen.route) {
            TaskItemScreen(
                modifier = Modifier.padding(16.dp)
                // TODO: Si la pantalla de la lista necesita navegar a otra, 
                // puedes pasar el navController como parámetro aquí.
                // onTaskClick = { navController.navigate(Screen.TaskDetailScreen.createRoute(it.id)) }
            )
        }
        // Aquí puedes agregar más destinos de la misma manera
        // composable(Screen.TaskDetailScreen.route) { backStackEntry ->
        //     val taskId = backStackEntry.arguments?.getString("taskId")
        //     // TaskDetailScreen(taskId = taskId)
        // }
    }
}
