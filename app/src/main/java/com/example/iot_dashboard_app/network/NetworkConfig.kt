package com.example.iot_dashboard_app.network

import com.example.iot_dashboard_app.model.SensorData
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
interface ApiService {
    @GET("api/sensor")
    suspend fun getSensorData(): SensorData
}

object NetworkConfig {
    private const val BASE_URL = "http://10.144.204.35:4000/"

    fun getService(): ApiService {
        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}