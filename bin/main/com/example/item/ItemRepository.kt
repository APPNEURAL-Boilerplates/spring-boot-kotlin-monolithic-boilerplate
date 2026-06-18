package com.example.item

import org.springframework.stereotype.Repository
import java.util.UUID
import java.util.concurrent.ConcurrentHashMap

@Repository
class ItemRepository {
    private val store = ConcurrentHashMap<UUID, Item>()

    fun list(): List<Item> = store.values.toList()

    fun get(id: UUID): Item? = store[id]

    fun create(item: Item): Item {
        store[item.id] = item
        return item
    }

    fun update(item: Item): Item {
        store[item.id] = item
        return item
    }

    fun delete(id: UUID) {
        store.remove(id)
    }
}
