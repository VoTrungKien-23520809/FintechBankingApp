package com.kienvo.fintechbankingapp.data.repository

import com.kienvo.fintechbankingapp.domain.model.Transaction
import com.kienvo.fintechbankingapp.domain.model.TransactionCategory
import com.kienvo.fintechbankingapp.domain.model.TransactionStatus
import com.kienvo.fintechbankingapp.domain.model.TransactionType
import com.kienvo.fintechbankingapp.domain.repository.TransactionRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlin.time.Duration.Companion.milliseconds
import kotlin.time.Instant

class FakeTransactionRepository : TransactionRepository {
    override fun observeTransactions(): Flow<List<Transaction>> = flow {
        delay(600.milliseconds)

        emit(mockTransactions)
    }

    private val mockTransactions = listOf(
        Transaction(
            id = "txn-001",
            title = "Highlands Coffee",
            description = "Thanh toán đồ uống",
            amount = 75_000L,
            currencyCode = "VND",
            type = TransactionType.EXPENSE,
            category = TransactionCategory.FOOD_AND_DRINK,
            status = TransactionStatus.COMPLETED,
            occurredAt = Instant.parse("2026-07-27T01:42:00Z")
        ),
        Transaction(
            id = "txn-002",
            title = "Nhận tiền từ An",
            description = "Chuyển tiền cá nhân",
            amount = 2_500_000L,
            currencyCode = "VND",
            type = TransactionType.INCOME,
            category = TransactionCategory.TRANSFER,
            status = TransactionStatus.COMPLETED,
            occurredAt = Instant.parse("2026-07-26T12:15:00Z")
        ),
        Transaction(
            id = "txn-003",
            title = "EVN",
            description = "Hóa đơn điện tháng 7",
            amount = 620_000L,
            currencyCode = "VND",
            type = TransactionType.EXPENSE,
            category = TransactionCategory.BILL,
            status = TransactionStatus.COMPLETED,
            occurredAt = Instant.parse("2026-07-24T07:30:00Z")
        ),
        Transaction(
            id = "txn-004",
            title = "Shopee",
            description = "Thanh toán đơn hàng",
            amount = 349_000L,
            currencyCode = "VND",
            type = TransactionType.EXPENSE,
            category = TransactionCategory.SHOPPING,
            status = TransactionStatus.PENDING,
            occurredAt = Instant.parse("2026-07-23T09:20:00Z")
        ),
        Transaction(
            id = "txn-005",
            title = "Lương tháng 7",
            description = "Công ty Fintech Việt Nam",
            amount = 18_500_000L,
            currencyCode = "VND",
            type = TransactionType.INCOME,
            category = TransactionCategory.OTHER,
            status = TransactionStatus.COMPLETED,
            occurredAt = Instant.parse("2026-07-20T02:00:00Z")
        )
    )
}










