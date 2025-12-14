package com.techbol.test.ui.user_detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.techbol.test.domain.User
import com.techbol.test.domain.usecase.GetUserByIdUseCase
import com.techbol.test.ui.task.TaskItemUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class UserDetailViewModel @Inject constructor(
    getUserByIdUseCase: GetUserByIdUseCase,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val userId: String? = savedStateHandle.get<String>("userId")

    val uiState: StateFlow<TaskItemUiState> = if (userId != null) {
        getUserByIdUseCase(userId)
            .map<User, TaskItemUiState> { user -> TaskItemUiState.Success(listOf(user)) }
            .catch { e -> emit(TaskItemUiState.Error(e)) }
    } else {
        flowOf(TaskItemUiState.Error(IllegalArgumentException("User ID not found")))
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = TaskItemUiState.Loading
    )
}
