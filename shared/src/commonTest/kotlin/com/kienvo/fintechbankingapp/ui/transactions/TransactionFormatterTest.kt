package com.kienvo.fintechbankingapp.ui.transactions

import com.kienvo.fintechbankingapp.domain.model.Transaction
import com.kienvo.fintechbankingapp.domain.model.TransactionCategory
import com.kienvo.fintechbankingapp.domain.model.TransactionStatus
import com.kienvo.fintechbankingapp.domain.model.TransactionType
import kotlinx.datetime.TimeZone
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.time.Instant

class TransactionFormatterTest {

    private val formatter = TransactionFormatter(
        timeZone = TimeZone.of("Asia/Bangkok")
    )

    @Test
    fun incomeTransaction_hasPlusSignAndVndSymbol() {
        val transaction = createTransaction(
            amount = 2_500_000,
            type = TransactionType.INCOME,
            currencyCode = "VND"
        )

        val result = formatter.formatAmount(transaction)

        assertEquals("+2.500.000 ₫", result)
    }

    @Test
    fun expenseTransaction_hasMinusSignAndVndSymbol() {
        val transaction = createTransaction(
            amount = 75_000,
            type = TransactionType.EXPENSE,
            currencyCode = "VND"
        )

        val result = formatter.formatAmount(transaction)

        assertEquals("-75.000 ₫", result)
    }

    @Test
    fun nonVndCurrency_displaysCurrencyCode() {
        val transaction = createTransaction(
            amount = 100_000,
            type = TransactionType.EXPENSE,
            currencyCode = "USD"
        )

        val result = formatter.formatAmount(transaction)

        assertEquals("-100.000 USD", result)
    }

    @Test
    fun instant_isConvertedToConfiguredTimeZone() {
        val instant = Instant.parse("2026-07-27T01:42:00Z")

        val result = formatter.formatDateTime(instant)

        assertEquals("27/07/2026, 08:42", result)
    }

    @Test
    fun pendingStatus_isFormattedInVietnamese() {
        val result = formatter.formatStatus(
            TransactionStatus.PENDING
        )

        assertEquals("Đang xử lý", result)
    }

    private fun createTransaction(
        amount: Long,
        type: TransactionType,
        currencyCode: String
    ): Transaction {
        return Transaction(
            id = "transaction-1",
            title = "Test transaction",
            description = "Test description",
            amount = amount,
            currencyCode = currencyCode,
            type = type,
            category = TransactionCategory.OTHER,
            status = TransactionStatus.COMPLETED,
            occurredAt = Instant.parse("2026-07-27T01:42:00Z")
        )
    }
}