package com.example.demoapp.service.database

import androidx.room.Database
import androidx.room.RoomDatabase


@Database(
    entities = [ObjectEntity::class],
    version = 1,
    exportSchema = false
)
abstract class ObjectDatabase : RoomDatabase() {
    abstract fun objectDao(): ObjectDao
}