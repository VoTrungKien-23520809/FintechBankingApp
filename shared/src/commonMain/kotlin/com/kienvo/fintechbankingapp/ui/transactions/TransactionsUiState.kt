package com.kienvo.fintechbankingapp.ui.transactions

import com.kienvo.fintechbankingapp.domain.model.Transaction


data class TransactionsUiState(
    val isLoading: Boolean = true,
    val transactions: List<Transaction> = emptyList(),
    val searchQuery: String = "",
    val selectedFilter: TransactionFilter = TransactionFilter.ALL,
    val errorMessage: String? = null
)