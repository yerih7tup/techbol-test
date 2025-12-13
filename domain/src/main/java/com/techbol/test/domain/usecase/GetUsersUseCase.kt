package com.techbol.test.domain.usecase

import com.techbol.test.domain.User
import com.techbol.test.domain.repository.UserRepository

class GetUsersUseCase(private val userRepository: UserRepository) {
    suspend operator fun invoke(): List<User> {
        return userRepository.getUsers()
    }
}
