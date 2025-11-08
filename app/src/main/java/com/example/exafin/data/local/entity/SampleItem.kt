package com.example.exafin.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "sample_items")
data class SampleItem(
    @PrimaryKey(autoGenerate = false) val id: Long,
    val name: String,
    val createdAt: Long = System.currentTimeMillis()
)
