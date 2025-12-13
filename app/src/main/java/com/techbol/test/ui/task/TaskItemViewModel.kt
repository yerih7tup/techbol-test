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

package com.techbol.test.ui.task

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.techbol.test.domain.User
import com.techbol.test.domain.usecase.GetUsersUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

// TODO: This ViewModel and file should be renamed to UserListViewModel to better reflect its purpose.
@HiltViewModel
class TaskItemViewModel @Inject constructor(
    private val getUsersUseCase: GetUsersUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<TaskItemUiState>(TaskItemUiState.Loading)
    val uiState: StateFlow<TaskItemUiState> = _uiState

    init {
        loadUsers()
    }

    private fun loadUsers() {
        viewModelScope.launch {
            _uiState.value = TaskItemUiState.Loading
            try {
                // Invoke the use case to get the list of users
                val users = getUsersUseCase()
                _uiState.value = TaskItemUiState.Success(users)
            } catch (e: Exception) {
                _uiState.value = TaskItemUiState.Error(e)
            }
        }
    }
}

// This UI state now represents the state for a list of users.
sealed interface TaskItemUiState {
    object Loading : TaskItemUiState
    data class Error(val throwable: Throwable) : TaskItemUiState
    data class Success(val data: List<User>) : TaskItemUiState
}
