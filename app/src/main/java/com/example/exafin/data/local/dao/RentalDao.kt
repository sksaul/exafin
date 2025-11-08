package com.example.exafin.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.exafin.data.local.entity.Rental
import kotlinx.coroutines.flow.Flow

@Dao
interface RentalDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(rental: Rental): Long

    @Query("SELECT * FROM rentals ORDER BY rentedAt DESC")
    fun getAll(): Flow<List<Rental>>
}
