package com.kienvo.fintechbankingapp.ui.transactions

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.kienvo.fintechbankingapp.data.repository.FakeTransactionRepository
import com.kienvo.fintechbankingapp.domain.usecase.ObserveTransactionsUseCase

@Composable
fun TransactionsRoute() {
    val viewModel = viewModel {
        TransactionsViewModel(
            observeTransactionsUseCase =
                ObserveTransactionsUseCase(
                    transactionRepository =
                        FakeTransactionRepository()
                )
        )
    }

    val uiState by viewModel.uiState
        .collectAsStateWithLifecycle()

    TransactionsScreen(
        uiState = uiState,
        onSearchQueryChanged = viewModel::onSearchQueryChanged,
        onFilterSelected = viewModel::onFilterSelected,
        onRetry = viewModel::retry
    )

}