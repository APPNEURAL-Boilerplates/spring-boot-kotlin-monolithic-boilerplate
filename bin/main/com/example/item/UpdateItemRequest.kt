package com.example.item

import java.math.BigDecimal

data class UpdateItemRequest(
    val name: String?,
    val description: String?,
    val price: BigDecimal?
)
