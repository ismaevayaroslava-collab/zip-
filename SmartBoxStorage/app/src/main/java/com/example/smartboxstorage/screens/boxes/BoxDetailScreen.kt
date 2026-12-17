package com.example.smartboxstorage.screens.boxes

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun BoxDetailScreen(
    boxId: Int,
    onBackClick: () -> Unit,
    onBookingClick: () -> Unit,
    onControlClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        TextButton(onClick = onBackClick) {
            Text("← Назад")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Бокс A-101",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(24.dp))

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Характеристики", style = MaterialTheme.typography.titleMedium)
                Spacer(modifier = Modifier.height(12.dp))
                Text("Тип: Для мотоциклов")
                Text("Площадь: 10 м²")
                Text("Макс. техника: 1 ед.")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Климат", style = MaterialTheme.typography.titleMedium)
                Spacer(modifier = Modifier.height(12.dp))
                Text("Температура: +5°C")
                Text("Влажность: 45%")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Стоимость", style = MaterialTheme.typography.titleMedium)
                Spacer(modifier = Modifier.height(12.dp))
                Text("Месяц: 5000 ₽")
                Text("Сезон (6 мес): 25000 ₽")
                Text("Год: 45000 ₽")
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = onBookingClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Забронировать")
        }

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedButton(
            onClick = onControlClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Управление боксом")
        }
    }
}