package com.techbol.test.data.repository

import com.techbol.test.data.local.database.UserDao
import com.techbol.test.data.mapper.toDomain
import com.techbol.test.data.mapper.toEntity
import com.techbol.test.data.remote.ApiService
import com.techbol.test.domain.User
import com.techbol.test.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UserRepositoryImpl @Inject constructor(
    private val apiService: ApiService,
    private val userDao: UserDao
) : UserRepository {

    override fun getUsers(): Flow<List<User>> {
        return userDao.getUsers()
            .map { entities -> entities.map { it.toDomain() } }
            .onEach { refreshUsers() } 
    }

    override fun getUserById(userId: String): Flow<User> {
        return userDao.getUserById(userId)
            .map { it.toDomain() }
            .onEach { refreshUser(userId) }
    }

    private suspend fun refreshUsers() {
        try {
            val remoteUsers = apiService.getUsers()
            val userEntities = remoteUsers.map { it.toEntity() }
            userDao.insertUsers(userEntities)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private suspend fun refreshUser(userId: String) {
        try {
            val remoteUser = apiService.getUserById(userId)
            userDao.insertUser(remoteUser.toEntity())
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}
