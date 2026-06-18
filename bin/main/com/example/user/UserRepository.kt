package com.example.user

import org.springframework.stereotype.Repository
import java.util.UUID
import java.util.concurrent.ConcurrentHashMap

@Repository
class UserRepository {
    private val store = ConcurrentHashMap<UUID, User>()

    fun list(): List<User> = store.values.toList()

    fun get(id: UUID): User? = store[id]

    fun create(user: User): User {
        store[user.id] = user
        return user
    }

    fun update(user: User): User {
        store[user.id] = user
        return user
    }

    fun delete(id: UUID) {
        store.remove(id)
    }
}
