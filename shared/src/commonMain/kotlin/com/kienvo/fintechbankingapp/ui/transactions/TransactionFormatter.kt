package com.kienvo.fintechbankingapp.ui.transactions

import com.kienvo.fintechbankingapp.domain.model.Transaction
import com.kienvo.fintechbankingapp.domain.model.TransactionStatus
import com.kienvo.fintechbankingapp.domain.model.TransactionType
import kotlinx.datetime.TimeZone
import kotlinx.datetime.number
import kotlinx.datetime.toLocalDateTime
import kotlin.time.Instant

class TransactionFormatter(
    private val timeZone: TimeZone
) {

    fun formatAmount(transaction: Transaction): String {
        val sign = when (transaction.type) {
            TransactionType.INCOME -> "+"
            TransactionType.EXPENSE -> "-"
        }

        val formattedAmount = formatThousands(transaction.amount)
        val currencyLabel  = formatCurrency(transaction.currencyCode)
        val amountWithSign = "$sign$formattedAmount"

        return if (currencyLabel.isBlank()) {
            amountWithSign
        } else {
            "$amountWithSign $currencyLabel"
        }

    }

    fun formatDateTime(instant: Instant): String {
        val localDateTime = instant.toLocalDateTime(timeZone)

        val day = localDateTime.date.day
            .toString()
            .padStart(2, '0')

        val month = localDateTime.date.month.number
            .toString()
            .padStart(2, '0')

        val year = localDateTime.date.year

        val hour = localDateTime.time.hour
            .toString()
            .padStart(2, '0')

        val minute = localDateTime.time.minute
            .toString()
            .padStart(2, '0')

        return "$day/$month/$year, $hour:$minute"
    }

    fun formatStatus(status: TransactionStatus): String {
        return when (status) {
            TransactionStatus.COMPLETED -> "Hoàn thành"
            TransactionStatus.PENDING -> "Đang xử lý"
            TransactionStatus.FAILED -> "Thất bại"
        }
    }

    private fun formatCurrency(currencyCode: String): String {
        return when (val normalizedCode = currencyCode.trim().uppercase()){
            "VND" -> "₫"
            else -> normalizedCode
        }
    }

    private fun formatThousands(amount: Long): String {
        return amount
            .toString()
            .reversed()
            .chunked(3)
            .joinToString(".")
            .reversed()
    }
}