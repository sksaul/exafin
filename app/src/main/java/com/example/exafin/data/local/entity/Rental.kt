package com.example.exafin.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "rentals")
data class Rental(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val movieId: Long,
    val movieName: String,
    val renterName: String,
    val rentedAt: Long
)
