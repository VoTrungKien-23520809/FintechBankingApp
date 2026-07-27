package com.kienvo.fintechbankingapp.domain.model

import kotlin.time.Instant

data class Transaction(
    val id: String,
    val title: String,
    val description: String?,
    val amount: Long,
    val currencyCode: String,
    val type: TransactionType,
    val category: TransactionCategory,
    val status: TransactionStatus,
    val occurredAt: Instant
)

enum class TransactionType {
    INCOME,
    EXPENSE,
}

enum class TransactionCategory {
    FOOD_AND_DRINK,
    TRANSFER,
    BILL,
    SHOPPING,
    TRANSPORT,
    OTHER
}

enum class TransactionStatus {
    COMPLETED,
    PENDING,
    FAILED
}