
package com.example.smartboxstorage.data

import retrofit2.http.*

interface ApiService {

    // Клиенты

    @GET("api/clients")
    suspend fun getAllClients(): List<Client>

    @GET("api/clients/{id}")
    suspend fun getClientById(
        @Path("id") id: Int
    ): Client

    @POST("api/clients/register")
    suspend fun registerClient(
        @Body request: RegisterRequest
    ): Client

    @POST("api/clients/login")
    suspend fun loginClient(
        @Body loginRequest: LoginRequest
    ): Client

    // Боксы

    @GET("api/boxes")
    suspend fun getAllBoxes(): List<StorageBox>

    @GET("api/boxes/{id}")
    suspend fun getBoxById(
        @Path("id") id: Int
    ): StorageBox

    @GET("api/boxes/available")
    suspend fun getAvailableBoxes(): List<StorageBox>

    @GET("api/boxes/type/{boxType}")
    suspend fun getBoxesByType(
        @Path("boxType") boxType: String
    ): List<StorageBox>

    // Техника клиента

    @GET("api/vehicles/client/{clientId}")
    suspend fun getVehiclesByClient(
        @Path("clientId") clientId: Int
    ): List<Vehicle>

    // Договоры

    @GET("api/contracts")
    suspend fun getAllContracts(): List<LeaseContract>

    @GET("api/contracts/{id}")
    suspend fun getContractById(
        @Path("id") id: Int
    ): LeaseContract

    @GET("api/contracts/client/{clientId}/active")
    suspend fun getActiveContractsByClient(
        @Path("clientId") clientId: Int
    ): List<LeaseContract>

    @POST("api/contracts")
    suspend fun createContract(
        @Body contract: LeaseContract
    ): LeaseContract

    // История платежей

    @GET("api/payments/client/{clientId}")
    suspend fun getPaymentsByClient(
        @Path("clientId") clientId: Int
    ): List<PaymentHistoryItem>

    // Уведомления

    @GET("api/notifications")
    suspend fun getAllNotifications(): List<Notification>

    @GET("api/notifications/client/{clientId}")
    suspend fun getNotificationsByClient(
        @Path("clientId") clientId: Int
    ): List<Notification>

    @GET("api/notifications/client/{clientId}/unread")
    suspend fun getUnreadNotifications(
        @Path("clientId") clientId: Int
    ): List<Notification>

    // События бокса

    @GET("api/events")
    suspend fun getAllEvents(): List<BoxEvent>

    @GET("api/events/box/{boxId}")
    suspend fun getEventsByBox(
        @Path("boxId") boxId: Int
    ): List<BoxEvent>

    @GET("api/events/box/{boxId}/recent")
    suspend fun getRecentEvents(
        @Path("boxId") boxId: Int
    ): List<BoxEvent>
}

data class LoginRequest(
    val email: String,
    val password: String
)
