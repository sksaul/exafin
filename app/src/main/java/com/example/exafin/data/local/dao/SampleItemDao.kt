package com.example.exafin.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.exafin.data.local.entity.SampleItem
import kotlinx.coroutines.flow.Flow

@Dao
interface SampleItemDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(item: SampleItem): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(items: List<SampleItem>)

    @Update
    suspend fun update(item: SampleItem)

    @Delete
    suspend fun delete(item: SampleItem)

    @Query("DELETE FROM sample_items WHERE id = :id")
    suspend fun deleteById(id: Long)

    @Query("DELETE FROM sample_items")
    suspend fun clear()

    @Query("SELECT * FROM sample_items ORDER BY createdAt DESC")
    fun getAll(): Flow<List<SampleItem>>

    @Query("SELECT * FROM sample_items WHERE id = :id")
    fun getById(id: Long): Flow<SampleItem?>
}
