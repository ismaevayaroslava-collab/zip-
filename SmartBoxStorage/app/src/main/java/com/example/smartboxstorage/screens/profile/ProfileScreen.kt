
package com.example.smartboxstorage.screens.profile

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

import com.example.smartboxstorage.data.Client
import com.example.smartboxstorage.data.Vehicle
import com.example.smartboxstorage.data.LeaseContract
import com.example.smartboxstorage.data.PaymentHistoryItem
import com.example.smartboxstorage.data.RetrofitClient

import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException
import java.math.RoundingMode

@Composable
fun ProfileScreen(
    clientId: Int,
    onBackClick: () -> Unit,
    onLogoutClick: () -> Unit
) {

    // Личные данные клиента
    var client by remember {
        mutableStateOf<Client?>(null)
    }

    var isLoading by remember {
        mutableStateOf(true)
    }

    var errorMessage by remember {
        mutableStateOf<String?>(null)
    }

    // Моя техника
    var vehicles by remember {
        mutableStateOf<List<Vehicle>>(emptyList())
    }

    var isVehiclesLoading by remember {
        mutableStateOf(true)
    }

    var vehiclesError by remember {
        mutableStateOf<String?>(null)
    }

    // Активные договоры
    var contracts by remember {
        mutableStateOf<List<LeaseContract>>(emptyList())
    }

    var isContractsLoading by remember {
        mutableStateOf(true)
    }

    var contractsError by remember {
        mutableStateOf<String?>(null)
    }

    // История платежей
    var payments by remember {
        mutableStateOf<List<PaymentHistoryItem>>(emptyList())
    }

    var isPaymentsLoading by remember {
        mutableStateOf(true)
    }

    var paymentsError by remember {
        mutableStateOf<String?>(null)
    }

    val scope = rememberCoroutineScope()

    // Загрузка истории платежей конкретного клиента
    suspend fun loadPayments() {

        try {
            isPaymentsLoading = true
            paymentsError = null

            payments = RetrofitClient.apiService
                .getPaymentsByClient(clientId)

        } catch (e: HttpException) {

            paymentsError = when (e.code()) {
                404 -> "История платежей не найдена."
                else -> "Ошибка загрузки истории платежей."
            }

            payments = emptyList()

        } catch (e: IOException) {

            paymentsError =
                "Не удалось подключиться к серверу."

            payments = emptyList()

        } catch (e: Exception) {

            paymentsError =
                "Не удалось загрузить историю платежей."

            payments = emptyList()

        } finally {
            isPaymentsLoading = false
        }
    }

    // Загрузка всех данных личного кабинета
    suspend fun loadProfileData() {

        try {
            isLoading = true
            errorMessage = null

            client = null

            // Получаем личные данные клиента
            client = RetrofitClient.apiService
                .getClientById(clientId)

        } catch (e: HttpException) {

            errorMessage = when (e.code()) {
                404 -> "Клиент не найден."
                else -> "Ошибка получения данных профиля."
            }

            return

        } catch (e: IOException) {

            errorMessage =
                "Не удалось подключиться к серверу."

            return

        } catch (e: Exception) {

            errorMessage =
                "Не удалось загрузить профиль."

            return

        } finally {
            isLoading = false
        }

        // Получаем технику именно этого клиента
        try {
            isVehiclesLoading = true
            vehiclesError = null

            vehicles = RetrofitClient.apiService
                .getVehiclesByClient(clientId)

        } catch (e: Exception) {

            vehiclesError =
                "Не удалось загрузить список техники."

            vehicles = emptyList()

        } finally {
            isVehiclesLoading = false
        }

        // Получаем активные договоры клиента
        try {
            isContractsLoading = true
            contractsError = null

            contracts = RetrofitClient.apiService
                .getActiveContractsByClient(clientId)

        } catch (e: Exception) {

            contractsError =
                "Не удалось загрузить договоры."

            contracts = emptyList()

        } finally {
            isContractsLoading = false
        }

        // Получаем историю платежей клиента
        loadPayments()
    }

    // Автоматическая загрузка при открытии профиля
    LaunchedEffect(clientId) {

        vehicles = emptyList()
        contracts = emptyList()
        payments = emptyList()

        isVehiclesLoading = true
        isContractsLoading = true
        isPaymentsLoading = true

        loadProfileData()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {

        TextButton(onClick = onBackClick) {
            Text("← Назад")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Личный кабинет",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Состояния загрузки и ошибки профиля
        if (isLoading) {

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(40.dp)
            ) {
                CircularProgressIndicator()
            }

        } else if (errorMessage != null) {

            Card(
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {

                    Text(
                        text = errorMessage!!,
                        color = MaterialTheme.colorScheme.error
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Button(
                        onClick = {
                            scope.launch {
                                loadProfileData()
                            }
                        }
                    ) {
                        Text("Повторить")
                    }
                }
            }

        } else {

            client?.let { profile ->

                // Личные данные клиента
                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp)
                    ) {

                        Text(
                            text = "Профиль",
                            style = MaterialTheme.typography.titleMedium
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        Text("Имя")

                        Text(
                            text = profile.fullName ?: "Не указано",
                            style = MaterialTheme.typography.bodyLarge
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        Text("Email")

                        Text(
                            text = profile.email
                                ?.takeIf { it.isNotBlank() }
                                ?: "Не указан"
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        Text("Телефон")

                        Text(
                            text = profile.phone
                                ?.takeIf { it.isNotBlank() }
                                ?: "Не указан"
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        Text("Адрес")

                        Text(
                            text = profile.address
                                ?.takeIf { it.isNotBlank() }
                                ?: "Не указан"
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Моя техника
                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp)
                    ) {

                        Text(
                            text = "Моя техника",
                            style = MaterialTheme.typography.titleMedium
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        when {
                            isVehiclesLoading -> {
                                CircularProgressIndicator()
                            }

                            vehiclesError != null -> {
                                Text(
                                    text = vehiclesError!!,
                                    color = MaterialTheme.colorScheme.error
                                )
                            }

                            vehicles.isEmpty() -> {
                                Text(
                                    text = "У вас пока нет добавленной техники.",
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }

                            else -> {
                                vehicles.forEach { vehicle ->

                                    Card(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(vertical = 6.dp),
                                        colors = CardDefaults.cardColors(
                                            containerColor = MaterialTheme
                                                .colorScheme.surfaceVariant
                                        )
                                    ) {
                                        Column(
                                            modifier = Modifier.padding(14.dp)
                                        ) {

                                            Text(
                                                text = "${vehicle.brand} ${vehicle.model}",
                                                style = MaterialTheme.typography.titleMedium
                                            )

                                            Spacer(modifier = Modifier.height(8.dp))

                                            Text(
                                                "Год выпуска: ${vehicle.year}"
                                            )

                                            Text(
                                                "Тип техники: ${
                                                    vehicle.vehicleType?.typeName
                                                        ?: "Не указан"
                                                }"
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Активные договоры
                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp)
                    ) {

                        Text(
                            text = "Активные договоры",
                            style = MaterialTheme.typography.titleMedium
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        when {
                            isContractsLoading -> {
                                CircularProgressIndicator()
                            }

                            contractsError != null -> {
                                Text(
                                    text = contractsError!!,
                                    color = MaterialTheme.colorScheme.error
                                )
                            }

                            contracts.isEmpty() -> {
                                Text(
                                    text = "У вас пока нет активных договоров.",
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }

                            else -> {
                                contracts.forEach { contract ->

                                    Card(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(vertical = 6.dp),
                                        colors = CardDefaults.cardColors(
                                            containerColor = MaterialTheme
                                                .colorScheme.surfaceVariant
                                        )
                                    ) {
                                        Column(
                                            modifier = Modifier.padding(14.dp)
                                        ) {

                                            Text(
                                                text = "Договор №${contract.contractId ?: "—"}",
                                                style = MaterialTheme.typography.titleMedium
                                            )

                                            Spacer(modifier = Modifier.height(8.dp))

                                            Text(
                                                "Номер бокса: ${
                                                    contract.box?.boxNumber ?: "Не указан"
                                                }"
                                            )

                                            Text(
                                                "Начало аренды: ${contract.startDate}"
                                            )

                                            Text(
                                                "Окончание аренды: ${
                                                    contract.endDate ?: "Не указано"
                                                }"
                                            )

                                            Text(
                                                "Срок аренды: ${
                                                    when (contract.rentalPeriod?.lowercase()) {
                                                        "month" -> "Месяц"
                                                        "season" -> "Сезон"
                                                        "year" -> "Год"
                                                        else -> contract.rentalPeriod ?: "Не указан"
                                                    }
                                                }"
                                            )

                                            Text(
                                                "Статус: ${
                                                    contract.status?.statusName ?: "Не указан"
                                                }"
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // История платежей
                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp)
                    ) {

                        Text(
                            text = "История платежей",
                            style = MaterialTheme.typography.titleMedium
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        when {

                            // Загрузка
                            isPaymentsLoading -> {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(16.dp)
                                ) {
                                    CircularProgressIndicator()
                                }
                            }

                            // Ошибка
                            paymentsError != null -> {

                                Text(
                                    text = paymentsError!!,
                                    color = MaterialTheme.colorScheme.error
                                )

                                Spacer(modifier = Modifier.height(12.dp))

                                Button(
                                    onClick = {
                                        scope.launch {
                                            loadPayments()
                                        }
                                    }
                                ) {
                                    Text("Повторить загрузку")
                                }
                            }

                            // Платежей пока нет
                            payments.isEmpty() -> {

                                Text(
                                    text = "История платежей пока пуста.",
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }

                            // Отображение реальных платежей
                            else -> {

                                payments.forEach { payment ->

                                    Card(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(vertical = 6.dp),
                                        colors = CardDefaults.cardColors(
                                            containerColor = MaterialTheme
                                                .colorScheme.surfaceVariant
                                        )
                                    ) {
                                        Column(
                                            modifier = Modifier.padding(14.dp)
                                        ) {

                                            Text(
                                                text = "Платёж №${payment.paymentId}",
                                                style = MaterialTheme.typography.titleMedium
                                            )

                                            Spacer(
                                                modifier = Modifier.height(8.dp)
                                            )

                                            Text(
                                                text = "Дата: ${
                                                    payment.paymentDate
                                                        ?.takeIf { it.isNotBlank() }
                                                        ?: "Не указана"
                                                }"
                                            )

                                            Text(
                                                text = "Сумма: ${
                                                    payment.amount
                                                        .setScale(
                                                            2,
                                                            RoundingMode.HALF_UP
                                                        )
                                                        .toPlainString()
                                                } ₽"
                                            )

                                            Text(
                                                text = "Способ оплаты: ${
                                                    payment.methodName
                                                        ?.takeIf { it.isNotBlank() }
                                                        ?: "Не указан"
                                                }"
                                            )

                                            Text(
                                                text = "Статус: ${
                                                    payment.statusName
                                                        ?.takeIf { it.isNotBlank() }
                                                        ?: "Не указан"
                                                }"
                                            )
                                        }
                                    }
                                }

                                Spacer(
                                    modifier = Modifier.height(8.dp)
                                )

                                OutlinedButton(
                                    onClick = {
                                        scope.launch {
                                            loadPayments()
                                        }
                                    },
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text("Обновить историю платежей")
                                }
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Выход из аккаунта
        Button(
            onClick = onLogoutClick,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.error
            )
        ) {
            Text("Выйти из аккаунта")
        }
    }
}
