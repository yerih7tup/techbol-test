package com.techbol.test.data.mapper

import com.techbol.test.data.remote.dto.UserDto
import com.techbol.test.domain.User

// Aquí conviertes el DTO de la capa de datos al modelo de la capa de dominio
fun UserDto.toDomainUser(): User {
    return User(
        id = this.id.toString(),
        name = this.name,
        email = this.email,
        phone = "", // El DTO no tiene teléfono
        city = "", // El DTO no tiene ciudad
        website = "", // El DTO no tiene sitio web
        company = "" // El DTO no tiene empresa
    )
}
