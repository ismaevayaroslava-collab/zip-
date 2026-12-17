package com.example.smartboxstorage.data



// Модель бокса
data class StorageBox(
    val boxId: Int? = null,
    val boxNumber: String = "",
    val boxType: String = "",
    val area: Double = 0.0,
    val maxVehicles: Int = 0,
    val pricePerMonth: Double = 0.0,
    val pricePerSeason: Double = 0.0,
    val pricePerYear: Double = 0.0,
    val currentTemperature: Double? = null,
    val currentHumidity: Int? = null,
    val targetTemperature: Double? = null,
    val doorStatus: String? = null,
    val hasCamera: Boolean? = null,
    val status: BoxStatus? = null,
    val tariff: Tariff? = null,
    val vehicleType: VehicleType? = null
)

// Модель статуса бокса
data class BoxStatus(
    val statusId: Int? = null,
    val statusName: String = ""
)

// Модель тарифа
data class Tariff(
    val tariffId: Int? = null,
    val tariffName: String = "",
    val monthlyPrice: Double = 0.0,
    val description: String? = null
)

// Модель типа техники
data class VehicleType(
    val typeId: Int? = null,
    val typeName: String = "",
    val minStorageArea: Double = 0.0,
    val storageNotes: String? = null
)

// Модель договора
data class LeaseContract(
    val contractId: Int? = null,
    val startDate: String = "",
    val endDate: String? = null,
    val rentalPeriod: String = "",
    val totalPrice: Double = 0.0,
    val accessCode: String? = null,
    val autoRenewal: Boolean? = null,
    val status: ContractStatus? = null,
    val vehicle: Vehicle? = null,
    val box: StorageBox? = null
)

// Модель статуса договора
data class ContractStatus(
    val statusId: Int? = null,
    val statusName: String = ""
)

// Модель техники
data class Vehicle(
    val vehicleId: Int? = null,
    val brand: String = "",
    val model: String = "",
    val dimensions: String = "",
    val weight: Int = 0,
    val year: Int = 0,
    val client: Client? = null,
    val vehicleType: VehicleType? = null
)

// Модель уведомления
data class Notification(
    val notificationId: Int? = null,
    val title: String = "",
    val message: String = "",
    val notificationType: String = "",
    val isRead: Boolean? = null,
    val client: Client? = null
)

// Модель события бокса
data class BoxEvent(
    val eventId: Int? = null,
    val eventType: String = "",
    val eventDescription: String? = null,
    val eventTime: String? = null,
    val box: StorageBox? = null
)

// Модель платежа
data class Payment(
    val paymentId: Int? = null,
    val paymentDate: String = "",
    val amount: Double = 0.0,
    val transactionId: String? = null,
    val method: PaymentMethod? = null,
    val contract: LeaseContract? = null
)

// Модель способа оплаты
data class PaymentMethod(
    val methodId: Int? = null,
    val methodName: String = ""
)