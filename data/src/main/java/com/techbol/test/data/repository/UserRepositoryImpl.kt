package com.techbol.test.data.repository

import com.techbol.test.data.mapper.toDomainUser
import com.techbol.test.data.remote.ApiService
import com.techbol.test.domain.User
import com.techbol.test.domain.repository.UserRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UserRepositoryImpl @Inject constructor(
    private val apiService: ApiService
) : UserRepository {

    override suspend fun getUsers(): List<User> {
        // Aquí tu lógica para obtener datos, por ejemplo, desde la API
        // y mapearlos al modelo de dominio.
        return apiService.getUsers().map { it.toDomainUser() }
    }
}
