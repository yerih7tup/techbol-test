package com.techbol.test.data.mapper

import com.techbol.test.data.local.database.UserEntity
import com.techbol.test.data.remote.dto.UserDto
import com.techbol.test.domain.User

// DTO de red a Entidad de base de datos
fun UserDto.toEntity(): UserEntity {
    return UserEntity(
        id = this.id.toString(),
        name = this.name,
        email = this.email,
        // Asumimos que el DTO no proporciona estos campos, los dejamos vacíos
        phone = "",
        city = "",
        website = "",
        company = ""
    )
}

// Entidad de base de datos a Modelo de dominio
fun UserEntity.toDomain(): User {
    return User(
        id = this.id,
        name = this.name,
        email = this.email,
        phone = this.phone,
        city = this.city,
        website = this.website,
        company = this.company
    )
}

// DTO de red a Modelo de dominio (puede seguir siendo útil para vistas previas o casos de uso simples)
fun UserDto.toDomainUser(): User {
    return User(
        id = this.id.toString(),
        name = this.name,
        email = this.email,
        phone = "",
        city = "",
        website = "",
        company = ""
    )
}
