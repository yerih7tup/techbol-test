package com.techbol.test.data.remote

import com.techbol.test.data.remote.dto.UserDto
import retrofit2.http.GET

// Aquí defines tu interfaz de Retrofit
interface ApiService {
    @GET("users")
    suspend fun getUsers(): List<UserDto>
}
