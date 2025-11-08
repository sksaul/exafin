package com.example.exafin.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.exafin.data.local.dao.SampleItemDao
import com.example.exafin.data.local.dao.RentalDao
import com.example.exafin.data.local.entity.SampleItem
import com.example.exafin.data.local.entity.Rental

@Database(
    entities = [SampleItem::class, Rental::class],
    version = 3,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun sampleItemDao(): SampleItemDao
    abstract fun rentalDao(): RentalDao
}
