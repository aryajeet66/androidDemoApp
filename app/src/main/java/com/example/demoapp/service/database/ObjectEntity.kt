package com.example.demoapp.service.database

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.demoapp.model.UserData
import com.google.gson.Gson


@Entity(tableName = "objects")
data class ObjectEntity(
    @PrimaryKey val id: String,
    val name: String? = "",
    val data: String
)

fun UserData.entityForDb(): ObjectEntity {
    return ObjectEntity(
        id = id.toString(),
        name = name,
        data = Gson().toJson(data)
    )
}

fun ObjectEntity.userDataFromDb(): UserData {
    return UserData(
        id = id.toInt(),
        name = name,
        data = Gson().fromJson(data, UserData.Data::class.java)
    )
}