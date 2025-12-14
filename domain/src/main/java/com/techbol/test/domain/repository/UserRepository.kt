package com.techbol.test.domain.repository

import com.techbol.test.domain.User
import kotlinx.coroutines.flow.Flow

interface UserRepository {
    fun getUsers(): Flow<List<User>>
    fun getUserById(userId: String): Flow<User>
}
