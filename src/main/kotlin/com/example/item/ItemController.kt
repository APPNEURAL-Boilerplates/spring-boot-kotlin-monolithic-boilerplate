package com.example.item

import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import java.util.UUID

@RestController
@RequestMapping("/api/v1/items")
class ItemController(private val service: ItemService) {

    @GetMapping
    fun list(): Map<String, Any> = mapOf("ok" to true, "data" to mapOf("items" to service.list()))

    @PostMapping
    fun create(@RequestBody request: CreateItemRequest): ResponseEntity<Map<String, Any>> {
        val created = service.create(request)
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(mapOf("ok" to true, "data" to mapOf("item" to created)))
    }

    @GetMapping("/{id}")
    fun get(@PathVariable id: UUID): Map<String, Any> {
        val item = service.get(id)
        return mapOf("ok" to true, "data" to mapOf("item" to item))
    }

    @PatchMapping("/{id}")
    fun update(@PathVariable id: UUID, @RequestBody request: UpdateItemRequest): Map<String, Any> {
        val updated = service.update(id, request)
        return mapOf("ok" to true, "data" to mapOf("item" to updated))
    }

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: UUID): ResponseEntity<Void> {
        service.delete(id)
        return ResponseEntity.noContent().build()
    }
}
