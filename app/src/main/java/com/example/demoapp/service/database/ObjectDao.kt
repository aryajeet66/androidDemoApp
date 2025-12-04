package com.example.demoapp.service.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface ObjectDao {
    @Query("select * from objects")
    fun getAllObjects(): Flow<List<ObjectEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllObjects(list: List<ObjectEntity>)//explain why suspend fuction

    @Query("delete from objects")
    suspend fun clearObjects()
}