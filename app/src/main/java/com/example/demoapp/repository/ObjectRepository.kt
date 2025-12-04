package com.example.demoapp.repository

import com.example.demoapp.service.api.CommonApiInterface
import com.example.demoapp.service.database.ObjectDao
import com.example.demoapp.service.database.entityForDb
import com.example.demoapp.service.database.userDataFromDb
import kotlinx.coroutines.flow.map

class ObjectRepository(
    private val api: CommonApiInterface,
    private val dao: ObjectDao
) {
    val objects = dao.getAllObjects().map {list ->
        list.map{it.userDataFromDb()}//convert data from db to api
    }

    suspend fun refreshObjects(){
        try {
            val remoteData = api.getObjects()
            val entityData = remoteData.map { it.entityForDb() }//convert data from api to db
            dao.clearObjects()
            dao.insertAllObjects(entityData)//caching the data here
        } catch (e: Exception){
            e.printStackTrace()
        }
    }
}