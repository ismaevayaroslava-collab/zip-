package com.example.smartboxstorage.screens.control

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun BoxControlScreen(
    boxId: Int,
    onBackClick: () -> Unit
) {
    var doorStatus by remember { mutableStateOf("Закрыта") }
    var targetTemp by remember { mutableStateOf(5f) }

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
            text = "Управление боксом A-101",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(24.dp))

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Климат-контроль", style = MaterialTheme.typography.titleMedium)
                Spacer(modifier = Modifier.height(12.dp))
                Text("Текущая температура: +5°C")
                Text("Текущая влажность: 45%")
                Spacer(modifier = Modifier.height(12.dp))
                Text("Целевая температура: $targetTemp°C")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Статус двери", style = MaterialTheme.typography.titleMedium)
                Spacer(modifier = Modifier.height(12.dp))
                Text("Дверь: $doorStatus")
                Spacer(modifier = Modifier.height(12.dp))
                Button(
                    onClick = {
                        doorStatus = if (doorStatus == "Закрыта") "Открыта" else "Закрыта"
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(if (doorStatus == "Закрыта") "Открыть дверь" else "Закрыть дверь")
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("События камеры", style = MaterialTheme.typography.titleMedium)
                Spacer(modifier = Modifier.height(12.dp))
                Text("• 14:02 - Дверь открыта")
                Text("• 14:35 - Дверь закрыта")
                Text("• 18:30 - Зафиксировано движение")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Погода в горах", style = MaterialTheme.typography.titleMedium)
                Spacer(modifier = Modifier.height(12.dp))
                Text("Температура: -5°C")
                Text("Условия: Снег")
                Text("Ветер: 15 м/с")
            }
        }
    }
}