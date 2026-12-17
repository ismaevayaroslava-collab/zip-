package com.example.smartboxstorage.screens.booking

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun BookingScreen(
    boxId: Int,
    onBackClick: () -> Unit
) {
    var selectedPeriod by remember { mutableStateOf("Месяц") }
    val periods = listOf("Месяц", "Сезон (6 мес)", "Год")
    val prices = mapOf("Месяц" to "5000 ₽", "Сезон (6 мес)" to "25000 ₽", "Год" to "45000 ₽")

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
            text = "Бронирование бокса",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Выберите срок аренды:",
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(modifier = Modifier.height(12.dp))

        periods.forEach { period ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
            ) {
                RadioButton(
                    selected = selectedPeriod == period,
                    onClick = { selectedPeriod = period }
                )
                Spacer(modifier = Modifier.width(12.dp))
                Text("$period - ${prices[period]}")
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Итого к оплате:", style = MaterialTheme.typography.titleMedium)
                Text(
                    text = prices[selectedPeriod] ?: "",
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = { /* TODO: Оплата */ },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Оплатить и заключить договор")
        }
    }
}