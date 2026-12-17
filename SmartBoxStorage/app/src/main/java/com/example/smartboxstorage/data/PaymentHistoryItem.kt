package com.example.smartboxstorage.data

import java.math.BigDecimal

data class PaymentHistoryItem(
    val paymentId: Int,
    val paymentDate: String,
    val amount: BigDecimal,
    val methodName: String,
    val statusName: String
)