package com.example.smartboxstorage.screens.home

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun HomeScreen(
    onNavigateToBoxes: () -> Unit,
    onNavigateToProfile: () -> Unit,
    onNavigateToNotifications: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Главный экран", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(32.dp))

        Button(onClick = onNavigateToBoxes, modifier = Modifier.fillMaxWidth()) {
            Text("Список боксов")
        }
        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = onNavigateToProfile, modifier = Modifier.fillMaxWidth()) {
            Text("Личный кабинет")
        }
        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = onNavigateToNotifications, modifier = Modifier.fillMaxWidth()) {
            Text("Уведомления")
        }
    }
}