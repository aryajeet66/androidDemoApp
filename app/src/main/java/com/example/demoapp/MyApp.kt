package com.example.demoapp

import android.app.Application
import androidx.room.Room
import com.example.demoapp.service.database.ObjectDatabase

class MyApp : Application() {

    companion object {
        lateinit var db: ObjectDatabase
    }

    override fun onCreate() {
        super.onCreate()
        db = Room.databaseBuilder(
            this,
            ObjectDatabase::class.java,
            "object_db"
        ).build()
    }
}