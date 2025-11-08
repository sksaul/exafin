package com.example.exafin.data.local

import android.content.Context
import androidx.room.Room

object DatabaseProvider {
    @Volatile
    private var INSTANCE: AppDatabase? = null

    fun get(context: Context): AppDatabase {
        return INSTANCE ?: synchronized(this) {
            INSTANCE ?: Room.databaseBuilder(
                context.applicationContext,
                AppDatabase::class.java,
                "exafin.db"
            )
                .fallbackToDestructiveMigration() // Simple for development; replace with proper Migrations later
                .build()
                .also { INSTANCE = it }
        }
    }
}
