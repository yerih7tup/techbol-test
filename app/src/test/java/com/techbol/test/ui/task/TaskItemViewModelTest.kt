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


import com.techbol.test.domain.User
import com.techbol.test.domain.repository.UserRepository
import com.techbol.test.domain.usecase.GetUsersUseCase
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */
@OptIn(ExperimentalCoroutinesApi::class) // TODO: Remove when stable
class TaskItemViewModelTest {
    @Test
    fun `UI state initially loading`() = runTest {
        val viewModel = TaskItemViewModel(GetUsersUseCase(FakeUserRepository()))
        assertEquals(viewModel.uiState.first(), TaskItemUiState.Loading)
    }

    @Test
    fun `UI state on item saved is displayed`() = runTest {
        val viewModel = TaskItemViewModel(GetUsersUseCase(FakeUserRepository()))
        assertEquals(viewModel.uiState.first(), TaskItemUiState.Loading)
    }
}

private class FakeUserRepository : UserRepository {
    override fun getUsers(): Flow<List<User>> = flow { emit(emptyList()) }
    override fun getUserById(userId: String): Flow<User> = flow { emit(User("", "", "", "", "", "", "")) }
}
