package com.example.common

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController

@RestController
class RootController {

    @GetMapping("/")
    fun index(): Map<String, Any> = mapOf(
        "ok" to true,
        "data" to mapOf("message" to "Spring Boot Kotlin Monolithic Boilerplate")
    )
}
