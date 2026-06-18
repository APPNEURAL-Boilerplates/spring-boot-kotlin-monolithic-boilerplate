package com.example.item

import java.math.BigDecimal

data class CreateItemRequest(
    val name: String,
    val description: String?,
    val price: BigDecimal
)
