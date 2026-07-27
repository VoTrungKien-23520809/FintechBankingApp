package com.kienvo.fintechbankingapp.domain.repository

import com.kienvo.fintechbankingapp.domain.model.Transaction
import kotlinx.coroutines.flow.Flow

interface TransactionRepository {
    fun observeTransactions(): Flow<List<Transaction>>
}