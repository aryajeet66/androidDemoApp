package com.example.demoapp.service.api

import com.example.demoapp.model.UserData
import retrofit2.http.GET

interface CommonApiInterface {
    @GET("objects")//only put endpoint not base url
    suspend fun getObjects(): List<UserData>
}