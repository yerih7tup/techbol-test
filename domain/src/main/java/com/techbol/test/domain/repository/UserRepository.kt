package com.techbol.test.domain.repository

import com.techbol.test.domain.User

interface UserRepository {
    suspend fun getUsers(): List<User>
}
