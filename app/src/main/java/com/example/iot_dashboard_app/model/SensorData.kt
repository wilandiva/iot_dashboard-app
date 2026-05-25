package com.example.iot_dashboard_app.model

data class SensorData(
    val id: Int,
    val temperature: Float,
    val humidity: Float,
    val createdAt: String )