package com.example.demoapp.service.api

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitObject {
    private const val baseURL = "https://api.restful-api.dev/"
    private val okHttp = okhttp3.OkHttpClient.Builder().build()

    val api: CommonApiInterface = Retrofit.Builder()
        .baseUrl(baseURL)
        .client(okHttp)
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(CommonApiInterface::class.java)
}