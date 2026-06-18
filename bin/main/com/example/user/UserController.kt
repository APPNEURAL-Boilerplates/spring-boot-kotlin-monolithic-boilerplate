package com.example.user

import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import java.util.UUID

@RestController
@RequestMapping("/api/v1/users")
class UserController(private val service: UserService) {

    @GetMapping
    fun list(): Map<String, Any> = mapOf("ok" to true, "data" to mapOf("users" to service.list()))

    @PostMapping
    fun create(@RequestBody request: CreateUserRequest): ResponseEntity<Map<String, Any>> {
        val created = service.create(request)
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(mapOf("ok" to true, "data" to mapOf("user" to created)))
    }

    @GetMapping("/{id}")
    fun get(@PathVariable id: UUID): Map<String, Any> {
        val user = service.get(id)
        return mapOf("ok" to true, "data" to mapOf("user" to user))
    }

    @PatchMapping("/{id}")
    fun update(@PathVariable id: UUID, @RequestBody request: UpdateUserRequest): Map<String, Any> {
        val updated = service.update(id, request)
        return mapOf("ok" to true, "data" to mapOf("user" to updated))
    }

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: UUID): ResponseEntity<Void> {
        service.delete(id)
        return ResponseEntity.noContent().build()
    }
}
