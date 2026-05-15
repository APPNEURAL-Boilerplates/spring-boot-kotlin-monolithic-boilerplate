package com.example.item

import java.math.BigDecimal
import java.time.Instant
import java.util.UUID

data class Item(
    val id: UUID,
    val name: String,
    val description: String?,
    val price: BigDecimal,
    val createdAt: Instant,
    val updatedAt: Instant
)
