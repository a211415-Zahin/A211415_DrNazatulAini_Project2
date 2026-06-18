package com.example.a211415_drnazatulaini_project2

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cart_items")
data class ProductData(
    @PrimaryKey
    val id: String = java.util.UUID.randomUUID().toString(),
    val name: String,
    val minPrice: Double = 0.0,
    val maxPrice: Double = 0.0
)
