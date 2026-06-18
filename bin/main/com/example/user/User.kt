package com.example.user

import java.time.Instant
import java.util.UUID

data class User(
    val id: UUID,
    val name: String,
    val email: String,
    val createdAt: Instant,
    val updatedAt: Instant
)
