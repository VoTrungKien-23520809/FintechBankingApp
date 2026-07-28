package com.kienvo.fintechbankingapp.ui.transactions

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kienvo.fintechbankingapp.domain.model.Transaction
import com.kienvo.fintechbankingapp.domain.model.TransactionType
import com.kienvo.fintechbankingapp.domain.usecase.ObserveTransactionsUseCase
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class TransactionsViewModel(
    private val observeTransactionsUseCase: ObserveTransactionsUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(
        TransactionsUiState()
    )

    val uiState: StateFlow<TransactionsUiState> =
        _uiState.asStateFlow()

    private var allTransactions: List<Transaction> = emptyList()

    private var observeJob: Job? = null

    init {
        observeTransactions()
    }

    fun onSearchQueryChanged(query: String) {
        _uiState.update { currentState ->
            currentState.copy(
                searchQuery = query,
                transactions = filterTransactions(
                    query = query,
                    filter = currentState.selectedFilter
                )
            )
        }
    }

    fun onFilterSelected(filter: TransactionFilter) {
        _uiState.update { currentState ->
            currentState.copy(
                selectedFilter = filter,
                transactions = filterTransactions(
                    query = currentState.searchQuery,
                    filter = filter
                )
            )
        }
    }

    fun retry() {
        observeTransactions()
    }

    private fun observeTransactions() {
        observeJob?.cancel()

        observeJob = viewModelScope.launch {
            _uiState.update { currentState ->
                currentState.copy(
                    isLoading = true,
                    errorMessage = null,
                )
            }

            observeTransactionsUseCase()
                .catch { throwable ->
                    allTransactions = emptyList()

                    _uiState.update { currentState ->
                        currentState.copy(
                            isLoading = false,
                            transactions = emptyList(),
                            errorMessage = throwable.message ?: "Không thể tải danh sách giao dịch",
                        )
                    }
                }
                .collect { transactions ->
                    allTransactions = transactions
                        .sortedByDescending { transaction ->
                            transaction.occurredAt
                        }

                    _uiState.update { currentState ->
                        currentState.copy(
                            isLoading = false,
                            transactions = filterTransactions(
                                query = currentState.searchQuery,
                                filter = currentState.selectedFilter
                            ),
                            errorMessage = null
                        )
                    }
                }
        }
    }

    private fun filterTransactions(
        query: String,
        filter: TransactionFilter
    ): List<Transaction> {
        val normalizedQuery = query.trim()

        return allTransactions.filter { transaction ->
            val matchesQuery =
                normalizedQuery.isBlank() ||
                        transaction.title.contains(
                            other = normalizedQuery,
                            ignoreCase = true
                        ) ||
                        transaction.description
                            ?.contains(
                                other = normalizedQuery,
                                ignoreCase = true
                            ) == true

            val matchesFilter = when (filter) {
                TransactionFilter.ALL -> true

                TransactionFilter.INCOME ->
                    transaction.type == TransactionType.INCOME

                TransactionFilter.EXPENSE ->
                    transaction.type == TransactionType.EXPENSE
            }

            matchesQuery && matchesFilter
        }
    }


}




















