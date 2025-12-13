package com.techbol.test.ui.task

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.techbol.test.domain.User
import com.techbol.test.domain.usecase.GetUsersUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class TaskItemViewModel @Inject constructor(
    getUsersUseCase: GetUsersUseCase // Inyectamos el caso de uso
) : ViewModel() {

    // Convertimos el Flow "frío" del caso de uso en un StateFlow "caliente"
    // que la UI puede observar de forma segura y eficiente.
    val uiState: StateFlow<TaskItemUiState> = getUsersUseCase()
        .map { users -> TaskItemUiState.Success(users) as TaskItemUiState }
        .catch { e -> emit(TaskItemUiState.Error(e)) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = TaskItemUiState.Loading
        )
}

sealed interface TaskItemUiState {
    object Loading : TaskItemUiState
    data class Error(val throwable: Throwable) : TaskItemUiState
    data class Success(val data: List<User>) : TaskItemUiState
}
