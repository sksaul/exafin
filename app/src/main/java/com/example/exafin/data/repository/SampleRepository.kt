package com.example.exafin.data.repository

import android.content.Context
import com.example.exafin.data.local.DatabaseProvider
import com.example.exafin.data.local.entity.SampleItem
import com.example.exafin.data.local.entity.Rental
import kotlinx.coroutines.flow.Flow

class SampleRepository private constructor(context: Context) {
    private val db = DatabaseProvider.get(context)
    private val dao = db.sampleItemDao()
    private val rentalDao = db.rentalDao()

    fun getAll(): Flow<List<SampleItem>> = dao.getAll()

    fun getById(id: Long): Flow<SampleItem?> = dao.getById(id)

    suspend fun add(id: Long, name: String): Long = dao.insert(SampleItem(id = id, name = name))

    suspend fun update(item: SampleItem) = dao.update(item)

    suspend fun delete(item: SampleItem) = dao.delete(item)

    suspend fun deleteById(id: Long) = dao.deleteById(id)

    suspend fun clear() = dao.clear()

    // Rentals
    fun getAllRentals(): Flow<List<Rental>> = rentalDao.getAll()

    suspend fun addRental(movieId: Long, movieName: String, renterName: String, rentedAt: Long): Long =
        rentalDao.insert(Rental(movieId = movieId, movieName = movieName, renterName = renterName, rentedAt = rentedAt))

    companion object {
        @Volatile private var INSTANCE: SampleRepository? = null
        fun getInstance(context: Context): SampleRepository =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: SampleRepository(context.applicationContext).also { INSTANCE = it }
            }
    }
}
