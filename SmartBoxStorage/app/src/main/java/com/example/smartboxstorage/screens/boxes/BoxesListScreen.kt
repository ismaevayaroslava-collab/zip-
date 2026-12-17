package com.example.smartboxstorage.screens.boxes

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

data class BoxItem(
    val id: Int,
    val number: String,
    val type: String,
    val area: String,
    val price: String,
    val status: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BoxesListScreen(
    onBackClick: () -> Unit,
    onBoxClick: (Int) -> Unit
) {
    val boxes = listOf(
        BoxItem(1, "A-101", "Мотоцикл", "10 м²", "5000 ₽/мес", "Свободен"),
        BoxItem(2, "A-102", "Квадроцикл", "15 м²", "7000 ₽/мес", "Свободен"),
        BoxItem(3, "B-201", "Снегоход", "12 м²", "6000 ₽/мес", "Занят"),
        BoxItem(4, "B-202", "Универсальный", "20 м²", "9000 ₽/мес", "Свободен"),
        BoxItem(5, "C-301", "Мотоцикл", "10 м²", "5000 ₽/мес", "Свободен")
    )

    Column(modifier = Modifier.fillMaxSize()) {
        TopAppBar(
            title = { Text("Список боксов") },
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
            items(boxes) { box ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = { onBoxClick(box.id) }
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "Бокс ${box.number}",
                            style = MaterialTheme.typography.titleMedium
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("Тип: ${box.type}")
                        Text("Площадь: ${box.area}")
                        Text("Цена: ${box.price}")
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = box.status,
                            color = if (box.status == "Свободен")
                                MaterialTheme.colorScheme.primary
                            else
                                MaterialTheme.colorScheme.error
                        )
                    }
                }
            }
        }
    }
}