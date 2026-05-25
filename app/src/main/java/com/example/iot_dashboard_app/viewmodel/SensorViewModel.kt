package com.example.iot_dashboard_app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.iot_dashboard_app.model.SensorData
import com.example.iot_dashboard_app.network.NetworkConfig
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class SensorViewModel : ViewModel() {

    private val _sensorData = MutableStateFlow<SensorData?>(null)
    val sensorData: StateFlow<SensorData?> = _sensorData

    init {
        startPolling()
    }

    private fun startPolling() {
        viewModelScope.launch {
            while (true) {
                try {
                    val response = NetworkConfig
                        .getService()
                        .getSensorData()

                    _sensorData.value = response

                } catch (e: Exception) {
                    e.printStackTrace()
                }

                delay(2000)
            }
        }
    }
}