package com.example.iot_dashboard_app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.iot_dashboard_app.ui.components.SensorCardItem
import com.example.iot_dashboard_app.ui.theme.Blue500
import com.example.iot_dashboard_app.ui.theme.Gray400
import com.example.iot_dashboard_app.ui.theme.Red500
import com.example.iot_dashboard_app.ui.theme.Slate900
import com.example.iot_dashboard_app.viewmodel.SensorViewModel

@Composable
fun DashboardScreen(
    viewModel: SensorViewModel = viewModel()
) {
    val dataSensor by viewModel.sensorData.collectAsState()

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Slate900
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(
                modifier = Modifier.height(32.dp)
            )

            Text(
                text = "Dashboard IoT Pintar",
                color = Color.White,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(
                modifier = Modifier.height(40.dp)
            )

            if (dataSensor != null) {

                SensorCardItem(
                    label = "Suhu Udara",
                    value = "${dataSensor?.temperature} °C",
                    accentColor = Red500
                )

                Spacer(
                    modifier = Modifier.height(24.dp)
                )

                SensorCardItem(
                    label = "Kelembaban",
                    value = "${dataSensor?.humidity} %",
                    accentColor = Blue500
                )

                Spacer(
                    modifier = Modifier.height(32.dp)
                )

                Text(
                    text = "Update: ${dataSensor?.createdAt}",
                    fontSize = 12.sp,
                    color = Gray400
                )

            } else {

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    CircularProgressIndicator(
                        color = Color.White
                    )

                    Spacer(
                        modifier = Modifier.height(16.dp)
                    )

                    Text(
                        text = "Menghubungkan ke Server...",
                        color = Gray400
                    )
                }
            }
        }
    }
}