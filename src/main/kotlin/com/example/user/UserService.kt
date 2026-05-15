package com.example.user

import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service
import org.springframework.web.server.ResponseStatusException
import java.time.Instant
import java.util.UUID

@Service
class UserService(private val repository: UserRepository) {
    fun list(): List<User> = repository.list()

    fun get(id: UUID): User =
        repository.get(id) ?: throw ResponseStatusException(HttpStatus.NOT_FOUND, "User not found")

    fun create(request: CreateUserRequest): User {
        val user = User(
            id = UUID.randomUUID(),
            name = request.name,
            email = request.email,
            createdAt = Instant.now(),
            updatedAt = Instant.now()
        )
        return repository.create(user)
    }

    fun update(id: UUID, request: UpdateUserRequest): User {
        val existing = get(id)
        val updated = existing.copy(
            name = request.name ?: existing.name,
            email = request.email ?: existing.email,
            updatedAt = Instant.now()
        )
        return repository.update(updated)
    }

    fun delete(id: UUID) {
        get(id)
        repository.delete(id)
    }
}
