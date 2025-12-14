package com.techbol.test.domain.usecase

import com.techbol.test.domain.User
import com.techbol.test.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow

open class GetUsersUseCase(private val userRepository: UserRepository) {
    open operator fun invoke(): Flow<List<User>> {
        return userRepository.getUsers()
    }
}
