package com.example.smartboxstorage.screens.notifications

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

data class NotificationItem(
    val id: Int,
    val title: String,
    val message: String,
    val time: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotificationsScreen(
    onBackClick: () -> Unit
) {
    val notifications = listOf(
        NotificationItem(1, "Списание оплаты", "Завтра будет списано 5000 ₽ за аренду бокса A-101", "10:00"),
        NotificationItem(2, "Погода в горах", "Завтра ожидается снег, температура -5°C. Рекомендуем проверить климат в боксе.", "09:00"),
        NotificationItem(3, "Событие камеры", "В боксе A-101 зафиксировано движение", "Вчера"),
        NotificationItem(4, "Договор продлён", "Ваш договор аренды продлён автоматически", "01.10.2026")
    )

    Column(modifier = Modifier.fillMaxSize()) {
        TopAppBar(
            title = { Text("Уведомления") },
            navigationIcon = {
                TextButton(onClick = onBackClick) {
                    Text("← Назад")
                }
            }
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(notifications) { notification ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = notification.title,
                                style = MaterialTheme.typography.titleMedium
                            )
                            Text(
                                text = notification.time,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(notification.message)
                    }
                }
            }
        }
    }
}