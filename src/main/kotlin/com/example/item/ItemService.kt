package com.example.item

import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service
import org.springframework.web.server.ResponseStatusException
import java.time.Instant
import java.util.UUID

@Service
class ItemService(private val repository: ItemRepository) {
    fun list(): List<Item> = repository.list()

    fun get(id: UUID): Item =
        repository.get(id) ?: throw ResponseStatusException(HttpStatus.NOT_FOUND, "Item not found")

    fun create(request: CreateItemRequest): Item {
        val item = Item(
            id = UUID.randomUUID(),
            name = request.name,
            description = request.description,
            price = request.price,
            createdAt = Instant.now(),
            updatedAt = Instant.now()
        )
        return repository.create(item)
    }

    fun update(id: UUID, request: UpdateItemRequest): Item {
        val existing = get(id)
        val updated = existing.copy(
            name = request.name ?: existing.name,
            description = request.description ?: existing.description,
            price = request.price ?: existing.price,
            updatedAt = Instant.now()
        )
        return repository.update(updated)
    }

    fun delete(id: UUID) {
        get(id)
        repository.delete(id)
    }
}
