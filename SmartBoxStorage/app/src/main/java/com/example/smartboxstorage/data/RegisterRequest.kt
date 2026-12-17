package com.example.smartboxstorage.data

data class RegisterRequest(
    val fullName: String,
    val phone: String,
    val email: String,
    val address: String?,
    val passportData: String,
    val password: String
)